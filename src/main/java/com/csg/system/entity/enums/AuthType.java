package com.csg.system.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.csg.api.support.base.BaseEnum;

public enum AuthType implements BaseEnum<Integer> {
    Menus(1, "菜单"), Router(2, "接口");

    @EnumValue
    private final int code;
    private final String desc;

    AuthType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @Override
    public Integer getValue() {
        return this.code;
    }

    @Override
    public String getDesc() {
        return this.desc;
    }
}