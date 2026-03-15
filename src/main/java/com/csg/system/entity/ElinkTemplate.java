package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   ELINK配置表
* </p>
*
* @author zzz
* @since 2024-11-28
*/
@Data
@TableName("T_SYS_ELINK_TEMPLATE")
@ApiModel(value = "SysElinkTemplate对象", description = "ELINK配置表")
public class ElinkTemplate implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty("名称")
    @TableField("NAME")
    private String name;

    @ApiModelProperty("elink")
    @TableField("ELINK")
    private String elink;


    @ApiModelProperty("推送类型")
    @TableField("SEND_TYPE")
    private String sendType;

    @ApiModelProperty("模板")
    @TableField("TEMPLET")
    private String templet;

    @ApiModelProperty("cron表达式")
    @TableField("CRON")
    private String cron;


    @ApiModelProperty("启用")
    @TableField("ENABLED")
    private int enabled;


    @ApiModelProperty("创建时间")
    @TableField(value = "CREATE_AT",fill = FieldFill.INSERT)
    private Date createAt;


}
