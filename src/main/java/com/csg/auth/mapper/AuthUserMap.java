package com.csg.auth.mapper;


import com.csg.auth.entity.AuthUser;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AuthUserMap extends IBaseMapper<AuthUser>{

}
