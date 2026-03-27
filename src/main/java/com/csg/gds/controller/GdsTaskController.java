package com.csg.gds.controller;


import com.csg.gds.entity.GdsTask;
import com.csg.gds.service.GdsTaskService;
import com.csg.api.support.base.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import com.csg.system.audit.AuditLog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.csg.system.entity.enums.OperType;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.logging.log4j.util.Strings;

import java.util.Map;

/**
* <p>
*  GdsTask控制器
* </p>
*
* @author zzz
* @since 2026-03-24
*/
@Api(tags = "供电所待办任务看板")
@RequestMapping("/gdsTask" )
@RestController
public class GdsTaskController extends BaseController<GdsTaskService, GdsTask, Integer> {

    @ApiOperation(value = "发布任务")
    @AuditLog(name = "发布任务", operType = OperType.ADD)
	@PostMapping(value = "/add")
	public RespData<GdsTask> add(@Validated @RequestBody GdsTask bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @ApiOperation(value = "删除任务")
    @AuditLog(name = "删除任务", operType = OperType.DELETE)
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestBody Map<String, Object> params) {
        Integer id = (Integer) params.get("id");
        return RespData.success(service.del(id));
    }

    @ApiOperation(value = "修改任务")
    @AuditLog(name = "修改任务", operType = OperType.UPDATE)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestBody Map<String, Object> params,  GdsTask bean, HttpServletRequest request) {
        Integer id = (Integer) params.get("id");
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }

    @AuditLog(name = "查看全部任务", operType = OperType.SELECT)
    @ApiOperation(value = "分页查看全部任务")
    @GetMapping("/selectPage")
    public RespData<PageData<GdsTask>> selectPage(PageParam param,String createBy){
        LambdaQueryWrapper<GdsTask> cnd = new LambdaQueryWrapper<>();
        cnd.like(Strings.isNotBlank(createBy),GdsTask::getCreateBy, createBy);
        return RespData.success(service.selectPage(cnd,param));
    }
}
