package com.csg.gds.controller;

import com.csg.gds.entity.WorkMasterPlanDays;
import com.csg.gds.service.WorkMasterPlanDaysService;
import com.csg.api.response.RespData;
import com.csg.api.support.base.BaseController;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RequiresPermissions("workPlan:workMaster")
@Api(tags = "个人饱和度工作看板")
@RequestMapping("/workMasterPlan")
@RestController
public class WorkMasterPlanDaysController extends BaseController<WorkMasterPlanDaysService, WorkMasterPlanDays, Integer> {

	// @RequiresAuthentication
	@ApiOperation(value = "分页查询工作计划天数")
	@GetMapping("/selectPage")
	public RespData<PageData<WorkMasterPlanDays>> selectPage(PageParam param) {
		return RespData.success(service.selectPage(param));
	}
}
