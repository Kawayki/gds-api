package com.csg.system.service;


import com.csg.api.support.base.BaseService;
import com.csg.system.entity.MsgLog;
import com.csg.system.entity.enums.MsgType;
import com.csg.system.entity.enums.OrderType;
import com.csg.system.mapper.MsgLogMap;
import org.springframework.stereotype.Service;

@Service
public class MsgLogService extends BaseService<MsgLogMap, MsgLog, Integer> {


    public MsgLog add(MsgType msgType, String sendTo, String content, int status, String sendRes, String userName, OrderType orderType, String orderNo){
        MsgLog log = new MsgLog();
        log.setMsgType(msgType);
        log.setSendTo(sendTo);
        log.setContent(content);
        log.setSendStatus(status);
        log.setSendRes(sendRes);
        log.setUserName(userName);
        log.setOrderNo(orderNo);
        log.setIsRead(false);
        log.setOrderType(orderType);
        save(log);
        return log;
    }
}
