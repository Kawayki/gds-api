package com.csg.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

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
@TableName("T_AUTH_ORG")
@ApiModel(value = "AuthOrg对象", description = "")
public class AuthOrg implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("组织ID")
    @TableId(value = "BASE_ORG_ID",type = IdType.ASSIGN_UUID)
    private String baseOrgId;

    @ApiModelProperty("单位编号")
    @TableField("BASE_ORG_CODE")
    private String baseOrgCode;

    @ApiModelProperty("组织名称")
    @TableField("BASE_ORG_NAME")
    private String baseOrgName;

    @ApiModelProperty("组织性质/类型")
    @TableField("BASE_ORG_TYPE")
    private String baseOrgType;

    @ApiModelProperty("上级组织ID")
    @TableField("PARENT_BASE_ORG_ID")
    private String parentBaseOrgId;

    @ApiModelProperty("排序号")
    @TableField("SORT_NO")
    private String sortNo;

    @ApiModelProperty("组织描述")
    @TableField("BASE_ORG_DESC")
    private String baseOrgDesc;

    @ApiModelProperty("人资编码")
    @TableField("SAP_HR_ORG_ID")
    private String sapHrOrgId;

    @ApiModelProperty("组织负责人")
    @TableField("MANAGER")
    private String manager;

    @ApiModelProperty("邮政地址")
    @TableField("ADDRESS_ID")
    private String addressId;

    @ApiModelProperty("邮政编码")
    @TableField("ADDRESS_CODE")
    private String addressCode;

    @ApiModelProperty("主营业务")
    @TableField("PRIMARY_BUSINESS")
    private String primaryBusiness;

    @ApiModelProperty("联系人电话")
    @TableField("LINKMAN_PHONE")
    private String linkmanPhone;

    @ApiModelProperty("职能类型")
    @TableField("FUNC_TYPE")
    private String funcType;

    public INode buildNode(){
        Node node = new Node();
        node.setKey(this.baseOrgId);
        node.setName(this.baseOrgName);
        node.setCode(this.baseOrgId);
        node.setValue(this.baseOrgId);
        node.setParentCode(this.parentBaseOrgId);
        return node;
    }
}
