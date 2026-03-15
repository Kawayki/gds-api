package com.csg.api.support.model;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "分页对象")
public class PageData<T> {

	@ApiModelProperty(value = "数据")
	private List<T> list;
	@ApiModelProperty(value = "数量")
	private long pageSize;
	@ApiModelProperty(value = "总数")
	private long total;
	@ApiModelProperty(value = "页数")
	private long page;



	public PageData(List<T> list, long pageSize, long total, long page) {
		this.list = list;
		this.pageSize = pageSize;
		this.total = total;
		this.page = page;
	}

	public PageData(IPage<T> iPage){
		this.list = iPage.getRecords();
		this.pageSize = iPage.getSize();
		this.total = iPage.getTotal();
		this.page = iPage.getCurrent();
	}


}
