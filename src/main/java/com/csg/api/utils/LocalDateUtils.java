package com.csg.api.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LocalDateUtils {

    // 默认日期格式
    public static final String DATE_DEFAULT_FORMAT = "yyyy-MM-dd";

    // 默认日期时间格式
    public static final String DATETIME_DEFAULT_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // 默认时间格式
    public static final String TIME_DEFAULT_FORMAT = "HH:mm:ss";

    /**
     * 取年龄
     *
     * @param birthday
     * @param now_date
     * @return
     */
    public static int getAge(String birthday, String now_date) throws Exception {
        LocalDate startDate = strDate2LocalDate(birthday);
        LocalDate endDate = strDate2LocalDate(now_date);
        return startDate.until(endDate).getYears();
    }

    /**
     * 日期格式化yyyyMMdd
     *
     * @param date
     * @return
     */
    public static Date formatDate(String date, String format) {
        if (date.length() != format.length()) {
            System.err.println("日期格式错误: " + date + " 与 " + format + " 日期格式不一致");
            return null;
        }

        try {
            LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ofPattern(format));
            Instant instant = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant();
            return Date.from(instant);
        } catch (Exception e) {
            e.printStackTrace();

        }
        return null;
    }

    /**
     * 日期格式化yyyyMMdd
     *
     * @param date
     * @return
     */
    public static String getDateFormat(Date date) {
        return date2LocalDateTime(date).format(DateTimeFormatter.ofPattern(DATE_DEFAULT_FORMAT));
    }

    /**
     * 日期格式化yyyyMMdd HH:mm:ss
     *
     * @param date
     * @return
     */
    public static String getDateTimeFormat(Date date) {
        return date2LocalDateTime(date).format(DateTimeFormatter.ofPattern(DATETIME_DEFAULT_FORMAT));
    }

    /**
     * 时间格式化
     *
     * @param date
     * @return HH:mm:ss
     */
    public static String getTimeFormat(Date date) {
        return date2LocalDateTime(date).format(DateTimeFormatter.ofPattern(TIME_DEFAULT_FORMAT));
    }

    /**
     * 日期格式化
     *
     * @param date
     * @param formatStr 格式类型
     * @return
     */
    public static String getDateFormat(Date date, String formatStr) {
        if (formatStr != null && formatStr != "") {
            return date2LocalDateTime(date).format(DateTimeFormatter.ofPattern(formatStr));
        }
        return null;
    }

    /**
     * 日期格式化
     *     使用LocalDate进行过渡：strDate -> LocalDate -> Date
     * @param date
     * @return
     */
    public static Date getDateFormat(String date) {
        return localDate2Date(strDate2LocalDate(date));
    }

    /**
     * 时间格式化
     *
     * @param date
     * @return
     */
    public static Date getDateTimeFormat(String date) {
        if (date.length() != 17) {
            System.err.println("日期格式错误: " + date + " 与 yyyyMMdd HH:mm:ss 日期格式不一致");
            return null;
        }

//        var reg = /^[1-9]\d{3}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])\s+(20|21|22|23|[0-1]\d):[0-5]\d:[0-5]\d$/;

        try {
            LocalDateTime localDateTime = LocalDateTime.parse(date, DateTimeFormatter.ofPattern(DATETIME_DEFAULT_FORMAT));
            Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
            return Date.from(instant);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 获取当前日期(yyyyMMdd)
     *
     * @return
     */
    public static Date getNowDate() {
        Instant instant = LocalDate.now().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取当前日期星期一日期
     *
     * @return date
     */
    public static Date getFirstDayOfWeek() {
        LocalDateTime localDateTime = LocalDateTime.now();
        int day = localDateTime.get(ChronoField.DAY_OF_WEEK);
        return localDateTime2Date(localDateTime.minusDays(day - 1));
    }

    /**
     * 获取当前日期星期日日期
     *
     * @return date
     */
    public static Date getLastDayOfWeek() {
        LocalDateTime localDateTime = LocalDateTime.now();
        int day = localDateTime.get(ChronoField.DAY_OF_WEEK);
        return localDateTime2Date(localDateTime.plusDays(7 - day));
    }

    /**
     * 获取指定日期星期一日期
     *
     * @param date 指定日期
     * @return date
     */
    public static Date getFirstDayOfWeek(Date date) {
        if (null == date) {
            return null;
        }

        LocalDateTime localDateTime = date2LocalDateTime(date);
        int day = localDateTime.get(ChronoField.DAY_OF_WEEK);
        return localDateTime2Date(localDateTime.minusDays(day - 1));
    }

    /**
     * 获取指定日期星期日日期
     *
     * @param date 指定日期
     * @return date
     */
    public static Date getLastDayOfWeek(Date date) {
        if (null == date) {
            return null;
        }

        LocalDateTime localDateTime = date2LocalDateTime(date);
        int day = localDateTime.get(ChronoField.DAY_OF_WEEK);
        return localDateTime2Date(localDateTime.plusDays(7 - day));
    }

    /**
     * 获取当前月的第一天
     *
     * @return date
     */
    public static Date getFirstDayOfMonth() {
        LocalDateTime localDateTime = LocalDateTime.now().with(TemporalAdjusters.firstDayOfMonth());
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取指定日期所属月份的第一天
     *
     * @param workdate 指定日期
     * @return
     * @throws Exception
     */
    public static String getFirstDayOfMonth(String workdate) throws Exception{
        if (workdate.length() != 8) {
            System.err.println("日期格式错误: " + workdate + " 与 yyyyMMdd 日期格式不一致");
            return null;
        }

        LocalDate localDate = LocalDate.parse(workdate, DateTimeFormatter.BASIC_ISO_DATE);
        return localDate.with(TemporalAdjusters.firstDayOfMonth()).format(DateTimeFormatter.BASIC_ISO_DATE);
    }

    /**
     * 获取当前月的最后一天
     *
     * @return
     */
    public static Date getLastDayOfMonth() {
        LocalDateTime localDateTime = LocalDateTime.now().with(TemporalAdjusters.lastDayOfMonth());
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取指定月的第一天
     *
     * @param date
     * @return
     */
    public static Date getFirstDayOfMonth(Date date) {
        Instant instant = date2LocalDateTime(date).with(TemporalAdjusters.firstDayOfMonth()).atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取指定月的最后一天
     *
     * @param date
     * @return
     */
    public static Date getLastDayOfMonth(Date date) {
        Instant instant = date2LocalDateTime(date).with(TemporalAdjusters.lastDayOfMonth()).atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取指定日期前一天
     *
     * @param date
     * @return
     */
    public static Date getDayBefore(Date date) {
        Instant instant = date2LocalDateTime(date).minusDays(1).atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取指定日期后一天
     *
     * @param date
     * @return
     */
    public static Date getDayAfter(Date date) {
        Instant instant = date2LocalDateTime(date).plusDays(1).atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 获取当前年
     *
     * @return
     */
    public static int getNowYear() {
        return LocalDateTime.now().getYear();
    }

    /**
     * 获取当前月份
     *
     * @return
     */
    public static int getNowMonth() {
        return LocalDateTime.now().getMonthValue();
    }

    /**
     * 获取当月天数
     *
     * @return
     */
    public static int getNowMonthDay() {
        return LocalDate.now().lengthOfMonth();
    }

    /**
     * 获取时间段的每一天
     *
     * @param startDate 开始日期
     * @param endDate 结算日期
     * @return 日期列表
     */
    public static List<Date> getEveryDay(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return null;
        }

        LocalDate startLocalDate = date2LocalDate(startDate);
        LocalDate endLocalDate = date2LocalDate(endDate);
        Long days = endLocalDate.toEpochDay() - startLocalDate.toEpochDay();

        List<Date> dates = new ArrayList<>();
        LocalDate tempLocalDate = null;
        for (int i = 0; i <= days; i++) {
            tempLocalDate = startLocalDate;
            if (tempLocalDate.toEpochDay() - endLocalDate.toEpochDay() <= 0) {
                dates.add(localDate2Date(startLocalDate));
                startLocalDate = tempLocalDate.plusDays(1);
            }
        }
        return dates;
    }

    /**
     * 获取提前多少个月
     *
     * @param monty
     * @return
     */
    public static Date getFirstMonth(int monty) {
        Instant instant = LocalDate.now().minusMonths(monty).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * 计算两个日期之间的天数
     *
     * @param startDate
     * @param endDate
     * @return
     * @throws Exception
     */
    public static long getBetweenDays(String startDate, String endDate) throws Exception {
        LocalDate startLocalDate = strDate2LocalDate(startDate);
        LocalDate endLocalDate = strDate2LocalDate(endDate);
        return endLocalDate.toEpochDay() - startLocalDate.toEpochDay();
    }

    /**
     * 日期srcDate 加上 天数days 后的日期
     *
     * @param srcDate
     * @param days
     * @return
     * @throws Exception
     */
    public static String getDateAddDays(String srcDate, int days) throws Exception {
        return strDate2LocalDate(srcDate).plusDays(days).format(DateTimeFormatter.BASIC_ISO_DATE);
    }

    /**
     * 日期srcDate 加上 月数months 后的日期
     *
     * @param srcDate
     * @param months
     * @return
     * @throws Exception
     */
    public static String getDateAddMonths(String srcDate, int months) throws Exception {
        return strDate2LocalDate(srcDate).plusMonths(months).format(DateTimeFormatter.BASIC_ISO_DATE);
    }

    /**
     * 通过身份证号码获取生日
     * @param id_code
     * @return
     */
    public static String getBrithdayByIdCode(String id_code){
        return id_code.substring(6, 14);
    }

    /**
     * LocalDate 转换成 Date
     * @param localDate
     * @return
     */
    public static Date localDate2Date(LocalDate localDate) {
        return localDateTime2Date(localDate.atStartOfDay());
    }

    /**
     * LocalDateTime 转换成 Date
     * @param localDateTime
     * @return
     */
    public static Date localDateTime2Date(LocalDateTime localDateTime) {
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    /**
     * Date 转换成 LocalDate
     * @param date
     * @return
     */
    public static LocalDate date2LocalDate(Date date) {
        return date2LocalDateTime(date).toLocalDate();
    }

    /**
     * Date 转换成 LocalDateTime
     * @param date
     * @return
     */
    public static LocalDateTime date2LocalDateTime(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    /**
     * strDate 转换成 LocalDate
     * @param strDate
     * @return
     */
    public static LocalDate strDate2LocalDate(String strDate) {
        LocalDate localDate = null;
        if (8 == strDate.length()) {
            localDate = LocalDate.parse(strDate, DateTimeFormatter.BASIC_ISO_DATE);
        } else if (10 == strDate.length()) {
            localDate = LocalDate.parse(strDate, DateTimeFormatter.ISO_LOCAL_DATE);
        } else {
            System.err.println(strDate + " 日期格式错误");
            return null;
        }

        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toLocalDate();
    }

}
