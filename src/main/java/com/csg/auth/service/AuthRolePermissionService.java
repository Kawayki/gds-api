package com.csg.auth.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.auth.entity.AuthRolePermission;
import com.csg.auth.mapper.AuthRolePermissionMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class AuthRolePermissionService extends BaseService<AuthRolePermissionMap, AuthRolePermission, Integer>{


    public void removeByRole(String arCode){
        LambdaQueryWrapper<AuthRolePermission> cnd = new LambdaQueryWrapper<>();
        cnd.eq(AuthRolePermission::getArCode,arCode);
        remove(cnd);
    }

    public void removeByPermission(String amCode){
        LambdaQueryWrapper<AuthRolePermission> cnd = new LambdaQueryWrapper<>();
        cnd.eq(AuthRolePermission::getAmCode,amCode);
        remove(cnd);
    }


    public List<AuthRolePermission> list(String roleId){
        LambdaQueryWrapper<AuthRolePermission> cnd = new LambdaQueryWrapper<>();
        cnd.in(AuthRolePermission::getArId,roleId);
        return list(cnd);
    }
}
