package com.csg.gds.mapper;

import com.csg.api.support.base.IBaseMapper;
import com.csg.gds.entity.WorkTeam;
import com.csg.gds.entity.WorkTeamDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author a
 */
@Mapper
public interface WorkTeamMap extends IBaseMapper<WorkTeam>{

    @Select("SELECT * FROM CSG_GDS.T_WORK_TEAM_DETAIL WHERE workTeamOname = #{teamId}")//////
    //@Select("SELECT * FROM CSG_GDS.T_WORK_TEAM_DETAIL WHERE workTeamOname = #{teamId} AND #{date} BETWEEN planStartTime AND planEndTime")
    List<WorkTeamDetail> detail(@Param("teamId") String teamId, @Param("date") String date);
}