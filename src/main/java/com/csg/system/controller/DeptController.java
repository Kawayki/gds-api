package com.csg.system.controller;


import com.csg.api.model.TreeNode;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.Dept;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.DeptService;
import com.csg.api.support.base.BaseController;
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
*  SysDept控制器
* </p>
*
* @author zzz
* @since 2024-10-19
*/
@RequestMapping("/sys/dept" )
@Api(tags = "DeptController", description = "SysDept控制器")
@RestController
public class DeptController extends BaseController<DeptService, Dept, Integer> {


	@ApiOperation(value = "新增")
    @RequiresPermissions("system:dept:edit")
    @AuditLog(name = "部门模块", operType = OperType.ADD)
	@PostMapping(value = "/add")
	public RespData<Dept> add(@Validated Dept bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @ApiOperation(value = "删除")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @RequiresPermissions("system:dept:delete")
    @AuditLog(name = "部门模块", operType = OperType.DELETE)
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }


    @ApiOperation(value = "修改")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    @RequiresPermissions("system:dept:edit")
    @AuditLog(name = "部门模块", operType = OperType.UPDATE)
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id, Dept bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }

    @ApiOperation(value = "获取部门树列")
    @RequiresPermissions(value = {"system:dept:edit","system:user:edit"})
    @GetMapping("/treeMenu")
    public RespData<List<TreeNode>> treeMenu() {
        return RespData.success(service.buildMenu());
    }
}
