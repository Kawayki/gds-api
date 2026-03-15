package com.csg.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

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
@TableName("T_AUTH_ROLE")
@ApiModel(value = "AuthRole对象", description = "")
public class AuthRole implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "ID",type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("角色code")
    @TableField("CODE")
    private String code;

    @ApiModelProperty("角色名称")
    @TableField("NAME")
    private String name;

    @ApiModelProperty("描述")
    @TableField("DESCRIPTION")
    private String description;

    @ApiModelProperty("排序号")
    @TableField("SORT")
    private Integer sort;

    @ApiModelProperty("创建时间")
    @TableField("CREATE_TIME")
    private Date createTime;

    @ApiModelProperty("创建人")
    @TableField("CREATE_BY")
    private String createBy;

    @ApiModelProperty("修改时间")
    @TableField("MODIFY_TIME")
    private Date modifyTime;

    @ApiModelProperty("最近修改人")
    @TableField("MODIFY_BY")
    private String modifyBy;

    @ApiModelProperty("应用id")
    @TableField("APPID")
    private String appid;

    @ApiModelProperty("自定义字段")
    @TableField("EXTEND_ATTRS")
    private String extendAttrs;

    @TableField(exist = false)
    private List<String> authIds;

    @TableField(exist = false)
    private List<AuthUserRole> userRoles;
}
