package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
*   角色权限关联表
* </p>
*
* @author zzz
* @since 2022-07-08
*/
@Data
@TableName("T_SYS_ROLE_GROUP")
@ApiModel(value = "RoleGroup对象", description = "角色权限关联表")
public class RoleGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("role的id")
    @TableField("RID")
    private Integer rid;

    @ApiModelProperty("permission的id")
    @TableField("PID")
    private Integer pid;


    public RoleGroup() {
    }

    public RoleGroup(Integer rid, Integer pid) {
        this.rid = rid;
        this.pid = pid;
    }
}
