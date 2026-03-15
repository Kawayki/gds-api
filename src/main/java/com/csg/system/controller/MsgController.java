package com.csg.system.controller;


import com.csg.api.response.RespData;
import com.csg.api.support.base.BaseController;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.system.entity.MsgLog;
import com.csg.system.entity.User;
import com.csg.system.service.MsgLogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/sys/msg" )
@Api(tags = "MsgController", description = "消息控制器")
@RestController
public class MsgController extends BaseController<MsgLogService, MsgLog, Integer> {


    @RequiresPermissions("system:msg:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<MsgLog>> selectPage(PageParam param) {
        return RespData.success(service.selectPage(param));
    }
}
