package com.csg.gds.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.support.exception.FailException;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.service.AuthUserService;
import com.csg.gds.entity.GdsTaskReceipt;
import com.csg.gds.mapper.GdsTaskReceiptMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class GdsTaskReceiptService extends BaseService<GdsTaskReceiptMap, GdsTaskReceipt, Integer>{

    @Resource
    private AuthUserService authUserService;


    @Transactional
    public boolean saveBatch(int taskId, List<String> targetKeys){
        LambdaQueryWrapper<AuthUser> cnd = new LambdaQueryWrapper<>();
        cnd.in(AuthUser::getLoginName,targetKeys);
        List<AuthUser> authUsers = authUserService.getMapper().getUserList(cnd);
        if(authUsers.isEmpty()){
            throw new FailException("所选账号为空");
        }
        List<GdsTaskReceipt> list = listByTaskId(taskId);
        Set<String> nameSet1 = list.stream().map(GdsTaskReceipt::getLoginName).collect(Collectors.toSet());
        Set<String> nameSet2 = authUsers.stream().map(AuthUser::getLoginName).collect(Collectors.toSet());
        Set<String> nameSet3 = nameSet1.stream().filter(name->!nameSet2.contains(name)).collect(Collectors.toSet());
        for (String name : nameSet3) {
            delete(taskId, name);
        }
        Set<String> nameSet4 = nameSet2.stream().filter(name->!nameSet1.contains(name)).collect(Collectors.toSet());
        if(nameSet4.isEmpty()){
            return false;
        }
        List<GdsTaskReceipt> receipts = new ArrayList<>();
        for (String name : nameSet4) {
            AuthUser authUser = authUsers.stream().filter(u->u.getLoginName().equals(name)).findFirst().orElse(null);
            if(authUser == null) continue;
            GdsTaskReceipt bean = new GdsTaskReceipt();
            bean.setTaskId(taskId);
            bean.setOrgNo(authUser.getOrgNo());
            bean.setOrgName(authUser.getOrgName());
            bean.setLoginName(authUser.getLoginName());
            bean.setRealName(authUser.getLoginName());
            bean.setMobile(authUser.getMobile());
            receipts.add(bean);
        }
        return saveBatch(receipts);
    }


    public List<GdsTaskReceipt> listByTaskId(int taskId){
        LambdaQueryWrapper<GdsTaskReceipt> cnd = new LambdaQueryWrapper<>();
        cnd.eq(GdsTaskReceipt::getTaskId,taskId);
        return list(cnd);
    }


    public boolean delete(int taskId,String loginName){
        LambdaQueryWrapper<GdsTaskReceipt> cnd = new LambdaQueryWrapper<>();
        cnd.eq(GdsTaskReceipt::getTaskId,taskId);
        cnd.like(GdsTaskReceipt::getLoginName,loginName);
        return remove(cnd);
    }

}
