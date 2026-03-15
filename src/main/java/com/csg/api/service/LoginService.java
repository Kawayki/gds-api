package com.csg.api.service;

import com.csg.api.support.exception.OauthException;
import com.csg.api.utils.CommonUtil;
import com.csg.api.utils.HttpUtil;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.service.AuthUserService;
import com.csg.system.entity.OperLog;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.OperLogService;
import org.apache.logging.log4j.util.Strings;
import org.apache.shiro.session.Session;
import com.csg.api.config.ContextPathProvider;
import com.csg.system.entity.Dept;
import com.csg.system.entity.Role;
import com.csg.system.entity.User;
import com.csg.api.support.exception.FailException;
import com.csg.system.service.AuthService;
import com.csg.system.service.DeptService;
import com.csg.system.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.UnauthenticatedException;
import org.apache.shiro.mgt.DefaultSecurityManager;
import org.apache.shiro.session.mgt.DefaultSessionManager;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class LoginService {


    @Value("${auth.enable:false}")
    private boolean enable;

    @Value("${auth.authUrl}")
    private String authUrl;

    @Value("${auth.logoutUrl}")
    private String logoutUrl;

    @Autowired
    private AuthUserService authUserService;

    @Autowired
    private OperLogService operLogService;

    public boolean login(String account, String password, boolean rememberMe) throws UnsupportedEncodingException {
        // 获取一个主题(用户)
        Subject subject = SecurityUtils.getSubject();
        UsernamePasswordToken usernamePasswordToken = new UsernamePasswordToken(account, new String(password.getBytes(StandardCharsets.UTF_8)), rememberMe);
        subject.login(usernamePasswordToken);//显示调用登录方法.
        // 剔除其他此账号在其它地方登录
        List<Session> loginedList = getLoginSession(subject);
        for (Session session : loginedList) {
            session.stop();
        }
        return true;
    }


    public AuthUser get(String code) throws Exception {
        // 获取一个主题(用户)
        AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
        if (user != null) {
            return user;
        }
        if (!enable) {
            throw new UnauthenticatedException();
        }
        if (Strings.isBlank(code)) {
            throw new OauthException(authUrl);
        }
        AuthUser authUser = authUserService.getUserByCode(code);
        login(authUser.getLoginName(), "e10adc3949ba59abbe56e057f20f883e", false);
        user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
        OperLog operLog = new OperLog();
        operLog.setName("登录");
        operLog.setOperType(OperType.LOGIN);
        operLog.setReqMeth("Get");
        operLog.setOperIp(CommonUtil.getLocalIp());
        operLog.setStatus(1);
        operLog.setOperRes("登录成功");
        operLog.setAccount(user.getLoginName());
        operLogService.saveLog(operLog);
        return user;
    }
    public void logout() throws Exception{
        Subject subject = SecurityUtils.getSubject();
        subject.logout();
        if (!enable) {
            throw new UnauthenticatedException("/login");
        }else{
            throw new OauthException(logoutUrl);
        }
    }
    public AuthUser getLoginUser() {
        // 获取一个主题(用户)
        return (AuthUser) SecurityUtils.getSubject().getPrincipal();
    }


    //遍历同一个账户的session
    private List<Session> getLoginSession(Subject currentUser) {
        Collection<Session> list = ((DefaultSessionManager) ((DefaultSecurityManager) SecurityUtils
                .getSecurityManager()).getSessionManager()).getSessionDAO()
                .getActiveSessions();
        List<Session> loginedList = new ArrayList<>();

        for (Session session : list) {
            Subject s = new Subject.Builder().session(session).buildSubject();
            if (s.isAuthenticated()) {
                AuthUser user = (AuthUser) currentUser.getPrincipal();
                AuthUser u1 = (AuthUser) s.getPrincipal();
                if (u1.getLoginName().equals(user.getLoginName())) {
                    if (!session.getId().equals(
                            currentUser.getSession().getId())) {
                        loginedList.add(session);
                    }
                }

            }
        }
        return loginedList;
    }
}
