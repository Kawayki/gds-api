package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
* @since 2024-10-31
*/
@Data
@TableName("T_SYS_ELINK_CONFIG")
@ApiModel(value = "SysElinkConfig对象", description = "ELINK配置表")
public class ElinkConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("elink接口名称")
    @TableField("NAME")
    private String name;

    @ApiModelProperty("url")
    @TableField("GATEWAY_URL")
    private String gatewayUrl;

    @ApiModelProperty("客户端ID")
    @TableField("CLIENT_ID")
    private String clientId;

    @ApiModelProperty("客户端编码")
    @TableField("CLIENT_CODE")
    private String clientCode;

    @ApiModelProperty("ak")
    @TableField("APP_KEY")
    private String appKey;

    @ApiModelProperty("sk")
    @TableField("APP_SECRET")
    private String appSecret;

    @ApiModelProperty("服务编码")
    @TableField("SERVICE_CODE")
    private String serviceCode;

    @ApiModelProperty("版本")
    @TableField("VERSION_CODE")
    private String versionCode;

    @TableField("CREATE_AT")
    private Date createAt;


}
