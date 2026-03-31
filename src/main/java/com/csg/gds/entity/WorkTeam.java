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
@TableName("T_WORK_TEAM")
@ApiModel(value = "WorkTeam对象")
public class WorkTeam implements Serializable {

    @ApiModelProperty("TEAM_ID")
    @TableField("TEAM_ID")
    private String teamId;

    @ApiModelProperty("M_BUREAU")
    @TableField("M_BUREAU")
    private String mBureau;

    @ApiModelProperty("D_BUREAU")
    @TableField("D_BUREAU")
    private String dBureau;

    @ApiModelProperty("TEAM_NAME")
    @TableField("TEAM_NAME")
    private String teamName;

//    @ApiModelProperty("TOTAL")
//    @TableField("TOTAL")
//    private String total;

    @ApiModelProperty("DAY1")
    @TableField("DAY1")
    private String day1;

    @ApiModelProperty("DAY2")
    @TableField("DAY2")
    private String day2;

    @ApiModelProperty("DAY3")
    @TableField("DAY3")
    private String day3;

    @ApiModelProperty("DAY4")
    @TableField("DAY4")
    private String day4;

    @ApiModelProperty("DAY5")
    @TableField("DAY5")
    private String day5;

    @ApiModelProperty("DAY6")
    @TableField("DAY6")
    private String day6;

    @ApiModelProperty("DAY7")
    @TableField("DAY7")
    private String day7;

//    @ApiModelProperty("DAY8")
//    @TableField("DAY8")
//    private String day8;
//
//    @ApiModelProperty("DAY9")
//    @TableField("DAY9")
//    private String day9;
//
//    @ApiModelProperty("DAY10")
//    @TableField("DAY10")
//    private String day10;
//
//    @ApiModelProperty("DAY11")
//    @TableField("DAY11")
//    private String day11;
//
//    @ApiModelProperty("DAY12")
//    @TableField("DAY12")
//    private String day12;
//
//    @ApiModelProperty("DAY13")
//    @TableField("DAY13")
//    private String day13;
//
//    @ApiModelProperty("DAY14")
//    @TableField("DAY14")
//    private String day14;
//
//    @ApiModelProperty("DAY15")
//    @TableField("DAY15")
//    private String day15;
//
//    @ApiModelProperty("DAY16")
//    @TableField("DAY16")
//    private String day16;
//
//    @ApiModelProperty("DAY17")
//    @TableField("DAY17")
//    private String day17;
//
//    @ApiModelProperty("DAY18")
//    @TableField("DAY18")
//    private String day18;
//
//    @ApiModelProperty("DAY19")
//    @TableField("DAY19")
//    private String day19;
//
//    @ApiModelProperty("DAY20")
//    @TableField("DAY20")
//    private String day20;
//
//    @ApiModelProperty("DAY21")
//    @TableField("DAY21")
//    private String day21;
//
//    @ApiModelProperty("DAY22")
//    @TableField("DAY22")
//    private String day22;
//
//    @ApiModelProperty("DAY23")
//    @TableField("DAY23")
//    private String day23;
//
//    @ApiModelProperty("DAY24")
//    @TableField("DAY24")
//    private String day24;
//
//    @ApiModelProperty("DAY25")
//    @TableField("DAY25")
//    private String day25;
//
//    @ApiModelProperty("DAY26")
//    @TableField("DAY26")
//    private String day26;
//
//    @ApiModelProperty("DAY27")
//    @TableField("DAY27")
//    private String day27;
//
//    @ApiModelProperty("DAY28")
//    @TableField("DAY28")
//    private String day28;
//
//    @ApiModelProperty("DAY29")
//    @TableField("DAY29")
//    private String day29;
//
//    @ApiModelProperty("DAY30")
//    @TableField("DAY30")
//    private String day30;
//
//    @ApiModelProperty("DAY31")
//    @TableField("DAY31")
//    private String day31;

//    @ApiModelProperty("DEPARTMENT")
//    @TableField("DEPARTMENT")
//    private String department;
//
//    @ApiModelProperty("TYPE")
//    @TableField("TYPE")
//    private String type;

    @ApiModelProperty("COMPLETED")
    @TableField("COMPLETED")
    private String completed;

    @ApiModelProperty("PLANNED")
    @TableField("PLANNED")
    private String planned;

    @ApiModelProperty("SATURATION")
    @TableField("SATURATION")
    private String saturation;

    @ApiModelProperty("IS_ABNORMAL")
    @TableField("IS_ABNORMAL")
    private String isAbnormal;
}