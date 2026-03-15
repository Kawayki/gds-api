package com.csg.system.mapper;


import com.csg.system.entity.Role;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RoleMap extends IBaseMapper<Role>{


	@Select("SELECT * FROM CSG_GRID.T_SYS_ROLE WHERE ID IN ( SELECT RID FROM CSG_GRID.T_SYS_USER_GROUP WHERE UID=#{userId} )")
	List<Role> listByUserId(@Param("userId") Integer userId);

}
