package com.csg.gds.controller;


import com.csg.gds.entity.VWorkPlan;
import com.csg.gds.service.VWorkPlanService;
import com.csg.api.support.base.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
* <p>
*  VWorkPlan控制器
* </p>
*
* @author zzz
* @since 2026-03-27
*/
@RequestMapping("/WorkPlan" )
@RestController
public class VWorkPlanController extends BaseController<VWorkPlanService, VWorkPlan, Integer> {

    @Value("${dev.date-offset.enabled:false}")
    private boolean devDateOffsetEnabled;


	@PostMapping(value = "/add")
	public RespData<VWorkPlan> add(@Validated VWorkPlan bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }


    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id,  VWorkPlan bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }


    @GetMapping(value = "/get")
    public RespData<VWorkPlan> get(@RequestParam Integer id) {
        return RespData.success(service.getById(id));
    }

    @GetMapping("/list")
    public RespData<List<VWorkPlan>> list(){
        return RespData.success(service.list());
    }

    @GetMapping("/selectPage")
    public RespData<PageData<VWorkPlan>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }

    @GetMapping("/getMasterDaysDetail")
    public RespData<List<VWorkPlan>> getDetail(
            @RequestParam String masterName,
            @RequestParam Date startTime,
            @RequestParam Date endTime) {
        if (devDateOffsetEnabled) {
            long offsetDays = getDevDateOffsetDays(startTime);
            if (offsetDays != 0) {
                startTime = new Date(startTime.getTime() + TimeUnit.DAYS.toMillis(offsetDays));
                endTime = new Date(endTime.getTime() + TimeUnit.DAYS.toMillis(offsetDays));
            }
        }
        LambdaQueryWrapper<VWorkPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(masterName), VWorkPlan::getWorkMasterUname, masterName);
        wrapper.le(VWorkPlan::getPlanStartTime, endTime);
        wrapper.ge(VWorkPlan::getPlanEndTime, startTime);
        wrapper.orderByDesc(VWorkPlan::getPlanStartTime);
        return RespData.success(service.list(wrapper));
    }

    /**
     * 计算开发环境日期偏移天数：数据库最早计划日期 - 前端传入的起始日期（以天为单位）
     */
    private long getDevDateOffsetDays(Date startTime) {
        try {
            LambdaQueryWrapper<VWorkPlan> anchorWrapper = new LambdaQueryWrapper<>();
            anchorWrapper.select(VWorkPlan::getPlanStartTime);
            anchorWrapper.orderByAsc(VWorkPlan::getPlanStartTime);
            anchorWrapper.last("LIMIT 1");
            VWorkPlan earliest = service.getOne(anchorWrapper, false);
            if (earliest == null || earliest.getPlanStartTime() == null) {
                return 0;
            }
            long diffMs = earliest.getPlanStartTime().getTime() - startTime.getTime();
            return TimeUnit.MILLISECONDS.toDays(diffMs);
        } catch (Exception e) {
            return 0;
        }
    }
}
