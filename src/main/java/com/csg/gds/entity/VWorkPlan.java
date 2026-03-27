package com.csg.gds.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-03-27
*/
@Data
@TableName("V_WORK_PLAN")
public class VWorkPlan implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("BUREAU")
    private String bureau;

    @TableField("DEPT_NAME")
    private String deptName;

    @TableField("AREA")
    private String area;

    @TableField("SPECIALTY_ONAME")
    private String specialtyOname;

    @TableField("WORK_CODE")
    private String workCode;

    @TableField("TASK_MAIN")
    private String taskMain;

    @TableField("MAJOR_WIDE")
    private String majorWide;

    @TableField("MAJOR")
    private String major;

    @TableField("TASK_TYPE")
    private String taskType;

    @TableField("RISK_LEVEL")
    private String riskLevel;

    @TableField("WORK_CONTENT")
    private String workContent;

    @TableField("WORK_PLACE")
    private String workPlace;

    @TableField("TASK_STATE")
    private String taskState;

    @TableField("WORK_STATUS")
    private String workStatus;

    @TableField("PLAN_TYPE")
    private String planType;

    @TableField("WORK_MODE")
    private String workMode;

    @TableField("LAST_UPDATE_TIME")
    private Date lastUpdateTime;

    @TableField("LATITUDE")
    private String latitude;

    @TableField("LONGITUDE")
    private String longitude;

    @TableField("WORK_TEAM_ONAME")
    private String workTeamOname;

    @TableField("WORK_ONAME")
    private String workOname;

    @TableField("PLAN_START_TIME")
    private Date planStartTime;

    @TableField("PLAN_END_TIME")
    private Date planEndTime;

    @TableField("ACTUAL_START_TIME")
    private Date actualStartTime;

    @TableField("ACTUAL_END_TIME")
    private Date actualEndTime;

    @TableField("WORK_MASTER_UNAME")
    private String workMasterUname;

    @TableField("WORK_MASTER_PHONE")
    private String workMasterPhone;

    @TableField("PROJECT_MASTER_UNAME")
    private String projectMasterUname;

    @TableField("MASTER_PHONE")
    private String masterPhone;

    @TableField("SUPERVISOR_UNAME")
    private String supervisorUname;

    @TableField("SUPERVISO_PHONE")
    private String supervisoPhone;

    @TableField("JOB_NUMBER")
    private String jobNumber;

    @TableField("CREATE_TIME")
    private Date createTime;


}
