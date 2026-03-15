package com.csg.system.entity.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.csg.api.support.base.BaseEnum;

public enum OperType implements BaseEnum<String> {

    ADD("ADD", "新增"),
    UPDATE("UPDATE","更新"),
    DELETE("DELETE","删除"),
    SELECT("SELECT","查询"),
    UPLOAD("UPLOAD","上传"),
    DOWNLOAD("DWONLOAD","下载"),
    LOGIN("LOGIN","登录"),
    STAT("STAT","统计"),
    LOGOUT("LOGOUT","登出");

    @EnumValue
    private final String code;
    private final String desc;

    OperType(String code, String desc) {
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
