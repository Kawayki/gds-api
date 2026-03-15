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
@TableName("T_AUTH_USER_ROLE")
@ApiModel(value = "AuthUserRole对象", description = "")
public class AuthUserRole implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("APP_ID")
    @TableField("APP_ID")
    private String appId;

    @ApiModelProperty("USER_ID")
    @TableField("USER_ID")
    private String userId;

    @ApiModelProperty("ACCOUNT_CODE")
    @TableField("ACCOUNT_CODE")
    private String accountCode;

    @ApiModelProperty("ACCOUNT_ID")
    @TableField("ACCOUNT_ID")
    private String accountId;

    @ApiModelProperty("FULL_NAME")
    @TableField("FULL_NAME")
    private String fullName;

    @ApiModelProperty("AR_ID")
    @TableField("AR_ID")
    private String arId;

    @ApiModelProperty("AR_CODE")
    @TableField("AR_CODE")
    private String arCode;

    @ApiModelProperty("AR_NAME")
    @TableField("AR_NAME")
    private String arName;

}
