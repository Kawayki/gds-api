package com.csg.system.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.csg.system.entity.User;
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zzz
 * @since 2022-06-22
 */
@Mapper
public interface UserMap extends IBaseMapper<User> {


    @Select("SELECT Z.ORG_NAME orgName,U.* FROM CSG_GRID.T_SYS_USER U LEFT JOIN CSG_GRID.V_ODS_ORG Z ON U.ORG_NO = Z.ORG_NO")
    List<User> list(@Param(Constants.WRAPPER) Wrapper<User> wrapper);


}
