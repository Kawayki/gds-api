package com.csg.system.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.csg.api.support.base.BaseEnum;

public enum MsgType implements BaseEnum<String> {

    Sys("sys", "系统推送"), Sms("sms", "短信推送"), Elink("elink", "elink推送");

    @EnumValue
    private final String code;
    private final String desc;

    MsgType(String code, String desc) {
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
