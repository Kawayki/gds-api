package com.csg.auth.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.auth.entity.AuthRole;
import com.csg.auth.entity.AuthUserRole;
import com.csg.auth.mapper.AuthUserRoleMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

@Service
public class AuthUserRoleService extends BaseService<AuthUserRoleMap, AuthUserRole, Integer>{


    public List<AuthUserRole> listByRoleId(String roleId){
        LambdaQueryWrapper<AuthUserRole> cnd = new LambdaQueryWrapper<>();
        cnd.eq(AuthUserRole::getArId,roleId);
        return list(cnd);
    }


    public Boolean removeByUid(Serializable uid){
        LambdaQueryWrapper<AuthUserRole> cnd = new LambdaQueryWrapper<>();
        cnd.eq(AuthUserRole::getUserId,uid);
        return remove(cnd);
    }

}
