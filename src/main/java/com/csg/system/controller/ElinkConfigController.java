package com.csg.system.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.model.Option;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.ElinkConfig;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.ElinkConfigService;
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
 * SysElinkConfig控制器
 * </p>
 *
 * @author zzz
 * @since 2024-10-31
 */
@RequestMapping("/sys/elink/config")
@Api(tags = "ElinkConfigController", description = "ElinkConfig控制器")
@RestController
public class ElinkConfigController extends BaseController<ElinkConfigService, ElinkConfig, Integer> {

    @AuditLog(name = "Elink配置", operType = OperType.ADD)
    @ApiOperation(value = "新增")
    @PostMapping(value = "/add")
    public RespData<ElinkConfig> add(@Validated ElinkConfig bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @AuditLog(name = "Elink配置", operType = OperType.DELETE)
    @ApiOperation(value = "删除")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }

    @AuditLog(name = "Elink配置", operType = OperType.UPDATE)
    @ApiOperation(value = "修改")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id, ElinkConfig bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }


    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<ElinkConfig>> selectPage(PageParam param, String name) {
        LambdaQueryWrapper<ElinkConfig> cnd = new LambdaQueryWrapper<>();
        cnd.like(Strings.isNotBlank(name), ElinkConfig::getName, name);
        return RespData.success(service.selectPage(cnd, param));
    }

    @ApiOperation(value = "获取选项")
    @GetMapping(value = "/listOption")
    public RespData<List<Option>> listOption() {
        return RespData.success(service.listOption());
    }
}
