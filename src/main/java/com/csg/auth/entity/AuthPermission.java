package com.csg.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

import com.csg.api.model.INode;
import com.csg.api.model.Node;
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
@TableName("T_AUTH_PERMISSION")
@ApiModel(value = "AuthPermission对象", description = "")
public class AuthPermission implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "ID",type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("父节点")
    @TableField("PARENT_ID")
    private String parentId;

    @ApiModelProperty("权限code")
    @TableField("CODE")
    private String code;

    @ApiModelProperty("权限名称")
    @TableField("NAME")
    private String name;

    @ApiModelProperty("描述")
    @TableField("DESCRIPTION")
    private String description;

    @ApiModelProperty("排序号")
    @TableField("SORT")
    private Integer sort;

    @ApiModelProperty("类型（0是菜单，1是行为）")
    @TableField("TYPE")
    private Integer type;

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

    @ApiModelProperty("路由")
    @TableField("URL")
    private String url;


    public Node buildNode(){
        Node node = new Node();
        node.setKey(this.id);
        node.setName(this.name);
        node.setCode(this.id);
        node.setRouter(this.url);
        node.setValue(this.id);
        node.setParentCode(this.parentId);
        node.setSort(this.sort);
        node.setDesc(this.description);
        return node;
    }

}
