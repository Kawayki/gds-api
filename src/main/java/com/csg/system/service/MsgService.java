package com.csg.system.service;

import com.alibaba.fastjson.JSONObject;
import com.csg.api.support.exception.FailException;
import com.csg.api.utils.ElinkUtils;
import com.csg.auth.entity.AuthUser;
import com.csg.system.entity.MsgLog;
import com.csg.system.entity.User;
import com.csg.system.entity.enums.MsgType;
import com.csg.system.entity.enums.OrderType;
import com.csg.system.model.ElinkResVo;
import com.quadtalent.service.client.sdk.ResponseResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.UUID;

@Slf4j
@Service
public class MsgService {


    @Autowired
    private MsgLogService msgLogService;
    private final static String clientId = "722088736e64552098a8231b38e5d96b";
    private final static String clientCode = "gddw_STj_ST1t";
    private final static String appKey = "0da0f96defc7433bb9155376e0698d54";
    private final static String appSecret = "VWT96paIPtjm31jxu4PnZBvN8XPZpCH4";

    private final static String url = "http://10.10.21.65/ebus/tsfehh6eaxxzxgateway/xxzx/xxzx/message-center-service-application";


    @Async
    public void sendSms(Collection<String> sendTos, String content, OrderType orderType, String orderNo) {
        try {
            User user = (User) SecurityUtils.getSubject().getPrincipal();
            String userName = user != null ? user.getName() : null;
            for (String sendTo : sendTos) {
                sendSmsByUser(sendTo, content, userName, orderType, orderNo);
            }
        } catch (Exception e) {
            log.error("sendSms", e);
        }

    }

    @Async
    public void sendElink(Collection<String> sendTos, String content, OrderType orderType, String orderNo) {
        try {
            User user = (User) SecurityUtils.getSubject().getPrincipal();
            String userName = user != null ? user.getName() : null;
            for (String sendTo : sendTos) {
                sendELinkByUser(sendTo, content, userName, orderType, orderNo);
            }
        } catch (Exception e) {
            log.error("sendElink", e);
        }
    }


    public boolean sendSms(String sendTo, String content, OrderType orderType, String orderNo) throws Exception {
        AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
        String userName = user != null ? user.getLoginName() : null;
        return sendSmsByUser(sendTo, content, userName, orderType, orderNo);
    }


    public boolean sendElink(String sendTo, String content, OrderType orderType, String orderNo) throws Exception {
        AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
        String userName = user != null ? user.getLoginName() : null;
        return sendELinkByUser(sendTo, content, userName, orderType, orderNo);
    }


    public boolean sendSmsByUser(String sendTo, String content, String userName, OrderType orderType, String orderNo) throws Exception {
        String serviceCode = "bs.mc.msb.service.send.smsSend";
        //版本号
        String version = "T.2023.12.30";
        MsgLog log = msgLogService.add(MsgType.Sms, sendTo, content, 0, "", userName, orderType, orderNo);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        UUID uuid = UUID.nameUUIDFromBytes(fmt.format(new Date()).getBytes());
        // 输出生成的UUID
        String uuidStr = uuid.toString();
        JSONObject json = new JSONObject();
        json.put("businessSysId", "gddw_STj_ST1t");
        json.put("messageSerNum", log.getId() + "");
        json.put("messageSendBatch", uuidStr);
        json.put("type", "text");
        json.put("content", content);
        json.put("phoneNumber", sendTo);
        ResponseResult res = ElinkUtils.sendMessByJSON(url, clientId, clientCode, appKey, appSecret, serviceCode, version, json.toJSONString());
        if (res.getStatus() != 200 || res.getResult() == null) {
            log.setSendStatus(-1);
            log.setSendRes(res.getError());
            msgLogService.updateById(log);
            throw new FailException(String.format("%s发送失败：%s", sendTo, res.getError()));
        }
        ElinkResVo elinkResVo = JSONObject.parseObject(res.getResult(), ElinkResVo.class);
        log.setSendStatus(elinkResVo.getCode().equals("0") ? 1 : -1);
        log.setSendRes(elinkResVo.getMsg());
        msgLogService.updateById(log);
        if (!elinkResVo.getCode().equals("0")) {
            throw new FailException(String.format("%s发送失败：%s", sendTo, elinkResVo.getMsg()));
        }
        return true;
    }


    public boolean sendELinkByUser(String sendTo, String content, String userName, OrderType orderType, String orderNo) throws Exception {
        String serviceCode = "bs.mc.msb.service.send.sendElink";
        //版本号
        String version = "T.2023.12.30";
        MsgLog log = msgLogService.add(MsgType.Sms, sendTo, content, 0, "", userName, orderType, orderNo);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");

        JSONObject json = new JSONObject();
        json.put("businessSysId", "gddw_STj_ST1t");
        json.put("messageId", log.getId() + "");
        json.put("messageSendBatch", fmt.format(new Date()));
        json.put("type", "text");
        json.put("content", content);
        json.put("phone", sendTo);
        ResponseResult res = ElinkUtils.sendMessByJSON(url, clientId, clientCode, appKey, appSecret, serviceCode, version, json.toJSONString());
        if (res.getStatus() != 200 || res.getResult() == null) {
            log.setSendStatus(-1);
            log.setSendRes(res.getError());
            msgLogService.updateById(log);
            throw new FailException(String.format("%s发送失败：%s", sendTo, res.getError()));
        }
        ElinkResVo elinkResVo = JSONObject.parseObject(res.getResult(), ElinkResVo.class);
        log.setSendStatus(elinkResVo.getErrMsg().equals("ok") ? 1 : -1);
        log.setSendRes(elinkResVo.getErrMsg());
        msgLogService.updateById(log);
        if (!elinkResVo.getErrMsg().equals("ok")) {
            throw new FailException(String.format("%s发送失败：%s", sendTo, elinkResVo.getErrMsg()));
        }
        return true;
    }
}
