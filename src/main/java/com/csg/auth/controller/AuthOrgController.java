package com.csg.auth.controller;


import com.csg.auth.entity.AuthOrg;
import com.csg.auth.service.AuthOrgService;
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
*  AuthOrg控制器
* </p>
*
* @author zzz
* @since 2025-01-20
*/
@RequestMapping("/auth" )
@Api(tags = "AuthOrgController", description = "AuthOrg控制器")
@RestController
public class AuthOrgController extends BaseController<AuthOrgService, AuthOrg, Integer> {


	@ApiOperation(value = "新增")
	@PostMapping(value = "/OrgCreateService",produces = "application/json;charset=UTF-8")
	public String add(@RequestBody String text) throws Exception{
        return service.saveBean(text);
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "/OrgDeleteService",produces = "application/json;charset=UTF-8")
    public String del(@RequestBody String text) throws Exception{
        return service.deleteBean(text);
    }


    @ApiOperation(value = "修改")
    @PostMapping(value = "/OrgUpdateService",produces = "application/json;charset=UTF-8")
    public String modify(@RequestBody String text) throws Exception{
        return service.updateBean(text);
    }


    @ApiOperation(value = "分页查询")
    @GetMapping("/org/selectPage")
    public RespData<PageData<AuthOrg>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }
}
