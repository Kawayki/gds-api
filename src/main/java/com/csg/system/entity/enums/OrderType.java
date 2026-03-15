package com.csg.system.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.csg.api.support.base.BaseEnum;

public enum OrderType implements BaseEnum<String> {

    DbGd("DBGD", "督办工单");

    @EnumValue
    private final String code;
    private final String desc;

    OrderType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @Override
    public String getValue() {
        return this.code;
    }

    @Override
    public String getDesc() {
        return this.desc;
    }
}
