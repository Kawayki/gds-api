package com.csg.gdsWorkMasterPlan.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-03-20
*/
@Data
@TableName(value = "V_ICS_WORK_MASTER_PLAN_DAYS", schema = "CSG_GRID")
public class VIcsWorkMasterPlanDays implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * 市局
    */
    @TableField("BUREAU")
    private String bureau;

    /**
    * 区县局
    */
    @TableField("DEPT_NAME")
    private String deptName;

    /**
    * 地区
    */
    @TableField("AREA")
    private String area;

    /**
    * 单位
    */
    @TableField("TASK_MAIN")
    private String taskMain;

    /**
    * 责任人
    */
    @TableField("MASTER_NAME")
    private String masterName;

    /**
    * 责任人电话
    */
    @TableField("MASTER_PHONE")
    private String masterPhone;

    @TableField("JOB_NUMBER")
    private Integer jobNumber;

    @TableField("TOTAL")
    private Integer total;

    @TableField("DAY1")
    private Integer day1;

    @TableField("DAY2")
    private Integer day2;

    @TableField("DAY3")
    private Integer day3;

    @TableField("DAY4")
    private Integer day4;

    @TableField("DAY5")
    private Integer day5;

    @TableField("DAY6")
    private Integer day6;

    @TableField("DAY7")
    private Integer day7;


}
