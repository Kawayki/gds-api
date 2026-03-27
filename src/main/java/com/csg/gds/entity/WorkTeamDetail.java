package com.csg.gds.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author a
 */
@Data
@TableName("T_WORK_TEAM_DETAIL")
@ApiModel(value = "WorkTeamDetail对象")
public class WorkTeamDetail implements Serializable {

//    @ApiModelProperty("ID")
//    @TableField("ID")
//    private String id;
//
//    @ApiModelProperty("WORK_NAME")
//    @TableField("WORK_NAME")
//    private String workName;
//
//    @ApiModelProperty("PLAN_START_TIME")
//    @TableField("PLAN_START_TIME")
//    private String planStartTime;
//
//    @ApiModelProperty("PLAN_END_TIME")
//    @TableField("PLAN_END_TIME")
//    private String planEndTime;
//
//    @ApiModelProperty("ACTUAL_START_TIME")
//    @TableField("ACTUAL_START_TIME")
//    private String actualStartTime;
//
//    @ApiModelProperty("ACTUAL_END_TIME")
//    @TableField("ACTUAL_END_TIME")
//    private String actualEndTime;
//
//    @ApiModelProperty("STATUS")
//    @TableField("STATUS")
//    private String status;

    @ApiModelProperty("ID")
    @TableField("ID")
    private String id;

    @ApiModelProperty("市局")
    @TableField("BUREAU")
    private String bureau;

    @ApiModelProperty("区县局")
    @TableField("DEPT_NAME")
    private String deptName;

    @ApiModelProperty("地区")
    @TableField("AREA")
    private String area;

    @ApiModelProperty("专业")
    @TableField("SPECIALTY_ONAME")
    private String specialtyOname;

    @ApiModelProperty("作业编号")
    @TableField("WORK_CODE")
    private String workCode;

    @ApiModelProperty("单位")
    @TableField("TASK_MAIN")
    private String taskMain;

    @ApiModelProperty("专业大类")
    @TableField("MAJOR_WIDE")
    private String majorWide;

    @ApiModelProperty("专业细分")
    @TableField("MAJOR")
    private String major;

    @ApiModelProperty("任务类型")
    @TableField("TASK_TYPE")
    private String taskType;

    @ApiModelProperty("风险等级")
    @TableField("RISK_LEVEL")
    private String riskLevel;

    @ApiModelProperty("工作内容")
    @TableField("WORK_CONTENT")
    private String workContent;

    @ApiModelProperty("工作地点")
    @TableField("WORK_PLACE")
    private String workPlace;

    @ApiModelProperty("任务状态")
    @TableField("TASK_STATE")
    private String taskState;

    @ApiModelProperty("工作状态")
    @TableField("WORK_STATUS")
    private String workStatus;

    @ApiModelProperty("计划类型")
    @TableField("PLAN_TYPE")
    private String planType;

    @ApiModelProperty("作业方式")
    @TableField("WORK_MODE")
    private String workMode;

    @ApiModelProperty("最后更新时间")
    @TableField("LAST_UPDATE_TIME")
    private String lastUpdateTime;

    @ApiModelProperty("纬度")
    @TableField("LATITUDE")
    private String latitude;

    @ApiModelProperty("经度")
    @TableField("LONGITUDE")
    private String longitude;

    @ApiModelProperty("工作班组")
    @TableField("WORK_TEAM_ONAME")
    private String workTeamOname;

    @ApiModelProperty("工作名称")
    @TableField("WORK_ONAME")
    private String workOname;

    @ApiModelProperty("计划开始时间")
    @TableField("PLAN_START_TIME")
    private String planStartTime;

    @ApiModelProperty("计划结束时间")
    @TableField("PLAN_END_TIME")
    private String planEndTime;

    @ApiModelProperty("实际开始时间")
    @TableField("ACTUAL_START_TIME")
    private String actualStartTime;

    @ApiModelProperty("实际结束时间")
    @TableField("ACTUAL_END_TIME")
    private String actualEndTime;

    @ApiModelProperty("责任人姓名")
    @TableField("WORK_MASTER_UNAME")
    private String workMasterUname;

    @ApiModelProperty("责任人电话")
    @TableField("WORK_MASTER_PHONE")
    private String workMasterPhone;

    @ApiModelProperty("项目负责人")
    @TableField("PROJECT_MASTER_UNAME")
    private String projectMasterUname;

    @ApiModelProperty("负责人电话")
    @TableField("MASTER_PHONE")
    private String masterPhone;

    @ApiModelProperty("监护人")
    @TableField("SUPERVISOR_UNAME")
    private String supervisorUname;

    @ApiModelProperty("监护人电话")
    @TableField("SUPERVISOR_PHONE")
    private String supervisorPhone;

    @ApiModelProperty("工号")
    @TableField("JOB_NUMBER")
    private String jobNumber;

    @ApiModelProperty("创建时间")
    @TableField("CREATE_TIME")
    private String createTime;
}