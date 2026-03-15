package com.csg.system.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.TreeNode;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.Auth;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.AuthService;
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
 * PermissionEntity控制器
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@RequestMapping("/sys/auth")
@Api(tags = "AuthController", description = "权限控制器")
@RestController
public class AuthController extends BaseController<AuthService, Auth, Integer> {


	@RequiresPermissions("system:auth:edit")
	@ApiOperation(value = "新增")
	@AuditLog(name = "权限模块", operType = OperType.ADD)
	@PostMapping(value = "/add")
	public RespData<Auth> add(@Validated Auth bean) {
		service.add(bean);
		return RespData.success(bean);
	}

	@RequiresPermissions("system:auth:delete")
	@ApiOperation(value = "删除")
	@ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
	@AuditLog(name = "权限模块", operType = OperType.DELETE)
	@PostMapping(value = "/del")
	public RespData<Boolean> del(@RequestParam Integer id) {
		return RespData.success(service.del(id));
	}


	@RequiresPermissions("system:auth:edit")
	@ApiOperation(value = "修改")
	@ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
	@AuditLog(name = "权限模块", operType = OperType.UPDATE)
	@PostMapping(value = "/modify")
	public RespData<Boolean> modify(@RequestParam Integer id, Auth bean, HttpServletRequest request) {
		return RespData.success(service.modify(id, bean, getParamNameSet(request)));
	}


	@RequiresPermissions(value = {"system:auth:select","system:role:edit"},logical = Logical.OR)
	@ApiOperation(value = "获取树列")
	@GetMapping("/treeOption")
	public RespData<List<TreeNode>> treeOption() {
		return RespData.success(service.buildTree());
	}


	@RequiresPermissions(value = {"system:auth:select","system:role:edit"},logical = Logical.OR)
	@ApiOperation(value = "获取菜单树列")
	@GetMapping("/treeMenu")
	public RespData<List<TreeNode>> treeMenu() {
		return RespData.success(service.buildMenu());
	}


	@RequiresPermissions("system:auth:select")
	@ApiOperation(value = "分页查询")
	@GetMapping("/selectPage")
	@ApiImplicitParam(name = "parentId", value = "父节点id")
	public RespData<PageData<Auth>> selectPage(PageParam param, int parentId) {
		QueryWrapper<Auth> cnd = new QueryWrapper<>();
		cnd.eq("parent_id", parentId);
		return RespData.success(service.selectPage(cnd, param));
	}

	@RequiresPermissions("system:auth:edit")
	@ApiOperation(value = "是否有效")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "标识", required = true),
			@ApiImplicitParam(name = "enable", value = "是否有效", required = true, dataType = "Boolean"),
	})
	@AuditLog(name = "权限模块", operType = OperType.UPDATE)
	@PostMapping(value = "/enable")
	public RespData<Boolean> enable(@RequestParam Integer id, @RequestParam Boolean enable) {
		return RespData.success(service.enable(id, enable));
	}
}
