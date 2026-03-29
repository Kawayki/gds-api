package com.csg.gds.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-03-29
*/
@Data
@TableName("T_GDS_TASK_RECEIPT")
public class GdsTaskReceipt implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "ID",type = IdType.AUTO)
    private Integer id;

    /**
    * 任务ID
    */
    @TableField("TASK_ID")
    private Integer taskId;

    /**
    * 组织编码
    */
    @TableField("ORG_NO")
    private String orgNo;

    /**
    * 组织名称
    */
    @TableField("ORG_NAME")
    private String orgName;

    /**
    * 登录名
    */
    @TableField("LOGIN_NAME")
    private String loginName;

    /**
    * 名称
    */
    @TableField("REAL_NAME")
    private String realName;

    /**
    * 手机号
    */
    @TableField("MOBILE")
    private String mobile;

    /**
    * 是否已读
    */
    @TableField("IS_READ")
    private Integer isRead;

    /**
    * 读取时间
    */
    @TableField("READ_AT")
    private Date readAt;

    /**
    * 创建时间
    */
    @TableField(value = "CREATE_AT",fill = FieldFill.INSERT)
    private Date createAt;


}
