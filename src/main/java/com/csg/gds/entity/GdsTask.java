package com.csg.gds.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-03-24
*/
@Data
@TableName("T_GDS_TASK")
public class GdsTask implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * ID
    */
    @ApiModelProperty("任务ID")
    @TableId(value = "ID" ,type = IdType.AUTO)
    private Integer id;

    /**
    * 单位编码
    */
    @ApiModelProperty("待办单位编码")
    @TableField("ORG_NO")
    private String orgNo;

    /**
    * 单位名称
    */
    @ApiModelProperty("待办单位名称")
    @TableField("ORG_NAME")
    private String orgName;

    /**
    * 任务类别
    */
    @ApiModelProperty("任务类别")
    @TableField("TASK_CLASS")
    private String taskClass;

    /**
    * 任务名称
    */
    @ApiModelProperty("任务标题")
    @TableField("TASK_NAME")
    private String taskName;

    /**
    * 任务内容
    */
    @ApiModelProperty("任务内容")
    @TableField("TASK_CONTENT")
    private String taskContent;

    /**
    * 限时时间
    */
    @ApiModelProperty("限办时间")
    @TableField("LIMIT_AT")
    private Date limitAt;

    /**
    * 状态：0待发布，1:发布
    */
    @ApiModelProperty("任务状态")
    @TableField("STATUS")
    private Integer status;

    /**
    * 创建时间
    */
    @ApiModelProperty("创建时间")
    @TableField(value = "CREATE_AT",fill = FieldFill.INSERT)
    private Date createAt;

    /**
    * 创建人
    */
    @ApiModelProperty("创建人")
    @TableField(value ="CREATE_BY",fill = FieldFill.INSERT)
    private String createBy;

    @TableField(exist = false)
    private List<String> targetKeys = new ArrayList<>();

}
