package com.csg.auth.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2025-01-22
*/
@Data
@TableName("T_AUTH_ROLE_PERMISSION")
@ApiModel(value = "AuthRolePermission对象", description = "")
public class AuthRolePermission implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("APP_ID")
    @TableField("APP_ID")
    private String appId;

    @ApiModelProperty("AR_ID")
    @TableField("AR_ID")
    private String arId;

    @ApiModelProperty("AR_CODE")
    @TableField("AR_CODE")
    private String arCode;

    @ApiModelProperty("AM_ID")
    @TableField("AM_ID")
    private String amId;

    @ApiModelProperty("AM_CODE")
    @TableField("AM_CODE")
    private String amCode;

    @ApiModelProperty("AM_TYPE")
    @TableField("AM_TYPE")
    private String amType;


}
