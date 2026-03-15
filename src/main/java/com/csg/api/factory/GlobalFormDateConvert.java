package com.csg.api.factory;


import org.apache.logging.log4j.util.Strings;
import org.springframework.core.convert.converter.Converter;


import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GlobalFormDateConvert implements Converter<String, Date> {

    //静态初始化定义日期字符串参数列表（需要转换的）

    private static final List<String> paramList = new ArrayList<>();



    //静态初始化日期格式

    private static final String param1 = "yyyy-MM";

    private static final String param2 = "yyyy-MM-dd";

    private static final String param3 = "yyyy-MM-dd HH:mm";

    private static final String param4 = "yyyy-MM-dd HH:mm:ss";



    //静态代码块，将日期参数加入到列表中

    static {

        paramList.add(param1);

        paramList.add(param2);

        paramList.add(param3);

        paramList.add(param4);

    }



    //自定义函数，将字符串转Date  参1：传入的日期字符串  参2：格式参数

    public Date parseDate(String source, String format) {
        Date date = null;
        try {
            //日期格式转换器
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern(format);
            LocalDateTime dateTime = LocalDateTime.parse(source, fmt);
            ZoneId zoneId = ZoneId.systemDefault(); // 使用系统默认时区
            ZonedDateTime zonedDateTime = dateTime.atZone(zoneId);
            date = Date.from(zonedDateTime.toInstant());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return date;
    }





    //convert转换方法 ，s是将会传递过来的日期的字符串

    @Override

    public Date convert(String source) {
        if(Strings.isBlank(source)){
            return null;
        }
        source = source.trim();   //去除首尾空格
        //正则表达式判断是哪一种格式参数
        if (source.matches("^\\d{4}-\\d{1,2}$")) {
            return parseDate(source, paramList.get(0));
        } else if (source.matches("^\\d{4}-\\d{1,2}-\\d{1,2}$")) {
            return parseDate(source, paramList.get(1));
        } else if (source.matches("^\\d{4}-\\d{1,2}-\\d{1,2} {1}\\d{1,2}:\\d{1,2}$")) {
            return parseDate(source, paramList.get(2));
        } else if (source.matches("^\\d{4}-\\d{1,2}-\\d{1,2} {1}\\d{1,2}:\\d{1,2}:\\d{1,2}$")) {
            return parseDate(source, paramList.get(3));
        } else {
            throw new IllegalArgumentException("还未定义该种字符串转Date的日期转换格式 " + source);
        }
    }

}
