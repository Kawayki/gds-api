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

    @ApiModelProperty("TEAM_NAME")
    @TableField("TEAM_NAME")
    private String teamName;

    @ApiModelProperty("DEPARTMENT")
    @TableField("DEPARTMENT")
    private String department;

    @ApiModelProperty("TYPE")
    @TableField("TYPE")
    private String type;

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