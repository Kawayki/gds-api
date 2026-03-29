package com.csg.gds.controller;


import com.csg.api.service.LoginService;
import com.csg.api.support.exception.FailException;
import com.csg.auth.entity.AuthUser;
import com.csg.gds.entity.GdsTask;
import com.csg.gds.entity.GdsTaskReceipt;
import com.csg.gds.model.GdsTaskReceiptReq;
import com.csg.gds.service.GdsTaskReceiptService;
import com.csg.gds.service.GdsTaskService;
import com.csg.api.support.base.BaseController;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import com.csg.system.audit.AuditLog;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.csg.system.entity.enums.OperType;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.logging.log4j.util.Strings;

import javax.annotation.Resource;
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

    @Resource
    private LoginService loginService;

    @Resource
    private GdsTaskReceiptService receiptService;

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
    public RespData<Boolean> del(@RequestParam  Integer id) {
        return RespData.success(service.del(id));
    }

    @ApiOperation(value = "修改任务")
    @AuditLog(name = "修改任务", operType = OperType.UPDATE)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam  Integer id, Map<String, Object> params) {
        return RespData.success(service.updateByMap(id, params));
    }

    @AuditLog(name = "查看任务", operType = OperType.SELECT)
    @ApiOperation(value = "分页查看任务")
    @GetMapping("/selectPage")
    public RespData<PageData<GdsTask>> selectPage(PageParam param){
        LambdaQueryWrapper<GdsTask> cnd = new LambdaQueryWrapper<>();
        return RespData.success(service.selectPage(cnd,param));
    }


//    @RequiresPermissions("gds:task:publish")
    @ApiOperation(value = "任务发布")
    @AuditLog(name = "任务发布", operType = OperType.UPDATE)
    @PostMapping(value = "/publish")
    public RespData<Boolean> publish(@RequestParam  Integer id) {
        GdsTask task = service.getExistById(id);
        task.setStatus(1);
        return RespData.success(service.updateById(task));
    }


    @ApiOperation(value = "回执保存")
    @AuditLog(name = "回执保存", operType = OperType.UPDATE)
    @PostMapping(value = "/receipt/save")
    public RespData<Boolean> saveReceipt(@RequestBody GdsTaskReceiptReq req) {
        GdsTask task = service.getExistById(req.getTaskId());
        if(task.getStatus().equals(1)) {
            throw new FailException("任务已发布不能修改回执名单");
        }
        return RespData.success(receiptService.saveBatch(req.getTaskId(),req.getTargetKeys()));
    }

    @AuditLog(name = "查看回执", operType = OperType.SELECT)
    @ApiOperation(value = "分页查看回执")
    @GetMapping("/receipt/selectPage")
    public RespData<PageData<GdsTaskReceipt>> selectPage(PageParam param,@RequestParam int taskId){
        LambdaQueryWrapper<GdsTaskReceipt> cnd = new LambdaQueryWrapper<>();
        cnd.eq(GdsTaskReceipt::getTaskId,taskId);
        cnd.orderByDesc(GdsTaskReceipt::getReadAt).orderByAsc(GdsTaskReceipt::getId);
        return RespData.success(receiptService.selectPage(cnd,param));
    }


    @AuditLog(name = "查看全部任务", operType = OperType.SELECT)
    @ApiOperation(value = "分页查看全部任务")
    @GetMapping("/toPublish/selectPage")
    public RespData<PageData<GdsTask>> selectPublishPage(PageParam param){
        AuthUser authUser = loginService.getLoginUser();
        LambdaQueryWrapper<GdsTask> cnd = new LambdaQueryWrapper<>();
        cnd.eq(GdsTask::getCreateBy, authUser.getLoginName());
        if(!authUser.getAuths().contains("gds:task:publish")){
            cnd.eq(GdsTask::getCreateBy, authUser.getLoginName());
        }
        cnd.eq(GdsTask::getStatus, 0);
        return RespData.success(service.selectPage(cnd,param));
    }
}
