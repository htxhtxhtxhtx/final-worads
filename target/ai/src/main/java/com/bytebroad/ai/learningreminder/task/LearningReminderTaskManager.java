// package com.bytebroad.ai.learningreminder.task;

// import com.bytebroad.ai.learningreminder.service.LearningreminderService;
// import com.bytebroad.ai.persistence.entity.User;
// import com.bytebroad.ai.persistence.mapper.UserMapper;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.ApplicationRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.scheduling.TaskScheduler;
// import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

// import java.time.LocalDate;
// import java.time.LocalTime;
// import java.time.ZoneId;
// import java.util.Date;
// import java.util.List;
// import java.util.Set;
// import java.util.concurrent.ConcurrentHashMap;
// import java.util.stream.Collectors;

// /**
//  * 学习提醒动态定时任务管理器
//  * 功能：根据用户设置的提醒时间，自动注册对应时间的定时任务
//  */
// @Slf4j
// @Configuration
// public class LearningReminderTaskManager {

//     @Autowired
//     private UserMapper userMapper;

//     @Autowired
//     private LearningreminderService learningreminderService;

//     // 存储已注册的任务时间（避免重复注册）
//     private final Set<String> registeredTimes = ConcurrentHashMap.newKeySet();

//     /**
//      * 初始化定时任务线程池
//      */
//     @Bean
//     public TaskScheduler taskScheduler() {
//         ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
//         scheduler.setPoolSize(5); // 5个线程足够处理定时任务
//         scheduler.setThreadNamePrefix("learning-reminder-");
//         scheduler.setAwaitTerminationSeconds(60);
//         scheduler.setWaitForTasksToCompleteOnShutdown(true);
//         return scheduler;
//     }

//     /**
//      * 系统启动后自动注册所有用户的提醒时间任务
//      */
//     @Bean
//     public ApplicationRunner registerReminderTasks(TaskScheduler scheduler) {
//         return args -> {
//             log.info("开始初始化学习提醒定时任务...");
            
//             // 1. 查询所有设置了提醒的用户，获取唯一的提醒时间集合
//             List<String> uniqueReminderTimes = userMapper.selectList(
//                     new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>()
//                             .eq("learning_reminder_switch", 1)
//                             .eq("delete_flag", "N")
//                             .select("reminder_time")
//             ).stream()
//                     .map(User::getReminderTime)
//                     .filter(time -> time != null && time.matches("\\d{4}")) // 校验格式：HHmm
//                     .distinct() // 去重，每个时间点只注册一个任务
//                     .collect(Collectors.toList());

//             // 2. 为每个唯一时间注册定时任务
//             for (String timeStr : uniqueReminderTimes) {
//                 registerTaskForTime(scheduler, timeStr);
//             }

//             log.info("学习提醒定时任务初始化完成，共注册 {} 个时间点任务", uniqueReminderTimes.size());
//         };
//     }

//     /**
//      * 为指定时间注册定时任务
//      * @param timeStr 时间字符串，格式 HHmm（如 0700 表示7:00）
//      */
//     private void registerTaskForTime(TaskScheduler scheduler, String timeStr) {
//         if (registeredTimes.contains(timeStr)) {
//             log.debug("时间点[{}]的任务已注册，跳过", timeStr);
//             return;
//         }

//         try {
//             // 解析时间：HHmm -> 小时和分钟
//             int hour = Integer.parseInt(timeStr.substring(0, 2));
//             int minute = Integer.parseInt(timeStr.substring(2, 4));
            
//             // 校验时间合法性
//             if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
//                 log.warn("无效的提醒时间格式：{}，跳过注册", timeStr);
//                 return;
//             }

//             // 转换为 Date 类型的开始时间（今天的该时间点）
//             Date startTime = Date.from(
//                     LocalTime.of(hour, minute)
//                             .atDate(LocalDate.now())
//                             .atZone(ZoneId.systemDefault())
//                             .toInstant()
//             );

//             // 注册定时任务（使用 Date + long 重载方法，间隔24小时）
//             scheduler.scheduleAtFixedRate(
//                     () -> executeReminderTask(timeStr), // 任务执行逻辑
//                     startTime,
//                     24L * 60 * 60 * 1000 // 间隔时间：24小时（毫秒数，long类型）
//             );

//             registeredTimes.add(timeStr);
//             log.info("成功注册提醒时间[{}]的定时任务", timeStr);
//         } catch (Exception e) {
//             log.error("注册时间点[{}]的定时任务失败", timeStr, e);
//         }
//     }

//     /**
//      * 执行提醒任务：向该时间点设置的用户发送提醒
//      */
//     private void executeReminderTask(String timeStr) {
//         log.info("开始执行[{}]的学习提醒任务", timeStr);
        
//         try {
//             // 调用服务层方法发送提醒
//             learningreminderService.triggerLearningReminderByTime(timeStr);
            
//         } catch (Exception e) {
//             log.error("[{}]的学习提醒任务执行失败", timeStr, e);
//         }
//     }
// }

package com.bytebroad.ai.learningreminder.task;

import com.bytebroad.ai.learningreminder.service.LearningreminderService;
import com.bytebroad.ai.persistence.entity.User;
import com.bytebroad.ai.persistence.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Configuration
public class LearningReminderTaskManager {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private LearningreminderService learningreminderService;

    @Autowired
    private ReminderTaskUtil taskUtil; // 注入任务工具类

    /**
     * 系统启动时初始化所有任务
     */
    @Bean
    public ApplicationRunner registerReminderTasks(TaskScheduler scheduler) {
        return args -> {
            log.info("开始初始化学习提醒定时任务...");
            
            // 获取所有唯一的提醒时间
            List<String> uniqueReminderTimes = userMapper.selectList(
                    new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>()
                            .eq("learning_reminder_switch", 1)
                            .eq("delete_flag", "N")
                            .select("reminder_time")
            ).stream()
                    .map(User::getReminderTime)
                    .filter(time -> time != null && time.matches("\\d{4}"))
                    .distinct()
                    .collect(Collectors.toList());

            // 为每个时间注册任务（使用工具类）
            for (String timeStr : uniqueReminderTimes) {
                registerTaskForTime(timeStr);
            }

            log.info("初始化完成，共注册 {} 个时间点任务", uniqueReminderTimes.size());
        };
    }

    /**
     * 注册单个时间点的任务
     */
    private void registerTaskForTime(String timeStr) {
        // 任务执行逻辑：调用提醒服务
        Runnable task = () -> learningreminderService.triggerLearningReminderByTime(timeStr);
        
        // 使用工具类注册/更新任务
        taskUtil.registerOrUpdateTask(timeStr, task);
    }

    // 对外提供方法：供用户修改时间时调用
    public void updateUserReminderTime(String oldTimeStr, String newTimeStr) {
        // 1. 如果旧时间存在，检查是否还有其他用户使用，没有则移除任务
        if (oldTimeStr != null && !oldTimeStr.isEmpty()) {
            long userCount = userMapper.selectCount(
                    new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>()
                            .eq("learning_reminder_switch", 1)
                            .eq("delete_flag", "N")
                            .eq("reminder_time", oldTimeStr)
            );
            if (userCount == 0) {
                taskUtil.removeTask(oldTimeStr); // 旧时间无用户使用，移除任务
            }
        }

        // 2. 注册新时间的任务（如果不存在）
        if (newTimeStr != null && !newTimeStr.isEmpty() 
                && !taskUtil.hasTask(newTimeStr)) {
            registerTaskForTime(newTimeStr);
        }
    }
}