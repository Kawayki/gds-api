package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 *   用户角色关联表
 * </p>
 *
 * @author zzz
 * @since 2022-07-08
 */
@Data
@TableName("T_SYS_USER_GROUP")
@ApiModel(value = "UserGroup对象", description = "用户角色关联表")
public class UserGroup implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("user的id")
    @TableField("UID")
    private Integer uid;

    @ApiModelProperty("role的id")
    @TableField("RID")
    private Integer rid;

    public UserGroup() {
    }

    public UserGroup(Integer uid, Integer rid) {
        this.uid = uid;
        this.rid = rid;
    }
}
