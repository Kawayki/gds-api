package com.csg.system.mapper;


import com.csg.system.entity.Auth;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collection;
import java.util.List;

@Mapper
public interface AuthMap extends IBaseMapper<Auth>{


	List<Auth> getByRoleIds(@Param("roleIds") Collection<Integer> roleIds);


	List<Auth> getMenuByRoleIds(@Param("roleIds") Collection<Integer> roleIds);

	List<Auth> getApiByRoleIds(@Param("roleIds") Collection<Integer> roleIds);

}
