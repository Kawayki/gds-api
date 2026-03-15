package com.csg.system.controller;

import com.csg.api.model.Option;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.Role;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.RoleService;
import com.csg.api.support.base.BaseController;
import io.swagger.annotations.ApiImplicitParams;
import org.apache.shiro.authz.annotation.Logical;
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
 * RoleEntity控制器
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@RequestMapping("/sys/role")
@Api(tags = "RoleController", description = "角色控制器")
@RestController
public class RoleController extends BaseController<RoleService, Role, Integer> {


	@RequiresPermissions("system:role:edit")
	@ApiOperation(value = "新增")
	@PostMapping(value = "/add")
	@AuditLog(name = "角色模块", operType = OperType.ADD)
	@ApiImplicitParam(name = "permissionIds", value = "权限id", dataType = "Integer", allowMultiple = true)
	public RespData<Role> save(@Validated Role bean, Integer[] permissionIds) {
		service.add(bean, permissionIds);
		return RespData.success(bean);
	}

	@RequiresPermissions("system:role:edit")
	@ApiOperation(value = "修改")
	@AuditLog(name = "角色模块", operType = OperType.UPDATE)
	@PostMapping(value = "/modify")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "标识", required = true),
			@ApiImplicitParam(name = "permissionIds", value = "权限id", dataType = "Integer", allowMultiple = true),
	})
	public RespData<Boolean> modify(@RequestParam Integer id, Role bean, Integer[] permissionIds, HttpServletRequest request) {
		return RespData.success(service.modify(id, bean, getParamNameSet(request), permissionIds));
	}

	@RequiresPermissions("system:role:delete")
	@ApiOperation(value = "删除")
	@AuditLog(name = "角色模块", operType = OperType.DELETE)
	@ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
	@PostMapping(value = "/del")
	public RespData<Boolean> del(@RequestParam Integer id) {
		return RespData.success(service.del(id));
	}


	@ApiOperation(value = "获取选项")
	@RequiresPermissions(value = {"system:role:select","system:user:edit"},logical = Logical.OR)
	@GetMapping(value = "/listOption")
	public RespData<List<Option>> listOption() {
		return RespData.success(service.listOption());
	}


	@RequiresPermissions("system:role:select")
	@ApiOperation(value = "分页查询")
	@GetMapping("/selectPage")
	public RespData<PageData<Role>> selectPage(PageParam param) {
		return RespData.success(service.selectPage(param));
	}

	@ApiOperation(value = "是否有效")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "标识", required = true),
			@ApiImplicitParam(name = "enable", value = "是否有效", required = true, dataType = "Boolean"),
	})
	@RequiresPermissions("system:role:edit")
	@AuditLog(name = "角色模块", operType = OperType.UPDATE)
	@PostMapping(value = "/enable")
	public RespData<Boolean> enable(@RequestParam Integer id, @RequestParam Boolean enable) {
		return RespData.success(service.enable(id, enable));
	}

}
