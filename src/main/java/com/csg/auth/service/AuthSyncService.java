package com.csg.auth.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.auth.entity.*;
import com.csg.auth.utils.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AuthSyncService {

    @Resource
    private AuthUserRoleService userRoleService;

    @Resource
    private AuthRoleService authRoleService;

    @Resource
    private AuthPermissionService permissionService;

    @Resource
    private AuthRolePermissionService rolePermissionService;

    @Resource
    private AuthRoleDataService roleDataService;

    public Result addData(String serialNum,String type,String entityText){
        boolean success = false;
        switch (type){
            case "D_AR":{//业务角色
                AuthRole role = JSON.parseObject(entityText,AuthRole.class);
                success = authRoleService.add(role);
                break;
            }
            case "D_AM":{//功能权限
                AuthPermission permission = JSON.parseObject(entityText,AuthPermission.class);
                success = permissionService.add(permission);
                break;
            }
            case "R_USER_AR":{//用户与业务角色
                List<AuthUserRole> list = JSON.parseArray(entityText,AuthUserRole.class);
                success = userRoleService.saveBatch(list);
                break;
            }
            case "R_AR_AM":{//业务角色与应用功能权限
                List<AuthRolePermission> list = JSON.parseArray(entityText,AuthRolePermission.class);
                success = rolePermissionService.saveBatch(list);
                break;
            }
            case "R_AR_ADATA":{//功能权限
                List<AuthRoleData> list = JSON.parseArray(entityText,AuthRoleData.class);
                success = roleDataService.saveBatch(list);
                break;
            }
        }
        if(!success) Result.error(null,serialNum,"添加失败");
        return Result.success(null,serialNum);
    }

    public Result updateData(String serialNum,String type,String entityText){
        boolean success = false;
        switch (type){
            case "D_AR":{//业务角色
                AuthRole role = JSON.parseObject(entityText,AuthRole.class);
                success = authRoleService.saveOrUpdate(role);
                break;
            }
            case "D_AM":{//功能权限
                AuthPermission permission = JSON.parseObject(entityText,AuthPermission.class);
                success = permissionService.saveOrUpdate(permission);
                break;
            }
        }
        if(!success) Result.error(null,serialNum,"更新失败");
        return Result.success(null,serialNum);
    }


    public Result deleteData(String serialNum,String type,String entityText){
        boolean success = false;
        switch (type){
            case "D_AR":{//业务角色
                AuthRole role = JSON.parseObject(entityText,AuthRole.class);
                success = authRoleService.removeById(role);
                break;
            }
            case "D_AM":{//功能权限
                AuthPermission permission = JSON.parseObject(entityText,AuthPermission.class);
                success = permissionService.removeById(permission);
                break;
            }
            case "R_USER_AR":{//用户与业务角色
                List<AuthUserRole> list = JSON.parseArray(entityText,AuthUserRole.class);
                list.forEach(userRole -> {
                    QueryWrapper<AuthUserRole> cnd = new QueryWrapper<>();
                    cnd.lambda().eq(AuthUserRole::getAppId,userRole.getAppId())
                            .eq(AuthUserRole::getArId,userRole.getArId())
                            .eq(AuthUserRole::getUserId,userRole.getUserId());
                    userRoleService.remove(cnd);
                });
                success = true;
                break;
            }
            case "R_AR_AM":{//业务角色与应用功能权限
                List<AuthRolePermission> list = JSON.parseArray(entityText,AuthRolePermission.class);
                list.forEach(rolePermission -> {
                    QueryWrapper<AuthRolePermission> cnd = new QueryWrapper<>();
                    cnd.lambda().eq(AuthRolePermission::getAppId,rolePermission.getAppId())
                            .eq(AuthRolePermission::getArId,rolePermission.getArId())
                            .eq(AuthRolePermission::getAmId,rolePermission.getAmId());
                    rolePermissionService.remove(cnd);
                });
                success = true;
                break;
            }
            case "R_AR_ADATA":{//功能权限
                List<AuthRoleData> list = JSON.parseArray(entityText,AuthRoleData.class);
                list.forEach(roleData -> {
                    QueryWrapper<AuthRoleData> cnd = new QueryWrapper<>();
                    cnd.lambda().eq(AuthRoleData::getAppId,roleData.getAppId())
                            .eq(AuthRoleData::getArId,roleData.getArId())
                            .eq(AuthRoleData::getDataId,roleData.getDataId());
                    roleDataService.remove(cnd);
                });
                success = true;
                break;
            }
        }
        if(!success) Result.error(null,serialNum,"删除失败");
        return Result.success(null,serialNum);
    }
}
