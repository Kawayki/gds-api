package com.csg.api.utils;

import com.alibaba.fastjson.JSON;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.DigestUtils;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CommonUtil {

    /**
     * 判断url是否与规则配置:
     * ? 表示单个字符
     * * 表示一层路径内的任意字符串，不可跨层级
     * ** 表示任意层路径
     *
     * @param url     匹配规则
     * @param urlPath 需要匹配的url
     * @return boolean
     */
    public static boolean isUrlMatch(String url, String urlPath) {
        AntPathMatcher matcher = new AntPathMatcher();
        return matcher.match(url, urlPath);
    }

    /**
     * url正则匹配:
     *
     * @param pattern 匹配规则(带~表示正则匹配，不带则是web url匹配规则)
     * @param url     需要匹配的url
     * @return boolean
     */
    public static boolean regexUrlMatch(String pattern, String url) {
        Pattern r = Pattern.compile(pattern);
        Matcher m = r.matcher(url);
        return m.matches();
    }

    public static boolean urlMatch(String pattern, String url) {
        String first = pattern.substring(0, 1);
        if (first.equals("~")) {
            pattern = pattern.substring(1);
            return regexUrlMatch(pattern, url);
        } else {
            return isUrlMatch(pattern, url);
        }
    }

    public static String md5(String text){
        return DigestUtils.md5DigestAsHex(text.getBytes());
    }

    public static <T> T mapToBean(Map map, Class<T> clazz) {
        String jsonStr = JSON.toJSONString(map);
        return JSON.parseObject(jsonStr, clazz);
    }



    public static Map<String, Object> beanToMap(Object bean) throws IllegalAccessException {
        Map<String, Object> map = new HashMap<>();
        Class<?> clazz = bean.getClass();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            map.put(field.getName(), field.get(bean));
        }
        return map;
    }

    public static String getIpAddr(HttpServletRequest request) {
        String UNKNOWN = "unknown";
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Forwarded-For");
        }
        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }

        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
    }


    public static boolean isNumber(String num){
        String pattern = "^[1-9]\\d*";
        Pattern r = Pattern.compile(pattern);
        Matcher m = r.matcher(num);
        return m.matches();
    }


    public static String getLocalIp() throws Exception{
        InetAddress inetAddress = InetAddress.getLocalHost();
        return inetAddress.getHostAddress();
    }
}
