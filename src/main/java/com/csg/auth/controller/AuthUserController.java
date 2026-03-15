package com.csg.auth.controller;


import com.csg.auth.dto.ReqDto;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.service.AuthUserService;
import com.csg.api.support.base.BaseController;
import com.csg.system.entity.User;
import io.swagger.annotations.ApiImplicitParams;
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
*  AuthUser控制器
* </p>
*
* @author zzz
* @since 2025-01-20
*/
@RequestMapping("/auth" )
@Api(tags = "AuthUserController", description = "AuthUser控制器")
@RestController
public class AuthUserController extends BaseController<AuthUserService, AuthUser, String> {


	@ApiOperation(value = "新增")
	@PostMapping(value = "/UserCreateService",produces = "application/json;charset=UTF-8")
	public String add(@RequestBody String text) throws Exception{
        return service.saveBean(text);
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "/UserDeleteService",produces = "application/json;charset=UTF-8")
    public String del(@RequestBody String text) throws Exception{
        return service.deleteBean(text);
    }


    @ApiOperation(value = "修改")
    @PostMapping(value = "/UserUpdateService",produces = "application/json;charset=UTF-8")
    public String modify(@RequestBody String text) throws Exception{
        return service.updateBean(text);
    }




}
