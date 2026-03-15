package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.csg.api.model.INode;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.io.Serializable;

@Data
@TableName("V_ODS_ORG")
@ApiModel(value = "组织对象", description = "权限路由表")
public class OdsOrg implements Serializable, INode {
    @TableId("ORG_NO")
    private String orgNo;

    @TableField("ORG_NAME")
    private String orgName;

    @TableField("ORG_SHORT_NAME")
    private String orgShortName;

    @TableField("ORG_PATH")
    private String orgPath;

    @TableField("P_ORG_NO")
    private String pOrgNo;

    @Override
    public Integer getId() {
        return null;
    }

    @Override
    public void setId(Integer id) {

    }

    @Override
    public String getKey() {
        return this.orgNo;
    }

    @Override
    public void setKey(String id) {

    }

    @Override
    public Integer getParentId() {
        return null;
    }

    @Override
    public void setParentId(Integer parentId) {

    }

    @Override
    public String getName() {
        return this.orgName;
    }

    @Override
    public void setName(String name) {
        this.orgName = name;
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
    public String getCode() {
        return this.orgNo;
    }

    @Override
    public void setCode(String code) {
        this.orgNo = code;
    }

    @Override
    public String getParentCode() {
        return this.pOrgNo;
    }

    @Override
    public void setParentCode(String code) {
        this.pOrgNo = code;
    }

    @Override
    public Object getValue() {
        return this.orgNo;
    }

    @Override
    public void setValue(Object value) {
        this.orgNo = value.toString();
    }

    @Override
    public String getDesc() {
        return "";
    }

    @Override
    public void setDesc(String desc) {

    }
}
