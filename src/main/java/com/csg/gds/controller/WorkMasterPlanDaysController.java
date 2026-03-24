package com.csg.gds.controller;

import com.csg.gds.entity.WorkMasterPlanDays;
import com.csg.gds.service.WorkMasterPlanDaysService;
import com.csg.api.response.RespData;
import com.csg.api.support.base.BaseController;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RequiresPermissions("workPlan:workMaster")
@Api(tags = "个人饱和度工作看板")
@RequestMapping("/workMasterPlan")
@RestController
public class WorkMasterPlanDaysController extends BaseController<WorkMasterPlanDaysService, WorkMasterPlanDays, Integer> {

	// @RequiresAuthentication
	@ApiOperation(value = "分页查询工作计划天数")
	@GetMapping("/selectPage")
	public RespData<PageData<WorkMasterPlanDays>> selectPage(
			@RequestParam(defaultValue = "1") int page,
			@RequestParam(defaultValue = "10") int pageSize,
			@RequestParam(required = false) String deptName,
			@RequestParam(required = false) String type,
			@RequestParam(required = false) String masterName) {
		PageParam param = new PageParam();
		param.setPage(page);
		param.setPageSize(pageSize);
		LambdaQueryWrapper<WorkMasterPlanDays> wrapper = new LambdaQueryWrapper<>();
		wrapper.like(StringUtils.isNotBlank(deptName), WorkMasterPlanDays::getDeptName, deptName);
		wrapper.eq(StringUtils.isNotBlank(type), WorkMasterPlanDays::getType, type);
		wrapper.like(StringUtils.isNotBlank(masterName), WorkMasterPlanDays::getMasterName, masterName);
		return RespData.success(service.selectPage(wrapper, param));
	}
}
