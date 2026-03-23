package com.csg.gds.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.csg.api.support.base.BaseService;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.gds.entity.WorkTeam;
import com.csg.gds.mapper.WorkTeamMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author a
 */
@Slf4j
@Service
public class WorkTeamService extends BaseService<WorkTeamMap, WorkTeam, String>{

    @Override
    public PageData<WorkTeam> selectPage(Wrapper<WorkTeam> cnd, PageParam pageParam) {
        return super.selectPage(cnd, pageParam);
    }
}