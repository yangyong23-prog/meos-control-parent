package com.persagy.validate.utility.executor;

import com.persagy.validate.utility.enumeration.DateTimeTypeEnum;
import com.persagy.validate.utility.enumeration.DateTypeEnum;
import com.persagy.validate.utility.enumeration.TimeTypeEnum;
import com.persagy.validate.utility.validate.range.DataRangeValidator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalUnit;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * 日期时间范围执行器
 *
 * <ul>
 *     <li><b>generateDateTime</b> - 时间段范围生成</li>
 *     <li><b>generateDate</b> - 时间段时间范围生成</li>
 *     <li><b>generateTime</b> - 时间段时间范围生成</li>
 * </ul>
 * <hr>
 * <p>核心用法如下:
 * <pre>
 *     // 开始时间为当天
 *     LocalDateTime beginDateTime = LocalDateTime.now();
 *     // 结束时间为下个月的今天
 *     LocalDateTime endDateTime = beginDate.plusMonths(1);
 *     // Key为每个时间段的时间, Value为函数式接口中的返回值, 结果时间默认为开区间
 *     // 生成的结果为 [2022-10-26 00:00:00 - 2022-11-26 00:00:00]
 *     Map&lt;LocalDateTime, Object&gt; generateResult = DateTimeRangeExecutor.generateDateTime(
 *         DateTimeTypeEnum.DAY, beginDate, endDate, eachTime -&gt; {
 *             // do something and return element
 *             return new Object();
 *         });
 *     // Key为每个时间段的时间, Value为函数式接口中的返回值, 指定结束时间为闭区间
 *     // 生成的结果为 [2022-10-26 00:00:00 - 2022-11-25 00:00:00]
 *     generateResult = DateTimeRangeExecutor.generateDateTime(
 *             DateTimeTypeEnum.DAY, beginDate, endDate, true, eachTime -&gt; {
 *                 // do something and return element
 *                 return new Object();
 *             });
 * </pre>
 * <p><b>Tip1</b> - 开区间和闭区间可以根据生成的时间类型动态设置, 默认为开区间
 * <p><b>Tip2</b> - 生成的时间周期会根据时间类型进行精度截取
 * <p>例如时间为 [2022-10-01 00:00:00 - 2022-10-02 00:00:00], 进行小时的时间周期生成时需要使用开区间,
 * 生成 [2022-10-01 00:00:00 - 2022-10-01 23:00:00]
 * <p>例如时间为 [2022-10-01 00:00:00 - 2022-10-31 00:00:00], 进行日的时间周期时需要使用闭区间,
 * 生成 [2022-10-01 00:00:00 - 2022-10-31 00:00:00]
 *
 * @author JiYinchuan
 * @since 1.3.1
 */
public class DateTimeRangeExecutor {

    // ------------------------- LocalDateTime-Consumer -------------------------

    /**
     * 生成时间段数据
     *
     * @param dateTimeType 日期时间类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDateTime(
            DateTimeTypeEnum dateTimeType,
            LocalDateTime beginTime, LocalDateTime endTime,
            Consumer<LocalDateTime> execute) {
        generateDateTime(dateTimeType, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType 日期时间类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDateTime(
            DateTimeTypeEnum dateTimeType, int amount,
            LocalDateTime beginTime, LocalDateTime endTime,
            Consumer<LocalDateTime> execute) {
        generateDateTime(dateTimeType, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType               日期时间类型
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDateTime(
            DateTimeTypeEnum dateTimeType,
            LocalDateTime beginTime, LocalDateTime endTime,
            boolean isClosedIntervalInLastTime, Consumer<LocalDateTime> execute) {
        generateDateTime(dateTimeType, 1, beginTime, endTime, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType               日期时间类型
     * @param amount                     遍历时间单位
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static void generateDateTime(
            DateTimeTypeEnum dateTimeType, int amount,
            LocalDateTime beginTime, LocalDateTime endTime,
            boolean isClosedIntervalInLastTime, Consumer<LocalDateTime> execute) {
        DataRangeValidator.date().allowFutureTime().validate(beginTime, endTime);

        TemporalUnit chronoUnit = dateTimeType.convertTemporalUnit();

        LocalDateTime eachBeginTime = dateTimeType.truncate(beginTime);
        LocalDateTime eachEndTime = dateTimeType.truncate(endTime);
        if (!isClosedIntervalInLastTime) {
            eachEndTime = eachEndTime.minus(1, chronoUnit);
        }

        do {
            execute.accept(eachBeginTime);
        } while (!(eachBeginTime = eachBeginTime.plus(amount, chronoUnit)).isAfter(eachEndTime));
    }

    // ------------------------- LocalDateTime-Function -------------------------

    /**
     * 生成时间段数据
     *
     * @param dateTimeType 日期时间类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDateTime, T> generateDateTime(
            DateTimeTypeEnum dateTimeType,
            LocalDateTime beginTime, LocalDateTime endTime,
            Function<LocalDateTime, T> execute) {
        return generateDateTime(dateTimeType, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType 日期时间类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDateTime, T> generateDateTime(
            DateTimeTypeEnum dateTimeType, int amount,
            LocalDateTime beginTime, LocalDateTime endTime,
            Function<LocalDateTime, T> execute) {
        return generateDateTime(dateTimeType, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType               日期时间类型
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDateTime, T> generateDateTime(
            DateTimeTypeEnum dateTimeType,
            LocalDateTime beginTime, LocalDateTime endTime,
            boolean isClosedIntervalInLastTime, Function<LocalDateTime, T> execute) {
        return generateDateTime(dateTimeType, 1, beginTime, endTime, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段数据
     *
     * @param dateTimeType               日期时间类型
     * @param amount                     遍历时间单位
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static <T> TreeMap<LocalDateTime, T> generateDateTime(
            DateTimeTypeEnum dateTimeType, int amount,
            LocalDateTime beginTime, LocalDateTime endTime,
            boolean isClosedIntervalInLastTime, Function<LocalDateTime, T> execute) {
        TreeMap<LocalDateTime, T> result = new TreeMap<>(LocalDateTime::compareTo);

        DataRangeValidator.date().allowFutureTime().validate(beginTime, endTime);

        TemporalUnit chronoUnit = dateTimeType.convertTemporalUnit();

        LocalDateTime eachBeginTime = dateTimeType.truncate(beginTime);
        LocalDateTime eachEndTime = dateTimeType.truncate(endTime);
        if (!isClosedIntervalInLastTime) {
            eachEndTime = eachEndTime.minus(1, chronoUnit);
        }

        do {
            result.put(eachBeginTime, execute.apply(eachBeginTime));
        } while (!(eachBeginTime = eachBeginTime.plus(amount, chronoUnit)).isAfter(eachEndTime));

        return result;
    }

    // ------------------------- LocalDate-Consumer -------------------------

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum 日期类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDate(
            DateTypeEnum dateTypeEnum,
            LocalDate beginTime, LocalDate endTime,
            Consumer<LocalDate> execute) {
        generateDate(dateTypeEnum, 1, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum 日期类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDate(
            DateTypeEnum dateTypeEnum, int amount,
            LocalDate beginTime, LocalDate endTime,
            Consumer<LocalDate> execute) {
        generateDate(dateTypeEnum, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum               日期类型
     * @param beginDate                  开始时间, 闭区间
     * @param endDate                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateDate(
            DateTypeEnum dateTypeEnum,
            LocalDate beginDate, LocalDate endDate,
            boolean isClosedIntervalInLastTime, Consumer<LocalDate> execute) {
        generateDate(dateTypeEnum, 1, beginDate, endDate, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum               日期类型
     * @param amount                     遍历时间单位
     * @param beginDate                  开始时间, 闭区间
     * @param endDate                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static void generateDate(
            DateTypeEnum dateTypeEnum, int amount,
            LocalDate beginDate, LocalDate endDate,
            boolean isClosedIntervalInLastTime, Consumer<LocalDate> execute) {
        DataRangeValidator.date().allowFutureTime().validate(beginDate, endDate);

        TemporalUnit chronoUnit = dateTypeEnum.convertTemporalUnit();

        LocalDate eachBeginDate = dateTypeEnum.truncate(beginDate);
        LocalDate eachEndDate = dateTypeEnum.truncate(endDate);
        if (!isClosedIntervalInLastTime) {
            eachEndDate = eachEndDate.minus(1, chronoUnit);
        }

        do {
            execute.accept(eachBeginDate);
        } while (!(eachBeginDate = eachBeginDate.plus(amount, chronoUnit)).isAfter(eachEndDate));
    }

    // ------------------------- LocalDate-Function -------------------------

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum 日期类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDate, T> generateDate(
            DateTypeEnum dateTypeEnum,
            LocalDate beginTime, LocalDate endTime,
            Function<LocalDate, T> execute) {
        return generateDate(dateTypeEnum, 1, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum 日期类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDate, T> generateDate(
            DateTypeEnum dateTypeEnum, int amount,
            LocalDate beginTime, LocalDate endTime,
            Function<LocalDate, T> execute) {
        return generateDate(dateTypeEnum, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum               日期类型
     * @param beginDate                  开始时间, 闭区间
     * @param endDate                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalDate, T> generateDate(
            DateTypeEnum dateTypeEnum,
            LocalDate beginDate, LocalDate endDate,
            boolean isClosedIntervalInLastTime, Function<LocalDate, T> execute) {
        return generateDate(dateTypeEnum, 1, beginDate, endDate, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param dateTypeEnum               日期类型
     * @param amount                     遍历时间单位
     * @param beginDate                  开始时间, 闭区间
     * @param endDate                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static <T> TreeMap<LocalDate, T> generateDate(
            DateTypeEnum dateTypeEnum, int amount,
            LocalDate beginDate, LocalDate endDate,
            boolean isClosedIntervalInLastTime, Function<LocalDate, T> execute) {
        TreeMap<LocalDate, T> result = new TreeMap<>(LocalDate::compareTo);

        DataRangeValidator.date().allowFutureTime().validate(beginDate, endDate);

        TemporalUnit chronoUnit = dateTypeEnum.convertTemporalUnit();

        LocalDate eachBeginDate = dateTypeEnum.truncate(beginDate);
        LocalDate eachEndDate = dateTypeEnum.truncate(endDate);
        if (!isClosedIntervalInLastTime) {
            eachEndDate = eachEndDate.minus(1, chronoUnit);
        }

        do {
            result.put(eachBeginDate, execute.apply(eachBeginDate));
        } while (!(eachBeginDate = eachBeginDate.plus(amount, chronoUnit)).isAfter(eachEndDate));

        return result;
    }

    // ------------------------- LocalTime-Consumer -------------------------

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum 时间类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateTime(
            TimeTypeEnum timeTypeEnum,
            LocalTime beginTime, LocalTime endTime,
            Consumer<LocalTime> execute) {
        generateTime(timeTypeEnum, 1, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum 时间类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateTime(
            TimeTypeEnum timeTypeEnum, int amount,
            LocalTime beginTime, LocalTime endTime,
            Consumer<LocalTime> execute) {
        generateTime(timeTypeEnum, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum               时间类型
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    public static void generateTime(
            TimeTypeEnum timeTypeEnum,
            LocalTime beginTime, LocalTime endTime,
            boolean isClosedIntervalInLastTime, Consumer<LocalTime> execute) {
        generateTime(timeTypeEnum, 1, beginTime, endTime, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum               时间类型
     * @param amount                     遍历时间单位
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @since 1.4.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static void generateTime(
            TimeTypeEnum timeTypeEnum, int amount,
            LocalTime beginTime, LocalTime endTime,
            boolean isClosedIntervalInLastTime, Consumer<LocalTime> execute) {
        boolean isTomorrow = false;

        if (LocalTime.MIN.equals(endTime) && isClosedIntervalInLastTime) {
            isTomorrow = true;
        } else {
            DataRangeValidator.date().allowFutureTime().validate(beginTime, endTime);
        }

        TemporalUnit chronoUnit = timeTypeEnum.convertTemporalUnit();

        LocalDate nowDate = LocalDate.now();
        LocalDateTime eachBeginTime = LocalDateTime.of(nowDate, timeTypeEnum.truncate(beginTime));
        LocalDateTime eachEndTime = LocalDateTime.of(nowDate, timeTypeEnum.truncate(endTime));
        if (isTomorrow) {
            eachEndTime = eachEndTime.plusDays(1);
        }
        if (!isClosedIntervalInLastTime) {
            eachEndTime = eachEndTime.minus(1, chronoUnit);
        }

        do {
            execute.accept(eachBeginTime.toLocalTime());
        } while (!(eachBeginTime = eachBeginTime.plus(amount, chronoUnit)).isAfter(eachEndTime));
    }

    // ------------------------- LocalTime-Function -------------------------

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum 时间类型
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalTime, T> generateTime(
            TimeTypeEnum timeTypeEnum,
            LocalTime beginTime, LocalTime endTime,
            Function<LocalTime, T> execute) {
        return generateTime(timeTypeEnum, 1, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum 时间类型
     * @param amount       遍历时间单位
     * @param beginTime    开始时间, 闭区间
     * @param endTime      结束时间, 开区间
     * @param execute      数据处理函数式接口
     * @param <T>          数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalTime, T> generateTime(
            TimeTypeEnum timeTypeEnum, int amount,
            LocalTime beginTime, LocalTime endTime,
            Function<LocalTime, T> execute) {
        return generateTime(timeTypeEnum, amount, beginTime, endTime, false, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum               时间类型
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    public static <T> TreeMap<LocalTime, T> generateTime(
            TimeTypeEnum timeTypeEnum,
            LocalTime beginTime, LocalTime endTime,
            boolean isClosedIntervalInLastTime, Function<LocalTime, T> execute) {
        return generateTime(timeTypeEnum, 1, beginTime, endTime, isClosedIntervalInLastTime, execute);
    }

    /**
     * 生成时间段时间数据
     *
     * @param timeTypeEnum               时间类型
     * @param amount                     遍历时间单位
     * @param beginTime                  开始时间, 闭区间
     * @param endTime                    结束时间
     * @param isClosedIntervalInLastTime 结束时间是否为闭区间
     * @param execute                    数据处理函数式接口
     * @param <T>                        数据类型
     * @return 时间段数据
     * @since 1.3.1
     */
    @SuppressWarnings("DuplicatedCode")
    public static <T> TreeMap<LocalTime, T> generateTime(
            TimeTypeEnum timeTypeEnum, int amount,
            LocalTime beginTime, LocalTime endTime,
            boolean isClosedIntervalInLastTime, Function<LocalTime, T> execute) {
        TreeMap<LocalTime, T> result = new TreeMap<>(LocalTime::compareTo);

        boolean isTomorrow = false;

        if (LocalTime.MIN.equals(endTime) && isClosedIntervalInLastTime) {
            isTomorrow = true;
        } else {
            DataRangeValidator.date().allowFutureTime().validate(beginTime, endTime);
        }

        TemporalUnit chronoUnit = timeTypeEnum.convertTemporalUnit();

        LocalDate nowDate = LocalDate.now();
        LocalDateTime eachBeginTime = LocalDateTime.of(nowDate, timeTypeEnum.truncate(beginTime));
        LocalDateTime eachEndTime = LocalDateTime.of(nowDate, timeTypeEnum.truncate(endTime));
        if (isTomorrow) {
            eachEndTime = eachEndTime.plusDays(1);
        }
        if (!isClosedIntervalInLastTime) {
            eachEndTime = eachEndTime.minus(1, chronoUnit);
        }

        do {
            result.put(eachBeginTime.toLocalTime(), execute.apply(eachBeginTime.toLocalTime()));
        } while (!(eachBeginTime = eachBeginTime.plus(amount, chronoUnit)).isAfter(eachEndTime));

        return result;
    }
}
