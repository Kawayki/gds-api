package com.csg.auth.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.auth.entity.AuthRole;
import com.csg.auth.entity.AuthRolePermission;
import com.csg.auth.entity.AuthUserRole;
import com.csg.auth.mapper.AuthRoleMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthRoleService extends BaseService<AuthRoleMap, AuthRole, String>{

    @Resource
    private AuthRolePermissionService rolePermissionService;

    @Resource
    private AuthUserRoleService authUserRoleService;


    @Override
    public boolean removeById(AuthRole entity) {
        rolePermissionService.removeByRole(entity.getCode());
        return super.removeById(entity);
    }


    @Override
    public PageData<AuthRole> selectPage(PageParam pageParam) {
        PageData<AuthRole> pageData = super.selectPage(pageParam);
        if(!pageData.getList().isEmpty()){
            pageData.getList().forEach(authRole -> {
                List<AuthRolePermission> rolePermissions = rolePermissionService.list(authRole.getId());
                if(rolePermissions != null && !rolePermissions.isEmpty()){
                    authRole.setAuthIds(rolePermissions.stream().map(AuthRolePermission::getAmId).collect(Collectors.toList()));
                }
                List<AuthUserRole> userRoles = authUserRoleService.listByRoleId(authRole.getId());
                authRole.setUserRoles(userRoles);
            });
        }
        return pageData;
    }
}
