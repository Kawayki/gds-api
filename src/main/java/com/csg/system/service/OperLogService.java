package com.csg.system.service;


import com.csg.system.entity.OperLog;
import com.csg.system.mapper.OperLogMap;
import com.csg.api.support.base.BaseService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

@Service
public class OperLogService extends BaseService<OperLogMap, OperLog, Integer>{


    @Async
    public void saveLog(OperLog log){
        add(log);
    }
}
