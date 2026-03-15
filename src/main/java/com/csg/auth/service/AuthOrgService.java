package com.csg.auth.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.auth.entity.AuthOrg;
import com.csg.auth.entity.AuthPermission;
import com.csg.auth.mapper.AuthOrgMap;
import com.csg.api.support.base.BaseService;
import com.csg.auth.utils.Result;
import com.csg.auth.utils.Sm4Utils;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthOrgService extends BaseService<AuthOrgMap, AuthOrg, String>{

    @Resource
    private Sm4Utils sm4Utils;

    @Resource
    private TreeService treeService;

    public String saveBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String baseOrgId = jsonObject.getString("baseOrgId");
        if(Strings.isBlank(baseOrgId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(baseOrgId,serialNum,"baseOrgId参数不正确")));
        }
        AuthOrg bean = JSONObject.parseObject(decryptData,AuthOrg.class);
        add(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(baseOrgId,serialNum)));
    }


    public String updateBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String baseOrgId = jsonObject.getString("baseOrgId");
        if(Strings.isBlank(baseOrgId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(baseOrgId,serialNum,"baseOrgId参数不正确")));
        }
        AuthOrg bean = JSONObject.parseObject(decryptData,AuthOrg.class);
        updateById(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(baseOrgId,serialNum)));
    }


    public String deleteBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String baseOrgId = jsonObject.getString("baseOrgId");
        if(Strings.isBlank(baseOrgId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(baseOrgId,serialNum,"baseOrgId参数不正确")));
        }
        removeById(baseOrgId);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(baseOrgId,serialNum)));
    }


    public List<TreeNode> treeData(){
        List<AuthOrg> list = list();
        List<INode> iNodes = list.stream().map(AuthOrg::buildNode).collect(Collectors.toList());
        return treeService.buildTreeByCode(iNodes,"");
    }


}
