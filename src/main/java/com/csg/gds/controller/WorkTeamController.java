package com.csg.gds.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.gds.entity.WorkTeam;
import com.csg.gds.entity.WorkTeamDetail;
import com.csg.gds.service.WorkTeamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.logging.log4j.util.Strings;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author a
 */
@RequestMapping("/workTeam")
@Api(tags = "WorkTeamController")
@RestController
public class WorkTeamController {

    @Resource
    private WorkTeamService workTeamService;

    //@RequiresPermissions("workTeam:option")
    @ApiOperation(value = "option查询")
    @GetMapping("/option")
    public RespData<PageData<WorkTeam>> option(PageParam param) {
        LambdaQueryWrapper<WorkTeam> cnd = new LambdaQueryWrapper<>();
        //param
        return RespData.success(workTeamService.selectPage(cnd, param));
    }

    //@RequiresPermissions("workTeam:select")
    @ApiOperation(value = "分页查询")
    @GetMapping("/selectPage")
    public RespData<PageData<WorkTeam>> selectPage(PageParam param, String timeRange, String department, String type) {
        LambdaQueryWrapper<WorkTeam> cnd = new LambdaQueryWrapper<>();
        //timeRange
        //cnd.eq(Strings.isNotEmpty(department), WorkTeam::getDepartment, department);
        //cnd.eq(Strings.isNotEmpty(type), WorkTeam::getType, type);
        return RespData.success(workTeamService.selectPage(cnd, param));
    }

    //@RequiresPermissions("workTeam:detail")
    @ApiOperation(value = "detail查询")
    @GetMapping("/detail")
    public RespData<List<WorkTeamDetail>> detail(String teamId, String date) {
        //teamId, date
        return RespData.success(workTeamService.getMapper().detail(teamId, date));
    }
}