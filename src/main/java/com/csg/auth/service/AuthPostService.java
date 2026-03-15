package com.csg.auth.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.csg.auth.entity.AuthPost;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.mapper.AuthPostMap;
import com.csg.api.support.base.BaseService;
import com.csg.auth.utils.Result;
import com.csg.auth.utils.Sm4Utils;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;


@Slf4j
@Service
public class AuthPostService extends BaseService<AuthPostMap, AuthPost, String>{
    @Resource
    private Sm4Utils sm4Utils;

    public String saveBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String basePostId = jsonObject.getString("basePostId");
        if(Strings.isBlank(basePostId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(basePostId,serialNum,"basePostId参数不正确")));
        }
        AuthPost bean = JSONObject.parseObject(decryptData,AuthPost.class);
        add(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(basePostId,serialNum)));
    }


    public String updateBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String basePostId = jsonObject.getString("basePostId");
        if(Strings.isBlank(basePostId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(basePostId,serialNum,"basePostId参数不正确")));
        }
        AuthPost bean = JSONObject.parseObject(decryptData,AuthPost.class);
        updateById(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(basePostId,serialNum)));
    }


    public String deleteBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String basePostId = jsonObject.getString("uid");
        if(Strings.isBlank(basePostId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(basePostId,serialNum,"basePostId参数不正确")));
        }
        removeById(basePostId);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(basePostId,serialNum)));
    }
}
