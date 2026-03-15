package com.csg.system.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.TreeNode;
import com.csg.api.service.LoginService;
import com.csg.auth.entity.AuthUser;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.OdsOrg;
import com.csg.system.entity.User;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.OdsOrgService;
import com.csg.system.service.UserService;
import com.csg.api.support.base.BaseController;
import io.swagger.annotations.ApiImplicitParams;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 * UserEntity控制器
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@RequestMapping("/sys/user")
@Api(tags = "UserController", description = "用户控制器")
@RestController
public class UserController extends BaseController<UserService, User, Integer> {

    @Resource
    private LoginService loginService;

    @Resource
    private OdsOrgService odsOrgService;

    @RequiresPermissions("system:user:edit")
    @ApiOperation(value = "添加用户")
    @AuditLog(name = "用户模块", operType = OperType.ADD)
    @ApiImplicitParams({
            @ApiImplicitParam(name = "account", value = "账号", required = true),
            @ApiImplicitParam(name = "password", value = "密码", required = true),
            @ApiImplicitParam(name = "mobile", value = "手机号"),
            @ApiImplicitParam(name = "sex", value = "性别"),
            @ApiImplicitParam(name = "name", value = "姓名", required = true),
            @ApiImplicitParam(name = "email", value = "邮箱"),
            @ApiImplicitParam(name = "roleIds", value = "关联角色id", allowMultiple = true),
    })
    @PostMapping("/add")
    public RespData<User> add(@RequestParam String account, @RequestParam String password,
                              Integer sex, @RequestParam String name, String mobile, String email,@RequestParam String orgNo,
                              Integer[] roleIds, String directorId) throws Exception {
        return RespData.success(service.add(account, password, sex, name, mobile, email,orgNo, roleIds,directorId));
    }


    @RequiresPermissions("system:user:edit")
    @ApiOperation(value = "修改")
    @AuditLog(name = "用户模块", operType = OperType.UPDATE)
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id, User bean,
                                    Integer[] roleIds, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request), roleIds));
    }

    @ApiOperation(value = "修改")
    @AuditLog(name = "个人模块", operType = OperType.UPDATE)
    @PostMapping(value = "/modifySelf")
    public RespData<Boolean> modifySelf(User bean,HttpServletRequest request) {
        User user =  (User) SecurityUtils.getSubject().getPrincipal();
        return RespData.success(service.modify(user.getId(), bean, getParamNameSet(request)));
    }


    @RequiresPermissions("system:user:delete")
    @ApiOperation(value = "删除")
    @AuditLog(name = "用户模块", operType = OperType.DELETE)
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }



    @RequiresPermissions("system:user:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "name", value = "名字"),
            @ApiImplicitParam(name = "account", value = "账号"),
            @ApiImplicitParam(name = "mobile", value = "手机号"),
            @ApiImplicitParam(name = "email", value = "邮箱"),
    })
    public RespData<PageData<User>> selectPage(PageParam param, String orgNo, String account, String name, String mobile, String email) {
        return RespData.success(service.selectPage(param,orgNo, account, name, mobile, email));
    }





    @RequiresPermissions("system:user:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/list")
    public RespData<List<User>> getList() {
        LambdaQueryWrapper<User> cnd = new LambdaQueryWrapper<>();
        cnd.eq(User::getStatus,true);
        cnd.orderByDesc(User::getId);
        return RespData.success(service.list(cnd));
    }


    @ApiOperation(value = "设置密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "标识", required = true),
            @ApiImplicitParam(name = "origPwd", value = "原来的密码", required = true),
            @ApiImplicitParam(name = "pwd", value = "密码", required = true),
    })
    @AuditLog(name = "个人模块", operType = OperType.UPDATE)
    @PostMapping(value = "/setPwd")
    public RespData<Boolean> setSelfPwd(@RequestParam String origPwd, @RequestParam String pwd) {
        User user =  (User) SecurityUtils.getSubject().getPrincipal();
        return RespData.success(service.setPwd(user.getId(), origPwd, pwd));
    }

    @ApiOperation(value = "重置密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "标识", required = true),
            @ApiImplicitParam(name = "pwd", value = "密码", required = true),
    })
    @RequiresPermissions("system:user:edit")
    @AuditLog(name = "角色模块", operType = OperType.UPDATE)
    @PostMapping(value = "/resetPwd")
    public RespData<Boolean> reSetPwd(@RequestParam Integer id, @RequestParam String pwd) {
        return RespData.success(service.resetPwd(id, pwd));
    }


    @ApiOperation(value = "上传头像")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "头像", required = true),
    })
    @PostMapping(value = "/setAvatar")
    public RespData<Boolean> setAvatar(@RequestParam MultipartFile file) {
        User user =  (User) SecurityUtils.getSubject().getPrincipal();
        return RespData.success(service.setAvatar(user.getId(), file));
    }


    @RequiresPermissions("system:user:edit")
    @ApiOperation(value = "是否有效")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "标识", required = true),
            @ApiImplicitParam(name = "enable", value = "是否有效", required = true, dataType = "Boolean"),
    })
    @PostMapping(value = "/enable")
    public RespData<Boolean> enable(@RequestParam Integer id, @RequestParam Boolean enable) {
        return RespData.success(service.enable(id, enable));
    }



    @ApiOperation(value = "组织架构树列")
    @RequiresPermissions(value = {"home:select","platform:select","grid:select","system:user:select"},logical = Logical.OR)
    @GetMapping(value = "/treeOrg")
    public RespData<List<TreeNode>> treeOrg() {
        QueryWrapper<OdsOrg> cnd = new QueryWrapper<>();
        cnd.orderByAsc("ORG_NO");
        return RespData.success(odsOrgService.treeNodesOrg(cnd));
    }


    @ApiOperation(value = "组织架构树列")
    @RequiresPermissions(value = {"home:select","platform:select","grid:select"},logical = Logical.OR)
    @GetMapping(value = "/treeSysOrg")
    public RespData<List<TreeNode>> treeSysOrg() {
        AuthUser user = loginService.getLoginUser();
        return RespData.success(odsOrgService.treeNodesOrg(user.getOrgNo()));
    }



}
