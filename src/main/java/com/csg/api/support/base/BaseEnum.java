package com.csg.api.support.base;

import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonValue;

import java.io.Serializable;

public interface BaseEnum<T extends Serializable> extends IEnum<T> {
    /**
     * 数据库中存储的值
     *
     * @return
     */
    @JsonValue
    @Override
    T getValue();


    /**
     * 从数据库保存的字典ID
     *
     * @return
     */
    String getDesc();

    default String desc() {
        return getValue().toString() + "-" + getDesc();
    }

}
