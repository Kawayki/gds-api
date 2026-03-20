package com.csg.gdsWorkMasterPlan.controller;

import com.csg.gdsWorkMasterPlan.entity.VIcsWorkMasterPlanDays;
import com.csg.gdsWorkMasterPlan.service.VIcsWorkMasterPlanDaysService;
import com.csg.api.response.RespData;
import com.csg.api.support.base.BaseController;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "个人饱和度工作看板")
@RequestMapping("/workMasterPlan")
@RestController
public class VIcsWorkMasterPlanDaysController extends BaseController<VIcsWorkMasterPlanDaysService, VIcsWorkMasterPlanDays, Integer> {

	// @RequiresAuthentication
	@ApiOperation(value = "分页查询工作计划天数")
	@GetMapping("/selectPage")
	public RespData<PageData<VIcsWorkMasterPlanDays>> selectPage(PageParam param) {
		return RespData.success(service.selectPage(param));
	}
}
