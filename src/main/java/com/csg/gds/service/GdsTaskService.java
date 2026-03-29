package com.csg.gds.service;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.gds.entity.GdsTask;
import com.csg.gds.entity.GdsTaskReceipt;
import com.csg.gds.mapper.GdsTaskMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class GdsTaskService extends BaseService<GdsTaskMap, GdsTask, Integer>{

    @Resource
    private GdsTaskReceiptService gdsTaskReceiptService;

    @Override
    public PageData<GdsTask> selectPage(Wrapper<GdsTask> cnd, PageParam pageParam) {
        PageData<GdsTask> pageData = super.selectPage(cnd, pageParam);
        if (pageData.getList() != null && !pageData.getList().isEmpty()) {
            Set<Integer> taskIds = pageData.getList().stream().map(GdsTask::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<GdsTaskReceipt> receiptCnd = new LambdaQueryWrapper<>();
            receiptCnd.in(GdsTaskReceipt::getTaskId, taskIds);
            List<GdsTaskReceipt> receipts = gdsTaskReceiptService.list(receiptCnd);
            if(receipts.isEmpty()){
                return pageData;
            }
            Map<Integer,List<GdsTaskReceipt>> map = receipts.stream().collect(Collectors.groupingBy(GdsTaskReceipt::getTaskId));
            for (GdsTask task : pageData.getList()) {
                List<GdsTaskReceipt> receiptList = map.get(task.getId());
                if(receiptList == null || receiptList.isEmpty()) continue;
                List<String> targetKeys = receiptList.stream().map(GdsTaskReceipt::getLoginName).collect(Collectors.toList());
                task.setTargetKeys(targetKeys);
            }
        }
        return pageData;
    }
}
