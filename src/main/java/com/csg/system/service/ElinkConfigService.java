package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.Option;
import com.csg.system.entity.ElinkConfig;
import com.csg.system.entity.Role;
import com.csg.system.mapper.ElinkConfigMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ElinkConfigService extends BaseService<ElinkConfigMap, ElinkConfig, Integer>{


    public List<Option> listOption() {
        List<ElinkConfig> list = list();
        List<Option> options = new ArrayList<>();
        for (ElinkConfig config : list) {
            options.add(new Option(config.getId(), config.getName(), config.getId()));
        }
        return options;
    }
}
