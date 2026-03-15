package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.List;

import com.csg.api.support.base.BaseEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 角色表
 * </p>
 *
 * @author zzz
 * @since 2022-06-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("T_SYS_ROLE")
@ApiModel(value = "RoleEntity对象", description = "角色表")
public class Role implements Serializable {
	private static final long serialVersionUID = 1L;

	@TableId(value = "ID", type = IdType.AUTO)
	@ApiModelProperty(hidden = true)
	private Integer id;

	@NotBlank(message = "角色名不能为空")
	@ApiModelProperty(value = "角色名字", required = true)
	@TableField("NAME")
	private String name;

	@NotBlank(message = "编码不能为空")
	@ApiModelProperty(value = "角色编码", required = true)
	@TableField("CODE")
	private String code;

	@ApiModelProperty("排序")
	@TableField("SORT")
	private Integer sort;

	@ApiModelProperty("状态 true正常，false失效")
	@TableField("STATUS")
	private Boolean status;

	@ApiModelProperty("备注")
	@TableField("REMARK")
	private String remark;

	@ApiModelProperty("是否内置")
	@TableField(value = "INSTALLED")
	private boolean installed;

	@ApiModelProperty("数据权限:1:全部数据,2:本部门数据,3:本部门和子部门数据,4本人数据")
	@TableField(value = "DATA_AUTH")
	private DataAuthType dataAuth;

	@ApiModelProperty(value = "权限id",hidden = true)
	@TableField(exist = false)
	private List<Integer> permissionIds;


	public enum DataAuthType implements BaseEnum<Integer> {
		All(1, "全部数据"),
		MyDept(2, "本部门数据"),
		MyDeptAll(3, "本部门和子部门数据"),
		My(4, "本人数据");

		@EnumValue
		private final int code;
		private final String desc;

		DataAuthType(int code, String desc) {
			this.code = code;
			this.desc = desc;
		}

		@Override
		public Integer getValue() {
			return this.code;
		}

		@Override
		public String getDesc() {
			return this.desc;
		}
	}
}
