package com.csg.api.model;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("前端Option")
public class Option implements IOption{

	private Integer id;
	private String title;
	private Object value;

	private String label;

	private List<Option> children;

	public Option(Integer id, String title, Object value) {
		this.id = id;
		this.title = title;
		this.value = value;
		this.label = title;
	}

	public Option(String title, Object value) {
		this.title = title;
		this.value = value;
		this.label = title;
	}
}
