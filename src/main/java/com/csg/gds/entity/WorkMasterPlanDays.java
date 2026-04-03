package com.csg.gds.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
* <p>
*   个人饱和度工作看板视图
* </p>
*
* @author zzz
* @since 2026-03-20
*/
@Data
@TableName(value = "V_ICS_WORK_MASTER_PLAN_DAYS")
public class WorkMasterPlanDays implements Serializable {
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

    /**
    * 类型（预留字段，视图暂无此列）
    */
    @TableField(exist = false)
    private String type;

    // ==================== 饱和度相关字段（非数据库字段） ====================

    /**
    * 第1天饱和度
    */
    @TableField(exist = false)
    private Double saturation1;

    /**
    * 第2天饱和度
    */
    @TableField(exist = false)
    private Double saturation2;

    /**
    * 第3天饱和度
    */
    @TableField(exist = false)
    private Double saturation3;

    /**
    * 第4天饱和度
    */
    @TableField(exist = false)
    private Double saturation4;

    /**
    * 第5天饱和度
    */
    @TableField(exist = false)
    private Double saturation5;

    /**
    * 第6天饱和度
    */
    @TableField(exist = false)
    private Double saturation6;

    /**
    * 第7天饱和度
    */
    @TableField(exist = false)
    private Double saturation7;

    /**
    * 七日日均饱和度
    */
    @TableField(exist = false)
    private Double dailyAvgSaturation;

    /**
    * 连续作业天数
    */
    @TableField(exist = false)
    private Integer continuousDays;

    /**
    * 评价结论（qualified:合格, unqualified:不合格）
    */
    @TableField(exist = false)
    private String evaluation;

}
