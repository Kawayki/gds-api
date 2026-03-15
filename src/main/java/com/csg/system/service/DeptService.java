package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.system.entity.Auth;
import com.csg.system.entity.Dept;
import com.csg.system.mapper.DeptMap;
import com.csg.api.support.base.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeptService extends BaseService<DeptMap, Dept, Integer>{

    @Autowired
    private TreeService treeService;


    @Override
    public boolean add(Dept bean) {
        if (bean.getParentId() != 0) {
            Dept parent = getExistById(bean.getParentId(), "父节点");
            bean.setPath(String.format("%s,%d", parent.getPath(), bean.getParentId()));
        } else {
            bean.setPath("0");
        }
        return super.add(bean);
    }

    public List<TreeNode> buildMenu() {
        LambdaQueryWrapper<Dept> cnd = new LambdaQueryWrapper<>();
        cnd.orderByDesc(Dept::getSort);
        cnd.orderByAsc(Dept::getId);
        List<Dept> list = list(cnd);
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTree(iNodes, 0);
    }
}
