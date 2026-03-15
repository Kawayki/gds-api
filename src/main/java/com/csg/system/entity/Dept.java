package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import com.csg.api.model.INode;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   部门表
* </p>
*
* @author zzz
* @since 2024-10-19
*/
@Data
@TableName("T_SYS_DEPT")
@ApiModel(value = "SysDept对象", description = "部门表")
public class Dept implements Serializable, INode {
    private static final long serialVersionUID = 1L;



    @TableId(value ="ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("父节点")
    @TableField("PARENT_ID")
    private Integer parentId;


    @ApiModelProperty("路径")
    @TableField("PATH")
    private String path;

    @ApiModelProperty("名字")
    @TableField("NAME")
    private String name;


    @ApiModelProperty("排序")
    @TableField("SORT")
    private Integer sort;


    @Override
    public String getKey() {
        return id+"";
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
        return null;
    }

    @Override
    public void setDisabled(Boolean disable) {

    }

    @Override
    public String getDesc() {
        return "";
    }

    @Override
    public void setDesc(String desc) {

    }
}
