package com.csg.api.support.model;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.logging.log4j.util.Strings;

import java.util.HashMap;
import java.util.Map;

@Data
@ApiModel(description = "分页参数")
public class PageParam {

	@ApiModelProperty(value = "页数")
	private int page = 1;
	@ApiModelProperty(value = "数量")
	private int pageSize = -1;
	/*排序属性，多个时用逗号分隔*/
	@ApiModelProperty(value = "分页查询-排序属性，升序")
	protected String orderAsc = null;
	@ApiModelProperty(value = "分页查询-排序属性，降序")
	protected String orderDesc = null;
	/*排序方向asc/desc，默认asc，多个时用逗号分隔*/


	public Map<String, Boolean> getOrders() {
		Map<String, Boolean> orderMap = new HashMap<>();
		if(Strings.isNotBlank(orderAsc)){
			String[] columns = this.orderAsc.split(",");
			for(String column:columns){
				orderMap.put(column, true);
			}
		}
		if(Strings.isNotBlank(orderDesc)){
			String[] columns = this.orderDesc.split(",");
			for(String column:columns){
				orderMap.put(column, false);
			}
		}
		return orderMap;
	}


}
