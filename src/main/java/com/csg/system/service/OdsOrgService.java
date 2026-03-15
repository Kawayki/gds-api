package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.api.support.base.BaseService;
import com.csg.system.entity.OdsOrg;
import com.csg.system.mapper.OdsOrgMap;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class OdsOrgService extends BaseService<OdsOrgMap, OdsOrg, String> {

    @Resource
    private TreeService treeService;

    public List<TreeNode> treeNodesOrg(Wrapper<OdsOrg> wrapper) {
        List<OdsOrg> list = list(wrapper);
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTreeByCode(iNodes, "03");
    }


    public List<TreeNode> treeNodesOrg(String pCode) {
        OdsOrg org = getExistById(pCode);
        LambdaQueryWrapper<OdsOrg> cnd = new LambdaQueryWrapper<>();
        cnd.like(OdsOrg::getPOrgNo, pCode).or().eq(OdsOrg::getOrgNo, pCode);
        List<OdsOrg> list = list(cnd);
        List<INode> iNodes = new ArrayList<>(list);
        return treeService.buildTreeByCode(iNodes, org.getPOrgNo());
    }


    public OdsOrg getOrgByNo(String orgNo) {
        LambdaQueryWrapper<OdsOrg> cnd = new LambdaQueryWrapper<>();
        cnd.eq(OdsOrg::getOrgNo, orgNo);
        return getOne(cnd);
    }


    public List<OdsOrg> listOrgByNo(Collection<String> orgNos) {
        LambdaQueryWrapper<OdsOrg> cnd = new LambdaQueryWrapper<>();
        cnd.in(OdsOrg::getOrgNo, orgNos);
        return list(cnd);
    }
}
