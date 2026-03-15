package com.csg.system.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.system.entity.OperLog;
import com.csg.system.service.OperLogService;
import com.csg.api.support.base.BaseController;
import org.apache.logging.log4j.util.Strings;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * <p>
 * SysOperLog控制器
 * </p>
 *
 * @author zzz
 * @since 2024-11-19
 */
@RequestMapping("/sys/operLog")
@Api(tags = "OperLogController", description = "OperLog控制器")
@RestController
public class OperLogController extends BaseController<OperLogService, OperLog, Integer> {

    @RequiresPermissions("system:operLog:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<OperLog>> selectPage(PageParam param, String name, String operType) {
        LambdaQueryWrapper<OperLog> cnd = new LambdaQueryWrapper<>();
        cnd.eq(Strings.isNotBlank(name), OperLog::getName, name);
        cnd.eq(Strings.isNotBlank(operType), OperLog::getOperType, operType);
        return RespData.success(service.selectPage(cnd,param));
    }


    @RequiresPermissions("system:operLog:del")
    @ApiOperation(value = "分页查询")
    @PostMapping("/del")
    public RespData<Boolean> del(@RequestParam int id) {
        return RespData.success(service.del(id));
    }
}
