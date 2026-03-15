package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

import com.csg.api.model.INode;
import com.csg.system.entity.enums.AuthType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * <p>
 * 权限路由表
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@Data
@TableName("T_SYS_AUTH")
@ApiModel(value = "Auth对象", description = "权限路由表")
public class Auth implements Serializable, INode {
    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "父级节点", required = true)
    @TableField("PARENT_ID")
    @NotNull(message = "父级节点不能为空")
    private Integer parentId;

    @ApiModelProperty(value = "类型 1为菜单，2为接口", required = true)
    @TableField("TYPE")
    @NotNull(message = "类型不能为空")
    private AuthType type;

    @ApiModelProperty(value = "权限名字", required = true)
    @TableField("NAME")
    @NotBlank(message = "权限名字不能为空")
    private String name;

    @ApiModelProperty(value = "编码", required = true)
    @NotBlank(message = "权限编码不能为空")
    @TableField("CODE")
    private String code;

    @ApiModelProperty("路由")
    @TableField("ROUTER")
    private String router;

    @NotNull(message = "状态不能为空")
    @ApiModelProperty(value = "状态 true正常，false失效", required = true)
    @TableField("STATUS")
    private Boolean status;

    @NotNull(message = "公共不能为空")
    @ApiModelProperty(value = "是否公共", required = true)
    @TableField("IS_PUBLIC")
    private Boolean isPublic;

    @ApiModelProperty(value = "内置")
    @TableField("INSTALLED")
    private Boolean installed;

    @ApiModelProperty("备注")
    @TableField("REMARK")
    private String remark;

    @TableField("SORT")
    private Integer sort;

    @TableField("PATH")
    private String path;


    @Override
    public String getKey() {
        return this.id+"";
    }

    @Override
    public void setKey(String id) {

    }

    @Override
    public Boolean getSelectable() {
        return null;
    }

    @Override
    public void setSelectable(Boolean selectable) {

    }

    @Override
    public Boolean getDisabled() {
        return status != null ? !status : null;
    }

    @Override
    public void setDisabled(Boolean disable) {
        this.status = !disable;
    }


    @Override
    public Object getValue() {
        return this.id;
    }

    @Override
    public void setValue(Object value) {

    }

    @Override
    public String getDesc() {
        return "";
    }

    @Override
    public void setDesc(String desc) {

    }
}
