package com.csg.auth.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.TreeNode;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.auth.entity.AuthPermission;
import com.csg.auth.entity.AuthPost;
import com.csg.auth.entity.AuthRole;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.logging.log4j.util.Strings;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RequestMapping("/auth")
@Api(tags = "AuthController", description = "AuthUser控制器")
@RestController
public class AuthDataController {

    @Resource
    private AuthUserService authUserService;

    @Resource
    private AuthRoleService authRoleService;

    @Resource
    private AuthPermissionService permissionService;

    @Resource
    private AuthOrgService authOrgService;

    @Resource
    private AuthPostService authPostService;

    @RequiresPermissions("system:user:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/user/selectPage")
    public RespData<PageData<AuthUser>> selectUserPage(PageParam param, String orgId) {
        LambdaQueryWrapper<AuthUser> cnd = new LambdaQueryWrapper<>();
        cnd.eq(Strings.isNotBlank(orgId), AuthUser::getBaseOrgId, orgId);
        return RespData.success(authUserService.selectPage(cnd, param));
    }


    @ApiOperation(value = "分页查询")
    @GetMapping("/user/list")
    public RespData<List<AuthUser>> userList(String orgNo) {
        QueryWrapper<AuthUser> cnd = new QueryWrapper<>();
        cnd.like(Strings.isNotBlank(orgNo), "org_no", orgNo);
        return RespData.success(authUserService.getMapper().getUserList(cnd));
    }

    @RequiresPermissions("system:role:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/role/selectPage")
    public RespData<PageData<AuthRole>> selectRolePage(PageParam param) {
        return RespData.success(authRoleService.selectPage(param));
    }


    @RequiresPermissions("system:auth:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/permission/selectPage")
    public RespData<PageData<AuthPermission>> selectPermissionPage(PageParam param, @RequestParam String parentId) {
        QueryWrapper<AuthPermission> cnd = new QueryWrapper<>();
        cnd.lambda().eq(AuthPermission::getParentId, parentId).orderByAsc(AuthPermission::getSort);
        return RespData.success(permissionService.selectPage(cnd, param));
    }


//    @RequiresPermissions("system:post:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/post/selectPage")
    public RespData<PageData<AuthPost>> selectPostPage(PageParam param, String orgId) {
        QueryWrapper<AuthPost> cnd = new QueryWrapper<>();
        cnd.lambda().eq(Strings.isNotBlank(orgId), AuthPost::getBaseOrgId, orgId).orderByAsc(AuthPost::getPostSpecialtySort);
        return RespData.success(authPostService.selectPage(cnd, param));
    }


    @RequiresPermissions(value = {"system:auth:select"}, logical = Logical.OR)
    @ApiOperation(value = "获取菜单树列")
    @GetMapping("/permission/treeMenu")
    public RespData<List<TreeNode>> permissionTreeMenu() {
        return RespData.success(permissionService.treeData(0));
    }

    @RequiresPermissions(value = {"system:auth:select"}, logical = Logical.OR)
    @ApiOperation(value = "获取权限树列")
    @GetMapping("/permission/treeOption")
    public RespData<List<TreeNode>> permissionTreeOption() {
        return RespData.success(permissionService.treeData(null));
    }


    @RequiresPermissions(value = {"system:user:select"}, logical = Logical.OR)
    @ApiOperation(value = "获取菜单树列")
    @GetMapping("/org/treeMenu")
    public RespData<List<TreeNode>> orgTreeMenu() {
        return RespData.success(authOrgService.treeData());
    }
}
