package com.csg.auth.mapper;


import com.csg.auth.entity.AuthRole;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AuthRoleMap extends IBaseMapper<AuthRole>{


    @Select("SELECT DISTINCT A.* " +
            "  FROM CSG_GRID.T_AUTH_ROLE A  " +
            "  JOIN CSG_GRID.T_AUTH_USER_ROLE B  " +
            "    ON A.CODE = B.AR_CODE " +
            " WHERE B.USER_ID = #{userId} ")
    List<AuthRole> listByUserId(@Param("userId") String userId);

}
