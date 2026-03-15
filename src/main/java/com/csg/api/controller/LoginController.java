package com.csg.api.controller;


import com.csg.api.response.RespData;
import com.csg.api.utils.AesUtil;
import com.csg.api.utils.CodeUtil;
import com.csg.auth.entity.AuthUser;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.User;
import com.csg.api.service.LoginService;
import com.csg.api.support.exception.FailException;
import com.csg.system.entity.enums.OperType;
import com.google.code.kaptcha.Constants;
import com.google.code.kaptcha.Producer;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.image.BufferedImage;
import java.io.IOException;

@RestController
@RequestMapping(value = "/login")
@Api(tags = "LoginController", description = "登录控制器")
public class LoginController {
    @Autowired
    private LoginService service;

    @Resource(name = "captchaProducer")
    private Producer captchaProducer;

    @Resource(name = "captchaProducerMath")
    private Producer captchaProducerMath;

    @ApiOperation(value = "需验证码登录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "account", value = "账号", required = true),
            @ApiImplicitParam(name = "password", value = "密码", required = true),
    })
    @AuditLog(name = "登录", operType = OperType.LOGIN)
    @PostMapping("/")
    public RespData<Boolean> login(@RequestParam String account, @RequestParam String password, @RequestParam(defaultValue = "false") String code, HttpServletRequest request) throws Exception {
        if (!CodeUtil.checkVerifyCode(request, code)) {
            throw new FailException("验证码错误");
        }
        CodeUtil.clearVerifyCode(request);
        return RespData.success(service.login(account, password, false));
    }


    @GetMapping("/get")
    @ApiOperation(value = "获取登录信息")
    public RespData<AuthUser> Get(String code) throws Exception {
        return RespData.success(service.get(code));
    }

    @GetMapping("/logout")
    @AuditLog(name = "登录", operType = OperType.LOGOUT)
    @ApiOperation(value = "登出")
    public RespData<Boolean> logout() throws Exception{
        // 获取一个主题(用户)
        service.logout();
        return RespData.success(true);
    }


    @ApiImplicitParam(name = "type", value = "类型", required = true, allowableValues = "math,char", dataTypeClass = String.class)
    @ApiOperation(value = "随机码")
    @GetMapping("/kaptcha/{type}")
    public void getKaptchaImage(@PathVariable String type, HttpServletRequest request, HttpServletResponse response) throws Exception {
        ServletOutputStream out = null;
        try {
            HttpSession session = request.getSession();
            response.setDateHeader("Expires", 0);
            response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
            response.addHeader("Cache-Control", "post-check=0, pre-check=0");
            response.setHeader("Pragma", "no-cache");
            response.setContentType("image/jpeg");

            String capStr = null;
            String code = null;
            BufferedImage bi = null;
            if ("math".equals(type)) {
                String capText = captchaProducerMath.createText();
                capStr = capText.substring(0, capText.lastIndexOf("@"));
                code = capText.substring(capText.lastIndexOf("@") + 1);
                bi = captchaProducerMath.createImage(capStr);
            } else if ("char".equals(type)) {
                capStr = code = captchaProducer.createText();
                bi = captchaProducer.createImage(capStr);
            } else {
                throw new FailException("type参数不正确");
            }
            session.setAttribute(Constants.KAPTCHA_SESSION_KEY, code);

            out = response.getOutputStream();
            ImageIO.write(bi, "jpg", out);
            out.flush();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (out != null) {
                    out.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
