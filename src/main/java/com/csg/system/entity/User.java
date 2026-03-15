package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.csg.api.model.TreeNode;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@Data
@TableName("T_SYS_USER")
@ApiModel(value = "UserEntity对象", description = "用户表")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "账号")
    @TableField("ACCOUNT")
    private String account;

    @ApiModelProperty("密码加密")
    @TableField("PASSWORD")
    @JsonIgnore
    private String password;

    @ApiModelProperty("名字")
    @TableField("NAME")
    private String name;


    @ApiModelProperty("组织编码")
    @TableField("ORG_NO")
    private String orgNo;

    @ApiModelProperty("网格经理ID")
    @TableField("GRID_DIRECTOR_ID")
    private String directorId;


    @ApiModelProperty("性别：1男，2女")
    @TableField("SEX")
    private Integer sex;

    @ApiModelProperty("手机")
    @TableField("MOBILE")
    private String mobile;

    @ApiModelProperty("邮箱")
    @TableField("EMAIL")
    private String email;

    @ApiModelProperty("状态 false禁用，true正常")
    @TableField("STATUS")
    private Boolean status;

    @ApiModelProperty("创建时间")
    @TableField(value = "CREATE_AT", fill = FieldFill.INSERT)
    private Date createAt;

    @ApiModelProperty("更新时间")
    @TableField(value = "UPDATE_AT", fill = FieldFill.UPDATE)
    private Date updateAt;

    @ApiModelProperty("头像地址")
    @TableField("AVATAR")
    private String avatar;

    @ApiModelProperty("加盐")
    @TableField("SALT")
    @JsonIgnore
    private String salt;

    @ApiModelProperty("组织名称")
    @TableField(exist = false)
    private String orgName;

    @ApiModelProperty("头像地址")
    @TableField(exist = false)
    private String avatarUrl;

    @ApiModelProperty("角色组")
    @TableField(exist = false)
    private List<Role> roles;


    @ApiModelProperty("角色ID")
    @TableField(exist = false)
    private Set<Integer> roleIds;


    @TableField(exist = false)
    private List<TreeNode> menus;

    @ApiModelProperty(value = "接口权限", hidden = true)
    @TableField(exist = false)
    private Set<String> auths;

    public User() {
    }

    public User(String account, String password, String name, Integer sex, String mobile, String email) {
        this.account = account;
        this.password = password;
        this.name = name;
        this.sex = sex;
        this.mobile = mobile;
        this.email = email;
    }

    public void decodeAvatar(String path) {
        if (this.avatar != null) {
            this.avatarUrl = path + "/avatar/" + this.avatar;
        }
    }

}
