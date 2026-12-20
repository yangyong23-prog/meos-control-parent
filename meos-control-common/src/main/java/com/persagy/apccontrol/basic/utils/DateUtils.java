package com.persagy.apccontrol.basic.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 时间相关的工具类
 *
 * @author cuixubin
 */
public class  DateUtils extends org.apache.commons.lang.time.DateUtils {
    public static final String MINUTE = "1";
    public static final String HOUR = "2";
    public static final String DAY = "3";
    public static final String SDF_SECOND = "yyyy-MM-dd HH:mm:ss";
    public static final String SDF_HOUR = "yyyy-MM-dd HH";
    public static final String SDF_DAY = "yyyy-MM-dd";
    public static final String SDFSECOND = "yyyyMMddHHmmss";
    public static final String SDF_MONTH = "yyyy-MM-01";
    public static final String SDF_YEAR = "yyyy-01-01";

    /**
     * 将pattern格式的字符串日期转换为Date类型日期
     *
     * @param source  pattern格式的字符串日期
     * @param pattern 日期格式如yyyy-MM-dd HH:mm:ss
     * @return
     * @throws Exception
     */
    public static Date str2Date(String source, String pattern) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.parse(source);
    }


    public static LocalDateTime getLocalDateTime(String time){

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DateUtils.SDF_DAY);
        String dateStr = LocalDate.now().format(formatter);
        DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern(DateUtils.SDF_SECOND);
        LocalDateTime localDateTime = LocalDateTime.parse(dateStr +" "+ time,formatterTime);

        return localDateTime;
    }

    /**
     * 将Date类型的日期转换成pattern格式的字符串日期
     *
     * @param date
     * @param pattern
     * @return
     * @throws Exception
     */
    public static String date2Str(Date date, String pattern) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    /**
     * 获取时间按年偏移offset个单位后的时间
     *
     * @param date
     * @param offset
     * @return
     */
    public static Date getYearOff(Date date, int offset) {
        return getOffset(date, offset, 5);
    }

    /**
     * 获取时间按月偏移offset个单位后的时间
     *
     * @param date
     * @param offset
     * @return
     */
    public static Date getMonthOff(Date date, int offset) {
        return getOffset(date, offset, 4);
    }

    /**
     * 获取时间按日偏移offset个单位后的时间
     *
     * @param date
     * @param offset
     * @return
     */
    public static Date getDayOff(Date date, int offset) {
        return getOffset(date, offset, 2);
    }

    /**
     * 获取时间按小时偏移offset个单位后的时间
     *
     * @param date
     * @param offset
     * @return
     */
    public static Date getHourOff(Date date, int offset) {
        return getOffset(date, offset, 1);
    }

    /**
     * description 获取时间按分钟偏移offset个单位后的时间
     *
     * @param date
     * @param offset
     * @return java.util.Date
     * @author feng
     * @since 18:51 2018/12/10
     */
    public static Date getMinuteOff(Date date, int offset) {
        return getOffset(date, offset, 0);
    }


    /**
     * 获取指定时间粒度偏移量偏移后的时间
     *
     * @param date
     * @param offset int 偏移量
     * @param type   int 时间粒度0-分，1-时，2-天，3-周，4-月，5-年
     * @return
     */
    public static Date getOffset(Date date, int offset, int type) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        switch (type) {
            case 0:
                cal.add(Calendar.MINUTE, offset);
                break;
            case 1:
                cal.add(Calendar.HOUR_OF_DAY, offset);
                break;
            case 2:
                cal.add(Calendar.DAY_OF_MONTH, offset);
                break;
            case 3:
                cal.add(Calendar.DAY_OF_MONTH, offset * 7);
                break;
            case 4:
                cal.add(Calendar.MONTH, offset);
                break;
            case 5:
                cal.add(Calendar.YEAR, offset);
                break;
            default:
                break;
        }
        return cal.getTime();
    }

    public static Date getEndTimeOfDay(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);
        c.set(Calendar.HOUR_OF_DAY, 23);
        c.set(Calendar.MINUTE, 59);
        c.set(Calendar.SECOND, 59);
        c.set(Calendar.MILLISECOND, 999);
        c.set(Calendar.YEAR, year);
        c.set(Calendar.MONTH, month);
        c.set(Calendar.DAY_OF_MONTH, day);
        return c.getTime();
    }

    public static Date getLastDayStartTimeOfMonth(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.DAY_OF_MONTH, 1);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        c.set(Calendar.YEAR, year);
        c.set(Calendar.MONTH, month);
        // 月加1，日减1 得到当前月最后1天
        c.add(Calendar.MONTH, 1);
        c.add(Calendar.DAY_OF_YEAR, -1);
        return c.getTime();
    }

    public static void main(String[] args) {
        System.out.println(getLastDayStartTimeOfMonth(new Date()));
    }

    /**
     * 获取某一天的开始时间 即2017-01-01 00:00:00
     *
     * @param date 时间参数
     * @return
     * @throws ParseException
     */
    public static Date getStartTimeOfDay(Date date) throws ParseException {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        c.set(Calendar.DAY_OF_MONTH, day);
        c.set(Calendar.YEAR, year);
        c.set(Calendar.MONTH, month);
        return c.getTime();
    }

    public static String getStartTimeOfDayStrNew(Date date) throws ParseException {
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdfDay = new SimpleDateFormat(SDF_SECOND);
        return sdfDay.format(getStartTimeOfDay(date));
    }

    public static String getStartTimeOfDayStrNow(Date date) throws ParseException {
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdfDay = new SimpleDateFormat(SDF_SECOND);
        return sdfDay.format(date);
    }

    public static String getStartTimeOfDayEndNew(Date date) throws ParseException {
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdfDay = new SimpleDateFormat(SDF_SECOND);
        return sdfDay.format(getEndTimeOfDay(date));
    }




    /*	public static void main(String[] args) throws Exception {
		Date start = str2Date("2018.01.01", "yyyy.MM.dd");
		Date end = str2Date("2018.01.02", "yyyy.MM.dd");
		
		int index = 0;
		Date temp = start;
		while (temp.before(end)) {
			System.out.println(date2Str(temp, "yyy.MM.dd HH:mm:ss"));
			
			temp = getMinuteOff(temp, 15);
			
			index ++;
			if(index == 96) {
				break;
			}
		}
	}*/

    /**
     * 获取周几(周一为1,周二为2,周日为7)
     *
     * @param date
     * @return
     */
    public static int getDayOfWeek(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int day = calendar.get(Calendar.DAY_OF_WEEK);
        if (day > 1) {
            day = day - 1;
        } else {
            day = 7;
        }
        return day;
    }

    /**
     * 获取月份
     *
     * @param date
     * @return
     */
    public static int getMonthOfYear(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int month = calendar.get(Calendar.MONTH);
        return month + 1;
    }

    /**
     * 获取年份
     *
     * @param date
     * @return
     */
    public static int getYear(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int year = calendar.get(Calendar.YEAR);
        return year;
    }

    /**
     * Description: 返回0-59
     *
     * @param date
     * @return int
     * @author cuixubin
     * @since 2018年12月18日: 下午6:29:43
     */
    public static int getMinute(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int minute = calendar.get(Calendar.MINUTE);
        return minute;
    }

    /**
     * 将日期精度更改到年, 月，天或秒
     *
     * @param date
     * @param pattern DateUtils.SDF_SECOND、DateUtils.SDF_DAY、DateUtils.SDF_HOUR...
     * @return
     * @throws Exception
     */
    public static Date getShortDate(Date date, String pattern) throws Exception {
        String dateStr;
        Date dateR = null;
        switch (pattern) {
            case SDF_SECOND:
                dateStr = date2Str(date, SDF_SECOND);
                dateR = str2Date(dateStr, SDF_SECOND);
                break;
            case SDF_DAY:
                dateStr = date2Str(date, SDF_DAY);
                dateR = str2Date(dateStr, SDF_DAY);
                break;
            case SDF_MONTH:
                dateStr = date2Str(date, SDF_MONTH);
                dateR = str2Date(dateStr, SDF_MONTH);
                break;
            case SDF_HOUR:
                dateStr = date2Str(date, SDF_HOUR);
                dateR = str2Date(dateStr, SDF_HOUR);
                break;
            case SDF_YEAR:
                dateStr = date2Str(date, SDF_YEAR);
                dateR = str2Date(dateStr, SDF_YEAR);
                break;
            default:
                break;
        }

        return dateR;
    }

    /**
     * 获取某月的第几天 如month="2017-11-23 00:00:00",返回23
     *
     * @param month
     * @return
     */
    public static int getDayOfMonth(Date month) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(month);
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * 判断某一时间所在年是否为润年
     *
     * @param date
     * @return
     */
    public static boolean ifRunYear(Date date) {
        int year = getYear(date);
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 获取当前时间所处于本年第几
     *
     * @param date
     * @return
     */
    public static int getWeeksOfYear(Date date) {
        Calendar c = new GregorianCalendar();
        c.setFirstDayOfWeek(Calendar.MONDAY);
        c.setMinimalDaysInFirstWeek(7);
        c.setTime(date);

        return c.get(Calendar.WEEK_OF_YEAR);
    }

    /**
     * 获取某一年共有多少周
     *
     * @param year
     * @return
     */
    public static int getMaxWeekNumOfYear(int year) {
        Calendar c = new GregorianCalendar();
        c.set(year, Calendar.DECEMBER, 31, 23, 59, 59);

        return getWeeksOfYear(c.getTime());
    }

    /**
     * 获取某年的第几周的开始日期
     *
     * @param year
     * @param week 从1开始
     * @return
     */
    public static Date getFirstDayOfWeek(int year, int week) {
        week--;

        Date startDate = null;
        try {
            startDate = str2Date(year + "-01-01", SDF_DAY);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 周几
        int weekDayNum = getDayOfWeek(startDate);
        int offset = 0;
        if (weekDayNum > 1) {
            offset = 8 - weekDayNum;
        }

        Date returnDay = getDayOff(startDate, offset);

        return getDayOff(returnDay, 7 * week);
    }


    public static List<Date> get15MinOrHourDateList(Date beginDate, Date endDate, boolean hourFlag, Integer code) throws Exception {

        if (beginDate == null && endDate == null) {
            String startTime = DateUtils.getStartTimeOfDayStrNew(com.persagy.apccontrol.basic.utils.dateUtil.DateUtils.getDateNow());
            String endTime = DateUtils.getStartTimeOfDayEndNew(com.persagy.apccontrol.basic.utils.dateUtil.DateUtils.getDateNow());

            beginDate = DateUtils.str2Date(startTime, DateUtils.SDF_SECOND);
            endDate = DateUtils.str2Date(endTime, DateUtils.SDF_SECOND);
        }

        List<Date> resultDateList = new ArrayList<>();
        Date minOrHourDate = beginDate;
        if (hourFlag) {
            minOrHourDate.setMinutes(0);
            if (beginDate.getTime() > minOrHourDate.getTime()) {
                minOrHourDate = DateUtils.getHourOff(minOrHourDate, 1);
            }
        } else {
            if (minOrHourDate.getMinutes() % code != 0) {
                minOrHourDate = DateUtils.getMinuteOff(minOrHourDate, 1);
                while (DateUtils.getMinute(minOrHourDate) % code != 0) {
                    minOrHourDate = DateUtils.getMinuteOff(minOrHourDate, 1);
                }
            }
        }

        while (minOrHourDate.getTime() < endDate.getTime()) {
            resultDateList.add(minOrHourDate);
            if (hourFlag) {
                minOrHourDate = DateUtils.getHourOff(minOrHourDate, 1);
            } else {
                minOrHourDate = getMinuteOff(minOrHourDate, code);
            }
        }
        return resultDateList;
    }


}
