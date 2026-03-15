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
@TableName("T_AUTH_ROLE_DATA")
@ApiModel(value = "AuthRoleData对象", description = "")
public class AuthRoleData implements Serializable {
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

    @ApiModelProperty("DATA_ID")
    @TableField("DATA_ID")
    private String dataId;

    @ApiModelProperty("DATA_TYPE")
    @TableField("DATA_TYPE")
    private String dataType;


}
