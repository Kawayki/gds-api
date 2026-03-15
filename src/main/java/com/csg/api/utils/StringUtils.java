package com.csg.api.utils;

import org.apache.commons.text.StringSubstitutor;

import java.util.Map;

public class StringUtils {


    public static String format(String template, Map<String,Object> values){
        StringSubstitutor sub = new StringSubstitutor(values);
        return sub.replace(template);
    }
}
