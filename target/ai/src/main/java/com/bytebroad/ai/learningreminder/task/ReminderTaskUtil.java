//package com.bytebroad.ai.learningreminder.task;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.scheduling.TaskScheduler;
//import org.springframework.scheduling.concurrent.ConcurrentTaskScheduler;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalTime;
//import java.time.ZoneId;
//import java.util.Date;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//import java.util.concurrent.ScheduledFuture;
//
///**
// * 定时任务操作工具类：用于动态添加/删除定时任务
// */
//@Slf4j
//@Component
//public class ReminderTaskUtil {
//
//    // 存储已注册的任务（时间字符串 -> 任务Future对象）
//    private final Map<String, ScheduledFuture<?>> scheduledTasks = new ConcurrentHashMap<>();
//
//    // 任务调度器（复用之前定义的ThreadPoolTaskScheduler）
//    private final TaskScheduler taskScheduler;
//
//    public ReminderTaskUtil(TaskScheduler taskScheduler) {
//        this.taskScheduler = taskScheduler;
//    }
//
//    /**
//     * 注册或更新定时任务
//     * @param timeStr 时间字符串（HHmm）
//     * @param task 任务执行逻辑
//     */
//    public void registerOrUpdateTask(String timeStr, Runnable task) {
//        // 先移除旧任务（如果存在）
//        removeTask(timeStr);
//
//        try {
//            // 解析时间
//            int hour = Integer.parseInt(timeStr.substring(0, 2));
//            int minute = Integer.parseInt(timeStr.substring(2, 4));
//
//            // 计算首次执行时间（今天的该时间点，如果已过则为明天）
//            LocalTime taskTime = LocalTime.of(hour, minute);
//            LocalTime now = LocalTime.now();
//            Date firstExecutionTime;
//
//            if (taskTime.isAfter(now)) {
//                // 今天还没到该时间
//                firstExecutionTime = Date.from(
//                        taskTime.atDate(java.time.LocalDate.now())
//                                .atZone(ZoneId.systemDefault())
//                                .toInstant()
//                );
//            } else {
//                // 今天已过该时间，推迟到明天
//                firstExecutionTime = Date.from(
//                        taskTime.atDate(java.time.LocalDate.now().plusDays(1))
//                                .atZone(ZoneId.systemDefault())
//                                .toInstant()
//                );
//            }
//
//            // 注册新任务（间隔24小时执行一次）
//            ScheduledFuture<?> future = taskScheduler.scheduleAtFixedRate(
//                    task,
//                    firstExecutionTime,
//                    24L * 60 * 60 * 1000
//            );
//
//            scheduledTasks.put(timeStr, future);
//            log.info("成功注册/更新时间[{}]的定时任务", timeStr);
//
//        } catch (Exception e) {
//            log.error("注册时间[{}]的任务失败", timeStr, e);
//        }
//    }
//
//    /**
//     * 移除指定时间的定时任务
//     * @param timeStr 时间字符串（HHmm）
//     */
//    public void removeTask(String timeStr) {
//        ScheduledFuture<?> future = scheduledTasks.get(timeStr);
//        if (future != null) {
//            future.cancel(false); // 取消任务
//            scheduledTasks.remove(timeStr);
//            log.info("已移除时间[{}]的定时任务", timeStr);
//        }
//    }
//
//    /**
//     * 检查任务是否存在
//     */
//    public boolean hasTask(String timeStr) {
//        return scheduledTasks.containsKey(timeStr)
//                && !scheduledTasks.get(timeStr).isCancelled();
//    }
//}
package com.bytebroad.ai.learningreminder.task;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

@Slf4j
@Component
public class ReminderTaskUtil {

    private final Map<String, ScheduledFuture<?>> scheduledTasks = new ConcurrentHashMap<>();
    private final TaskScheduler taskScheduler;

    // 支持的时间格式器（先尝试带冒号的，再尝试不带冒号的）
    private static final DateTimeFormatter[] TIME_FORMATTERS = {
            DateTimeFormatter.ofPattern("HH:mm"),
            DateTimeFormatter.ofPattern("HHmm")
    };

    public ReminderTaskUtil(TaskScheduler taskScheduler) {
        this.taskScheduler = taskScheduler;
    }

    /**
     * 注册或更新定时任务（兼容HH:mm和HHmm格式）
     */
    public void registerOrUpdateTask(String timeStr, Runnable task) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            log.error("时间字符串不能为空");
            return;
        }

        // 先移除旧任务（使用标准化后的时间字符串作为key，避免重复）
        String normalizedTime = normalizeTimeStr(timeStr);
        removeTask(normalizedTime);

        try {
            // 解析时间（兼容两种格式）
            LocalTime taskTime = parseTime(timeStr);
            if (taskTime == null) {
                log.error("时间格式错误，支持HH:mm或HHmm（例如22:43或2243），输入:{}", timeStr);
                return;
            }

            // 计算首次执行时间
            LocalTime now = LocalTime.now();
            Date firstExecutionTime;

            if (taskTime.isAfter(now)) {
                // 今天未到该时间
                firstExecutionTime = Date.from(
                        taskTime.atDate(java.time.LocalDate.now())
                                .atZone(ZoneId.systemDefault())
                                .toInstant()
                );
            } else {
                // 今天已过，推迟到明天
                firstExecutionTime = Date.from(
                        taskTime.atDate(java.time.LocalDate.now().plusDays(1))
                                .atZone(ZoneId.systemDefault())
                                .toInstant()
                );
            }

            // 注册每日重复任务
            ScheduledFuture<?> future = taskScheduler.scheduleAtFixedRate(
                    task,
                    firstExecutionTime,
                    24 * 60 * 60 * 1000L // 24小时
            );

            scheduledTasks.put(normalizedTime, future);
            log.info("成功注册/更新时间[{}]的定时任务（标准化后:{}）", timeStr, normalizedTime);

        } catch (Exception e) {
            log.error("注册时间[{}]的任务失败", timeStr, e);
        }
    }

    /**
     * 解析时间字符串（支持HH:mm和HHmm）
     */
    private LocalTime parseTime(String timeStr) {
        for (DateTimeFormatter formatter : TIME_FORMATTERS) {
            try {
                return LocalTime.parse(timeStr, formatter);
            } catch (Exception e) {
                // 尝试下一种格式
                continue;
            }
        }
        return null; // 所有格式都解析失败
    }

    /**
     * 将时间字符串标准化为HHmm格式（作为map的key，避免重复）
     */
    private String normalizeTimeStr(String timeStr) {
        LocalTime time = parseTime(timeStr);
        if (time == null) {
            return timeStr; // 解析失败时返回原字符串（避免空指针）
        }
        return time.format(DateTimeFormatter.ofPattern("HHmm"));
    }

    /**
     * 移除指定时间的定时任务（支持原始格式或标准化格式）
     */
    public void removeTask(String timeStr) {
        if (timeStr == null) {
            return;
        }
        // 先尝试标准化格式的key，再尝试原始字符串
        String normalizedTime = normalizeTimeStr(timeStr);
        ScheduledFuture<?> future = scheduledTasks.remove(normalizedTime);
        if (future == null) {
            future = scheduledTasks.remove(timeStr);
        }
        if (future != null) {
            future.cancel(false);
            log.info("已移除时间[{}]的定时任务（标准化后:{}）", timeStr, normalizedTime);
        }
    }

    public boolean hasTask(String timeStr) {
        String normalizedTime = normalizeTimeStr(timeStr);
        ScheduledFuture<?> future = scheduledTasks.get(normalizedTime);
        if (future == null) {
            future = scheduledTasks.get(timeStr);
        }
        return future != null && !future.isCancelled();
    }
}