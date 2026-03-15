package com.csg.system.controller;


import com.csg.system.entity.SysCustom;
import com.csg.system.service.SysCustomService;
import com.csg.api.support.base.BaseController;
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
*  SysCustom控制器
* </p>
*
* @author zzz
* @since 2026-02-08
*/
@RequestMapping("/sysCustom" )
@Api(tags = "SysCustomController", description = "SysCustom控制器")
@RestController
public class SysCustomController extends BaseController<SysCustomService, SysCustom, Integer> {


	@ApiOperation(value = "新增")
	@PostMapping(value = "/add")
	public RespData<SysCustom> add(@Validated SysCustom bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @ApiOperation(value = "删除")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }


    @ApiOperation(value = "修改")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id,  SysCustom bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }


    @ApiOperation(value = "获取详情")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @GetMapping(value = "/get")
    public RespData<SysCustom> get(@RequestParam Integer id) {
        return RespData.success(service.getById(id));
    }

    @ApiOperation(value = "获取列表")
    @GetMapping("/list")
    public RespData<List<SysCustom>> list(){
        return RespData.success(service.list());
    }

    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<SysCustom>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }
}
