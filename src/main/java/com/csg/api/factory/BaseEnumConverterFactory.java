package com.csg.api.factory;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.csg.api.support.base.BaseEnum;
import io.micrometer.core.lang.Nullable;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;

import java.util.HashMap;
import java.util.Map;

public class BaseEnumConverterFactory implements ConverterFactory<String, BaseEnum> {

    private static final Map<Class, Converter> CONVERTERS = new HashMap<>();

    @Override
    public <T extends BaseEnum> Converter<String, T> getConverter(Class<T> targetType) {
        Converter<String, T> converter = CONVERTERS.get(targetType);
        if(converter == null){
            converter = new ObjectToEnumConverter(targetType);
            CONVERTERS.put(targetType, converter);
        }

        return converter;
    }

    static final class ObjectToEnumConverter<E extends BaseEnum> implements Converter<String, E> {
        private final Map<String, E> enumMap = new HashMap<>();

        ObjectToEnumConverter(Class<E> enumType){
            E[] enums = enumType.getEnumConstants();
            for (E e : enums) {
                enumMap.put(e.getValue().toString(), e);
            }
        }

        @Override
        @Nullable
        public E convert(String source) {
            E e = enumMap.get(source);
            if(ObjectUtils.isEmpty(e)) {
                return null;
            }
            return e;
        }
    }
}
