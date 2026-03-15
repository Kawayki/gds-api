package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

import com.csg.system.entity.enums.OperType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2024-11-19
*/
@Data
@TableName("T_SYS_OPER_LOG")
@ApiModel(value = "SysOperLog对象", description = "")
public class OperLog implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("日志主键")
    @TableId(value = "ID", type = IdType.AUTO)
    private BigInteger id;

    @ApiModelProperty("模块标题")
    @TableField("NAME")
    private String name;

    @ApiModelProperty("操作类型")
    @TableField("OPER_TYPE")
    private OperType operType;

    @ApiModelProperty("方法名称")
    @TableField("METH")
    private String meth;

    @ApiModelProperty("请求方式")
    @TableField("REQ_METH")
    private String reqMeth;



    @ApiModelProperty("请求URL")
    @TableField("OPER_URL")
    private String operUrl;

    @ApiModelProperty("主机地址")
    @TableField("OPER_IP")
    private String operIp;

    @ApiModelProperty("请求参数")
    @TableField("OPER_PARAMS")
    private String operParams;

    @ApiModelProperty("返回参数")
    @TableField("OPER_RES")
    private String operRes;

    @ApiModelProperty("操作状态（0正常 -1异常）")
    @TableField("STATUS")
    private Integer status;


    @ApiModelProperty("操作账号")
    @TableField("ACCOUNT")
    private String account;

    @ApiModelProperty("操作时间")
    @TableField(value = "CREATE_AT",fill = FieldFill.INSERT)
    private Date createAt;


}
