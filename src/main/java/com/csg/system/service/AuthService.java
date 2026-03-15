package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.api.support.exception.FailException;
import com.csg.system.entity.Auth;
import com.csg.system.entity.RoleGroup;
import com.csg.system.mapper.AuthMap;
import com.csg.api.support.base.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthService extends BaseService<AuthMap, Auth, Integer> {

    @Autowired
    private TreeService treeService;

    @PostConstruct
    public void postInit() {
        this.modifyFields = new String[]{"name", "code", "router", "status", "isPublic", "remark", "sort"};
    }

    @Autowired
    private RoleGroupService roleGroupService;

    public List<Auth> listByRoleIds(Set<Integer> roleIds) {
        if (roleIds.contains(1)) {
            QueryWrapper<Auth> cnd = new QueryWrapper<>();
            cnd.eq("status", 1);
            return list(cnd);
        }
        return getMapper().getByRoleIds(roleIds);
    }

    public List<TreeNode> listMenuByRoleIds(Set<Integer> roleIds) {
        List<Auth> list = null;
        if (roleIds.contains(1)) {
            QueryWrapper<Auth> cnd = new QueryWrapper<>();
            cnd.and(wrapper -> {
                wrapper.eq("type", 1);
                wrapper.or();
                wrapper.eq("type", 3);
            });
            cnd.eq("status", 1);
            cnd.orderByDesc("sort");
            cnd.orderByAsc("id");
            list = list(cnd);
        } else {
            list = getMapper().getMenuByRoleIds(roleIds);
        }
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTree(iNodes, 1);
    }

    public Set<String> listApiByRoleIds(Set<Integer> roleIds) {
        List<Auth> list;
        if (roleIds.contains(1)) {
            QueryWrapper<Auth> cnd = new QueryWrapper<>();
            cnd.and(wrapper -> {
                wrapper.eq("type", 2);
                wrapper.or();
                wrapper.eq("type", 3);
            });
            cnd.eq("status", 1);
            list =  list(cnd);
        }else{
            list = getMapper().getApiByRoleIds(roleIds);
        }
        return list.stream().map(Auth::getCode).collect(Collectors.toSet());
    }

    @Override
    public boolean del(Integer id) {
        Auth auth = getExistById(id);
        if (auth.getInstalled()) {
            throw new FailException("内置权限不能删除");
        }
        QueryWrapper<RoleGroup> cnd = new QueryWrapper<>();
        cnd.eq("pid", id);
        roleGroupService.remove(cnd);
        return super.del(id);
    }

    @Override
    public boolean modify(Integer id, Auth bean, Set<String> paramSet) {
        Auth auth = getExistById(id);
        if (auth.getInstalled()) {
            throw new FailException("内置权限不能修改");
        }
        return super.modify(id, bean, paramSet);
    }

    public List<TreeNode> buildTree() {
        LambdaQueryWrapper<Auth> cnd = new LambdaQueryWrapper<>();
        cnd.orderByDesc(Auth::getSort);
        cnd.orderByAsc(Auth::getId);
        List<Auth> list = list(cnd);
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTree(iNodes);
    }

    public List<TreeNode> buildMenu() {
        LambdaQueryWrapper<Auth> cnd = new LambdaQueryWrapper<>();
        cnd.eq(Auth::getType, 1);
        cnd.or().eq(Auth::getId, 1);
        cnd.orderByDesc(Auth::getSort);
        cnd.orderByAsc(Auth::getId);
        List<Auth> list = list(cnd);
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTree(iNodes, 0);
    }

    public boolean enable(int id, boolean enable) {
        Auth auth = getExistById(id);
        if (auth.getInstalled()) {
            throw new FailException("内置权限不得修改");
        }
        if (enable) {
            auth.setStatus(true);
            return updateByField(id, auth, "status");
        } else {
            UpdateWrapper<Auth> wrapper = new UpdateWrapper<>();
            wrapper.eq("id", id);
            wrapper.or().apply("find_in_set({0},path)", id);
            wrapper.set("status", false);
            return update(wrapper);
        }
    }

    @Override
    public boolean add(Auth bean) {
        if (bean.getParentId() != 0) {
            Auth parent = getExistById(bean.getParentId(), "父节点");
            bean.setPath(String.format("%s,%d", parent.getPath(), bean.getParentId()));
        } else {
            bean.setPath("0");
        }
        bean.setInstalled(false);

        return super.add(bean);
    }
}
