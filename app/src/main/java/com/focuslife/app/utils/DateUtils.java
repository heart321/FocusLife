package com.focuslife.app.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * 日期工具类
 */
public class DateUtils {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private static final SimpleDateFormat DATE_TIME_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm", Locale.getDefault());

    /** 获取今天的日期字符串 yyyy-MM-dd */
    public static String getToday() {
        return DATE_FORMAT.format(new Date());
    }

    /** 获取指定日期的字符串 */
    public static String formatDate(long timestamp) {
        return DATE_FORMAT.format(new Date(timestamp));
    }

    /** 获取指定时间的日期时间字符串 */
    public static String formatDateTime(long timestamp) {
        return DATE_TIME_FORMAT.format(new Date(timestamp));
    }

    /** 获取指定时间的小时:分钟 */
    public static String formatTime(long timestamp) {
        return TIME_FORMAT.format(new Date(timestamp));
    }

    /** 获取本周一的日期 */
    public static String getWeekStart() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        return DATE_FORMAT.format(cal.getTime());
    }

    /** 获取本周日的日期 */
    public static String getWeekEnd() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
        cal.add(Calendar.WEEK_OF_YEAR, 1);
        return DATE_FORMAT.format(cal.getTime());
    }

    /** 获取本月第一天 */
    public static String getMonthStart() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return DATE_FORMAT.format(cal.getTime());
    }

    /** 获取本月最后一天 */
    public static String getMonthEnd() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        return DATE_FORMAT.format(cal.getTime());
    }

    /** 时间戳转为友好显示（如"今天 14:30"、"昨天 09:00"） */
    public static String toFriendlyDate(long timestamp) {
        String today = getToday();
        String date = formatDate(timestamp);
        String time = formatTime(timestamp);

        if (today.equals(date)) {
            return "今天 " + time;
        }

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -1);
        String yesterday = DATE_FORMAT.format(cal.getTime());
        if (yesterday.equals(date)) {
            return "昨天 " + time;
        }

        return date + " " + time;
    }
}
