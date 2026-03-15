package com.csg.api.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("树节点")
public class TreeNode {

	@ApiModelProperty("标识")
	private String key;

	@ApiModelProperty("标题")
	private String title;


	@ApiModelProperty("标签")
	private String label;

	@ApiModelProperty("是否可被选中")
	private Boolean selectable;

	@ApiModelProperty("禁掉")
	private Boolean disable;

	@ApiModelProperty("是否叶子")
	private boolean isLeaf;

	@ApiModelProperty("值")
	private Object value;

	@ApiModelProperty("编码")
	private String code;

	@ApiModelProperty("路由")
	private String router;


	@ApiModelProperty("父节点")
	private String parentCode;

	@ApiModelProperty("描述")
	private String desc;
	@ApiModelProperty("子集")
	private List<TreeNode> children;

	public TreeNode(String key, String title, boolean isLeaf, Object value) {
		this.key = key;
		this.title = title;
		this.label = title;
		this.isLeaf = isLeaf;
		this.value = value;
	}

	public TreeNode() {
	}


	public static TreeNode build(INode iNode){
		TreeNode treeNode = new TreeNode();
		treeNode.setTitle(iNode.getName());
		treeNode.setLabel(iNode.getName());
		treeNode.setDisable(iNode.getDisabled());
		treeNode.setSelectable(iNode.getSelectable());
		treeNode.setValue(iNode.getValue());
		treeNode.setKey(iNode.getKey());
		treeNode.setCode(iNode.getCode());
		treeNode.setParentCode(iNode.getParentCode());
		treeNode.setDesc(iNode.getDesc());
		treeNode.setRouter(iNode.getRouter());
		return treeNode;
	}
}
