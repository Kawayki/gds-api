package com.csg.system.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.config.ContextPathProvider;
import com.csg.system.entity.Role;
import com.csg.system.entity.User;
import com.csg.system.entity.UserGroup;
import com.csg.system.mapper.UserMap;
import com.csg.api.support.base.BaseService;
import com.csg.api.support.exception.FailException;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.system.entity.OdsOrg;

import org.apache.logging.log4j.util.Strings;
import org.apache.shiro.crypto.SecureRandomNumberGenerator;
import org.apache.shiro.crypto.hash.SimpleHash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zzz
 * @since 2022-06-22
 */
@Service
public class UserService extends BaseService<UserMap, User, Integer> {


    @Autowired
    private ContextPathProvider contextPathProvider;


    private static final String avatarPath = "public/avatar";

    @Autowired
    public UserGroupService userGroupService;

    @Autowired
    public FileService fileService;

    @Autowired
    private RoleService roleService;


    @Resource
    private AuthService authService;







    @PostConstruct
    public void postInit() {
        this.modifyFields = new String[]{"name", "mobile", "email", "avatar", "salt", "sex", "password", "status","orgNo","gridNo","directorId"};
    }

    public User getByAccount(String account) {
        QueryWrapper<User> cnd = new QueryWrapper<>();
        cnd.eq("account", account);
        User bean = getOne(cnd);
        if(bean == null){
            return null;
        }
        getBean(bean);
        return bean;
    }

    public User getExistByAccount(String account) {
        QueryWrapper<User> cnd = new QueryWrapper<>();
        cnd.eq("account", account);
        User user = getOne(cnd);
        if (user == null) {
            throw new FailException("该账号不存在");
        }
        return user;
    }

    public User add(String account, String password, Integer sex, String name, String mobile, String email,String orgNo, Integer[] roleIds,String directorId) {
        User bean = getByAccount(account);
        if (bean != null) {
            throw new FailException("该账号已经注册过了");
        }
        List<Role> roles = null;
        if (roleIds != null && roleIds.length > 0) {
            Set<Integer> roleIdSet = new HashSet<>(Arrays.asList(roleIds));
            roles = roleService.listByIds(roleIdSet);
        }
        String salt = new SecureRandomNumberGenerator().nextBytes().toString();
        String algorithmName = "md5";
        String encodedPwd = new SimpleHash(algorithmName, password, salt, 2).toString();
        User user = new User(account, encodedPwd, name, sex, mobile, email);
        user.setSalt(salt);
        user.setStatus(true);
        user.setOrgNo(orgNo);
        user.setDirectorId(directorId);
        if (!save(user)) {
            throw new FailException("用户添加失败");
        }
        if (roles != null) {
            userGroupService.saveByUid(user.getId(), roles);
            user.setRoles(roles);
        }
        return user;
    }

    public boolean modify(Integer id, User bean, Set<String> paramSet, Integer[] roleIds ) {
        if (roleIds != null && roleIds.length > 0) {
            Set<Integer> roleIdSet = new HashSet<>(Arrays.asList(roleIds));
            List<Role> roles = roleService.listByIds(roleIdSet);
            userGroupService.saveByUid(id, roles);
        }
        paramSet.add("directorId");
        return super.modify(id, bean, paramSet);
    }

    @Override
    public boolean del(Integer id) {
        User bean = getExistById(id);
        List<UserGroup> list = userGroupService.getByUid(id);
        if (!list.isEmpty()) {
            if (userGroupService.delByUid(id)) {
                throw new FailException("用户角色关联删除失败");
            }
        }
        if (bean.getAvatar() != null) {
            if (fileService.delAvatar(avatarPath, bean.getAvatar())) {
                throw new FailException("头像删除失败");
            }
        }
        return super.del(id);
    }

    public boolean setPwd(int id, String origPwd, String pwd) {
        User bean = getExistById(id);
        String algorithmName = "md5";
        String enOrigPwd = new SimpleHash(algorithmName, origPwd, bean.getSalt(), 2).toString();
        if (!enOrigPwd.equals(bean.getPassword())) {
            throw new FailException("与原来的密码不一致，重置失败");
        }
        String salt = new SecureRandomNumberGenerator().nextBytes().toString();
        String enPwd = new SimpleHash(algorithmName, pwd, salt, 2).toString();
        bean.setPassword(enPwd);
        bean.setSalt(salt);
        return updateByField(id, bean, "password", "salt");
    }

    public boolean resetPwd(int id, String pwd) {
        User bean = getExistById(id);
        String algorithmName = "md5";
        String salt = new SecureRandomNumberGenerator().nextBytes().toString();
        String enPwd = new SimpleHash(algorithmName, pwd, salt, 2).toString();
        bean.setPassword(enPwd);
        bean.setSalt(salt);
        return updateByField(id, bean, "password", "salt");
    }

    public PageData<User> selectPage(PageParam param, String orgNo, String account, String name, String mobile, String email) {
        QueryWrapper<User> cnd = new QueryWrapper<>();
        cnd.isNotNull("status");
        cnd.like(Strings.isNotBlank(account), "account", account);
        cnd.like(Strings.isNotBlank(name), "name", name);
        cnd.eq(Strings.isNotBlank(mobile), "mobile", mobile);
        cnd.eq(Strings.isNotBlank(email), "email", email);
        cnd.apply(Strings.isNotBlank(orgNo), "ORG_NO IN (SELECT ORG_NO FROM CSG_GRID.V_ODS_ORG WHERE ORG_PATH LIKE CONCAT('%',{0},'%'))", orgNo);
        PageData<User> pageData = selectPage(cnd, param);
        if (pageData.getList() != null) {
            Set<String> orgNoSet = pageData.getList().stream().map(User::getOrgNo).collect(Collectors.toSet());
            Map<String, String> orgMap = new HashMap<>();
            if (!orgNoSet.isEmpty()) {
                QueryWrapper<OdsOrg> orgCnd = new QueryWrapper<>();
                orgCnd.orderByAsc("ORG_NO");
//                List<OdsOrg> orgList= dwsBaseMap.listOrg(orgCnd);
//                if (!orgList.isEmpty()) {
//                    orgMap = orgList.stream().collect(Collectors.toMap(OdsOrg::getOrgNo, OdsOrg::getOrgName));
//                }
            }
            for (User user : pageData.getList()) {
                List<Role> roles = roleService.listByUserId(user.getId());
                user.setRoles(roles);
                user.setRoleIds(roles.stream().map(Role::getId).collect(Collectors.toSet()));
                if (user.getOrgNo() !=null) {
                    user.setOrgName(orgMap.get(user.getOrgNo()));
                }
            }
        }
        return pageData;
    }

    public boolean setAvatar(int id, MultipartFile file) {
        User user = getExistById(id);
        if (user.getAvatar() != null) {
            fileService.delAvatar(avatarPath, user.getAvatar());
        }
        File avatar = fileService.uploadAvatar(avatarPath, file);
        user.setAvatar(avatar.getName());
        return updateByField(id, user, "avatar");
    }

    @Override
    public User get(Integer id) {
        User bean = getExistById(id);
        getBean(bean);
        return bean;
    }


    public List<User> list(Wrapper<User> cnd){
        return getMapper().list(cnd);
    }

    private void getBean(User bean){
//        if (Strings.isNotBlank(bean.getOrgNo())) {
//            OdsOrg org = dwsBaseMap.getOrgByNo(bean.getOrgNo());
//            if(org!=null){
//                bean.setOrgName(org.getOrgName());
//            }
//        }
        List<UserGroup> userGroups = userGroupService.getByUid(bean.getId());
        Set<Integer> roleIds = userGroups.stream().map(UserGroup::getRid).collect(Collectors.toSet());
        List<Role> roles = roleService.getByIds(roleIds);
        bean.setMenus(authService.listMenuByRoleIds(roleIds));
        bean.setAuths(authService.listApiByRoleIds(roleIds));
        bean.decodeAvatar(contextPathProvider.getContextPath());
        bean.setRoles(roles);
    }
    public boolean enable(int id, boolean enable) {
        User user = getExistById(id);
        user.setStatus(enable);
        return updateByField(id, user, "status");
    }
}
