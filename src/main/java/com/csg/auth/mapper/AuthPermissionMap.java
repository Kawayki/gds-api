package com.csg.auth.mapper;


import com.csg.auth.entity.AuthPermission;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AuthPermissionMap extends IBaseMapper<AuthPermission>{

    @Select(" SELECT DISTINCT A.*  " +
            "  FROM CSG_GRID.T_AUTH_PERMISSION A  " +
            "  JOIN CSG_GRID.T_AUTH_ROLE_PERMISSION B " +
            "    ON A.ID = B.AM_ID " +
            "  JOIN CSG_GRID.T_AUTH_USER_ROLE C " +
            "    ON B.AR_CODE = C.AR_CODE " +
            " WHERE C.USER_ID =  #{userId} ORDER BY A.SORT")
    List<AuthPermission> listByUserId(@Param("userId") String userId);

}
