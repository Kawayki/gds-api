package com.csg.auth.service;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.model.INode;
import com.csg.api.model.TreeNode;
import com.csg.api.service.TreeService;
import com.csg.api.support.exception.FailException;
import com.csg.api.support.exception.OauthException;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.api.utils.CommonUtil;
import com.csg.api.utils.HttpUtil;
import com.csg.api.utils.StringUtils;
import com.csg.auth.entity.AuthOrg;
import com.csg.auth.entity.AuthPermission;
import com.csg.auth.entity.AuthRole;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.mapper.AuthUserMap;
import com.csg.api.support.base.BaseService;
import com.csg.auth.model.AuthProperties;
import com.csg.auth.utils.Result;
import com.csg.auth.utils.Sm4Utils;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class AuthUserService extends BaseService<AuthUserMap, AuthUser, String>{



    @Resource
    private Sm4Utils sm4Utils;

    @Resource
    private AuthRoleService authRoleService;

    @Resource
    private AuthPermissionService authPermissionService;

    @Resource
    private AuthProperties authProperties;


    @Resource
    private AuthOrgService orgService;

    @Resource
    private TreeService treeService;

    @Resource
    private AuthUserRoleService authUserRoleService;


    @Override
    public boolean add(AuthUser bean) {
        bean.setPwd("cf645402d488273f543540e28a4f0a6d");
        bean.setSalt("/T0ARhvjMBy4oEWAv8hucA==");
        return super.add(bean);
    }


    public String saveBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String userId = jsonObject.getString("userId");
        if(Strings.isBlank(userId)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(userId,serialNum,"userId参数不正确")));
        }
        AuthUser bean = JSONObject.parseObject(decryptData,AuthUser.class);
        add(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(userId,serialNum)));
    }


    public String updateBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String uid = jsonObject.getString("uid");
        if(Strings.isBlank(uid)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(uid,serialNum,"uid参数不正确")));
        }
        AuthUser bean = JSONObject.parseObject(decryptData,AuthUser.class);
        updateById(bean);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(uid,serialNum)));
    }


    public String deleteBean(String text) throws Exception{
        log.info("保存机构入参密文：" + text);
        //获取密钥解密密文
        String decryptData = sm4Utils.decryptData_ECB(text);
        log.info("解密后报文：" + decryptData);
        JSONObject jsonObject = JSONObject.parseObject(decryptData);
        String serialNum = jsonObject.getString("serialNum");
        String uid = jsonObject.getString("uid");
        if(Strings.isBlank(uid)){
            return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.error(uid,serialNum,"uid参数不正确")));
        }
        removeById(uid);
        return sm4Utils.encryptData_ECB(JSON.toJSONString(Result.success(uid,serialNum)));
    }

    @Override
    public boolean removeById(Serializable pk) {
        authUserRoleService.removeByUid(pk);
        return super.removeById(pk);
    }

    public AuthUser getByAccount(String account){
        LambdaQueryWrapper<AuthUser> cnd = new LambdaQueryWrapper<>();
        cnd.eq(AuthUser::getLoginName,account);
        return getFirstOne(cnd);
    }



    public AuthUser getBean(String account){
        AuthUser bean = getByAccount(account);
        if(bean == null){
            throw new FailException("查询不到该账号");
        }
        String baseOrgId = bean.getBaseOrgId();
        if(Strings.isNotBlank(baseOrgId)){
            AuthOrg org = orgService.getById(baseOrgId);
            if(org != null){
                bean.setOrgNo(org.getBaseOrgCode());
                bean.setOrgName(org.getBaseOrgName());
            }
        }
        List<AuthRole> roles = authRoleService.getMapper().listByUserId(bean.getUserId());
        if(roles == null || roles.isEmpty()){
            return bean;
        }
        bean.setRoles(roles);
        List<AuthPermission> permissionList = authPermissionService.getMapper().listByUserId(bean.getUserId());
        if(permissionList == null || permissionList.isEmpty()){
            return bean;
        }
        List<AuthPermission> menus = permissionList.stream().filter(authPermission -> authPermission.getType() == 0).collect(Collectors.toList());
        bean.setAuths(permissionList.stream().map(AuthPermission::getCode).collect(Collectors.toSet()));
        List<INode> iNodes = menus.stream().map(AuthPermission::buildNode).collect(Collectors.toList());
        List<TreeNode> treeNodes = treeService.buildTreeByCode(iNodes,"");
        bean.setMenus(treeNodes);
        return bean;
    }


    public AuthUser getUserByCode(String code) throws Exception {
        String template = "http://${host}/am-gateway/${nameSpace}/am-protocol-service/oauth2/getToken?client_id=${clientId}&grant_type=authorization_code&code=${code}&client_secret=${secretKey}";
        Map<String, Object> map = CommonUtil.beanToMap(authProperties);
        map.put("code", code);
        String tokenUrl = StringUtils.format(template, map);
        String res = HttpUtil.postFormData(tokenUrl, null);
        JSONObject json = JSONObject.parseObject(res);
        String errCode = json.getString("errcode");
        if (errCode != null) {
            throw new OauthException(authProperties.getAuthUrl());
        }
        String uid = json.getString("uid");
        return getExistById(uid,"用户");
    }



    @Override
    public PageData<AuthUser> selectPage(Wrapper<AuthUser> cnd, PageParam pageParam) {
        PageData<AuthUser> pageData = super.selectPage(cnd,pageParam);
        if(pageData.getList().isEmpty()){
            return pageData;
        }
        Set<String> orgIds = pageData.getList().stream().map(AuthUser::getBaseOrgId).collect(Collectors.toSet());
        if(orgIds.isEmpty()){
            return pageData;
        }
        List<AuthOrg> orgs = orgService.listByIds(orgIds);
        Map<String,AuthOrg> map = orgs.stream().collect(Collectors.toMap(AuthOrg::getBaseOrgId, Function.identity()));
        pageData.getList().forEach(authUser -> {
            AuthOrg org = map.get(authUser.getBaseOrgId());
            if (org != null) {
                authUser.setOrgNo(org.getBaseOrgCode());
                authUser.setOrgName(org.getBaseOrgName());
            }
        });
        return pageData;
    }
}
