package com.csg.system.controller;


import com.csg.system.audit.AuditLog;
import com.csg.system.entity.ElinkTemplate;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.ElinkTemplateService;
import com.csg.api.support.base.BaseController;
import com.csg.system.service.MsgService;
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

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* <p>
*  SysElinkTemplate控制器
* </p>
*
* @author zzz
* @since 2024-11-28
*/
@RequestMapping("/sys/elink/template" )
@Api(tags = "SysElinkTemplateController", description = "ElinkTemplate控制器")
@RestController
public class ElinkTemplateController extends BaseController<ElinkTemplateService, ElinkTemplate, Integer> {


    @Resource
    private MsgService msgService;

    @AuditLog(name = "Elink模板", operType = OperType.ADD)
	@ApiOperation(value = "新增")
	@PostMapping(value = "/add")
	public RespData<ElinkTemplate> add(@Validated ElinkTemplate bean) {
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
    public RespData<Boolean> modify(@RequestParam Integer id, ElinkTemplate bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }

    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<ElinkTemplate>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }

    @AuditLog(name = "Elink配置", operType = OperType.UPDATE)
    @ApiOperation(value = "启用")
    @PostMapping("/enable")
    public RespData<Boolean> enable(@RequestParam int id,@RequestParam boolean enable){
        return RespData.success(service.updateByField(id,"enabled",enable));
    }

    @AuditLog(name = "Elink推送", operType = OperType.ADD)
    @ApiOperation(value = "发送消息")
    @PostMapping("/sendMsg")
    public RespData<Boolean> sendMsg(@RequestParam String msgType,@RequestParam String sendTo,@RequestParam String content) throws Exception{
        if("sms".equals(msgType)){
            return RespData.success(msgService.sendSms(sendTo,content,null,null));
        }else if("elink".equals(msgType)){
            return RespData.success(msgService.sendElink(sendTo,content,null,null));
        }
        return RespData.fail("参数错误，发送失败");
    }
}
