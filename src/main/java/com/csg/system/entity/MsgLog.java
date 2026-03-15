package com.csg.system.entity;


import com.baomidou.mybatisplus.annotation.*;
import com.csg.system.entity.enums.MsgType;
import com.csg.system.entity.enums.OrderType;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("T_SYS_MSG_LOG")
@ApiModel(value = "MsgLog", description = "消息表")
public class MsgLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "消息模板类型")
    @TableField("MSG_TYPE")
    private MsgType msgType;

    @ApiModelProperty(value = "接收人")
    @TableField("SEND_TO")
    private String sendTo;


    @ApiModelProperty(value = "发送内容")
    @TableField("CONTENT")
    private String content;

    @ApiModelProperty(value = "发送状态")
    @TableField("SEND_STATUS")
    private int sendStatus;

    @ApiModelProperty(value = "发送结果")
    @TableField("SEND_RES")
    private String sendRes;

    @ApiModelProperty(value = "创建人")
    @TableField("USER_NAME")
    private String userName;

    @ApiModelProperty(value = "是否已读")
    @TableField("IS_READ")
    private Boolean isRead;

    @ApiModelProperty("创建时间")
    @TableField(value = "CREATE_AT", fill = FieldFill.INSERT)
    private Date createAt;

    @ApiModelProperty(value = "工单类型")
    @TableField("ORDER_TYPE")
    private OrderType orderType;

    @ApiModelProperty(value = "工单号")
    @TableField("ORDER_NO")
    private String orderNo;
}
