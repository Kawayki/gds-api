package com.csg.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

import com.csg.api.model.TreeNode;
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
@TableName("T_AUTH_USER")
@ApiModel(value = "AuthUser对象", description = "")
public class AuthUser implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("用户ID")
    @TableId(value = "USER_ID",type = IdType.ASSIGN_UUID)
    private String userId;

    @ApiModelProperty("用户登录名")
    @TableField("LOGIN_NAME")
    private String loginName;

    @ApiModelProperty("姓名")
    @TableField("REAL_NAME")
    private String realName;

    @ApiModelProperty("密码")
    @TableField("PWD")
    private String pwd;

    @ApiModelProperty("用户状态")
    @TableField("USER_STATUS")
    private Integer userStatus;

    @ApiModelProperty("性别")
    @TableField("GENDER")
    private String gender;

    @ApiModelProperty("身份证号")
    @TableField("IDENTITY_NO")
    private String identityNo;

    @ApiModelProperty("生日")
    @TableField("BIRTHDAY")
    private Date birthday;

    @ApiModelProperty("手机")
    @TableField("MOBILE")
    private String mobile;

    @ApiModelProperty("办公座机")
    @TableField("OFFICE_PHONE")
    private String officePhone;

    @ApiModelProperty("用户邮件")
    @TableField("EMAIL")
    private String email;

    @ApiModelProperty("工号")
    @TableField("EMPLOY_NO")
    private String employNo;

    @ApiModelProperty("岗位ids")
    @TableField("BASE_POSTID")
    private String basePostid;

    @ApiModelProperty("职称")
    @TableField("JOB")
    private String job;

    @ApiModelProperty("职务")
    @TableField("DUTY")
    private String duty;

    @ApiModelProperty("文化程度")
    @TableField("DEGREE_CODE")
    private String degreeCode;

    @ApiModelProperty("备注")
    @TableField("COMMENTS")
    private String comments;

    @ApiModelProperty("机构ID")
    @TableField("BASE_ORG_ID")
    private String baseOrgId;

    @ApiModelProperty("人资编码")
    @TableField("SAP_HR_USER_ID")
    private String sapHrUserId;

    @ApiModelProperty("加盐")
    @TableField("USER_TYPE")
    private String userType;

    @ApiModelProperty("临时用户生效时间")
    @TableField("START_DATE")
    private Date startDate;

    @ApiModelProperty("临时用户失效时间")
    @TableField("END_DATE")
    private Date endDate;

    @TableField("SALT")
    private String salt;

    @TableField(exist = false)
    private List<AuthRole> roles;

    @TableField(exist = false)
    private Set<String> auths;

    @TableField(exist = false)
    private List<TreeNode> menus;

    @TableField(exist = false)
    private String orgNo;

    @TableField(exist = false)
    private String orgName;



}
