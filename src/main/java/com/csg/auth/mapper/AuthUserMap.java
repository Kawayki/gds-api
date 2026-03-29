package com.csg.auth.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.csg.auth.entity.AuthUser;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AuthUserMap extends IBaseMapper<AuthUser>{


    @Select("<script>" +
            "SELECT A.*," +
            "       B.BASE_ORG_CODE ORG_NO," +
            "       B.BASE_ORG_NAME ORG_NAME " +
            "  FROM CSG_GDS.T_AUTH_USER A" +
            "  JOIN CSG_GDS.T_AUTH_ORG B ON A.BASE_ORG_ID = B.BASE_ORG_ID " +
            "${ew.customSqlSegment}" +
            "</script>")
    List<AuthUser> getUserList(@Param(Constants.WRAPPER) Wrapper wrapper);

}
