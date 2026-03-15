package com.csg.auth.entity;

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
*   
* </p>
*
* @author zzz
* @since 2025-01-20
*/
@Data
@TableName("T_AUTH_POST")
@ApiModel(value = "AuthPost对象", description = "")
public class AuthPost implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("岗位ID")
    @TableId(value = "BASE_POST_ID",type = IdType.ASSIGN_UUID)
    private String basePostId;

    @ApiModelProperty("岗位名称")
    @TableField("BASE_POST_NAME")
    private String basePostName;

    @ApiModelProperty("岗位编码")
    @TableField("BASE_POST_CODE")
    private String basePostCode;

    @ApiModelProperty("所属组织ID")
    @TableField("BASE_ORG_ID")
    private String baseOrgId;

    @ApiModelProperty("备注")
    @TableField("BASE_POST_DESC")
    private String basePostDesc;

    @ApiModelProperty("岗位类型")
    @TableField("BASE_POST_TYPE")
    private String basePostType;

    @ApiModelProperty("存放标准岗位的id")
    @TableField("CORRELATION_ID")
    private String correlationId;

    @ApiModelProperty("岗位专业类别")
    @TableField("POST_SPECIALTY_SORT")
    private String postSpecialtySort;

    @ApiModelProperty("岗位性质")
    @TableField("POST_NATURE")
    private String postNature;

    @ApiModelProperty("有效时间")
    @TableField("VALID_TIME")
    private Date validTime;

    @ApiModelProperty("岗位来源")
    @TableField("POST_SOURCE")
    private String postSource;

    @ApiModelProperty("撤销时间")
    @TableField("CANCELTIME")
    private Date canceltime;


}
