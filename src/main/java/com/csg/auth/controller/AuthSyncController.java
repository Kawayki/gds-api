package com.csg.auth.controller;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.auth.entity.AuthRoleData;
import com.csg.auth.service.AuthRoleDataService;
import com.csg.api.support.base.BaseController;
import com.csg.auth.service.AuthSyncService;
import com.csg.auth.utils.Result;
import com.csg.auth.utils.Sm4Utils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
*  AuthRoleData控制器
* </p>
*
* @author zzz
* @since 2025-01-22
*/
@Slf4j
@RequestMapping("/auth" )
@Api(tags = "AuthSyncController", description = "AuthRoleData控制器")
@RestController
public class AuthSyncController {


    @Resource
    private AuthSyncService service;

    @Resource
    private Sm4Utils sm4Utils;

    @Transactional
    @PostMapping(value = "/AuthSyncService",produces = "application/json;charset=UTF-8")
    public String AuthSyncService(@RequestBody String text) throws Exception{
        log.info("报文：" + text);
        Result result = null;
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonParam = JSONObject.parseObject(decryptData);
        String serialNum = jsonParam.getString("serialNum");
        String action = jsonParam.getString("action");
        String type = jsonParam.getString("type");
        String entityTextg = jsonParam.getString("entity");
        try{
            switch (action){
                case "add" :
                {
                    result = service.addData(serialNum,type,entityTextg);
                    break;
                }
                case "update":
                {
                    result = service.updateData(serialNum,type,entityTextg);
                    break;
                }
                case "delete":
                {
                    result = service.deleteData(serialNum,type,entityTextg);
                    break;
                }
                default:
                {
                    result = Result.error(null,serialNum,"action类型有误！");
                }

            }
        }catch (Exception e){
            result = Result.error(null,serialNum,e.getMessage());
        }
        String resultInfo = JSON.toJSONString(result);
        return sm4Utils.encryptData_ECB(resultInfo);
    }
}
