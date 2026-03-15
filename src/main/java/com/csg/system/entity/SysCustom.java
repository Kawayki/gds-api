package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-02-08
*/
@Data
@TableName("T_SYS_CUSTOM")
@ApiModel(value = "SysCustom对象", description = "")
public class SysCustom implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private Integer id;

    @TableField("PARENT_ID")
    private Integer parentId;

    @TableField("NAME")
    private String name;

    @TableField("MODULE")
    private String module;

    @TableField("QUOAT")
    private String quoat;


}
