package com.csg.auth.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.auth.entity.AuthPermission;
import com.csg.auth.mapper.AuthPermissionMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthPermissionService extends BaseService<AuthPermissionMap, AuthPermission, String>{

    @Resource
    private TreeService treeService;
    @Resource
    private AuthRolePermissionService rolePermissionService;

    @Override
    public boolean removeById(AuthPermission entity) {
        rolePermissionService.removeByPermission(entity.getCode());
        return super.removeById(entity);
    }


    public List<TreeNode> treeData(Integer type){
        QueryWrapper<AuthPermission> cnd = new QueryWrapper<>();
        cnd.lambda().eq(type != null,AuthPermission::getType,type);
        List<AuthPermission> list = list(cnd);
        List<INode> iNodes = list.stream().map(AuthPermission::buildNode).collect(Collectors.toList());
        return treeService.buildTreeByCode(iNodes,"");
    }
}
