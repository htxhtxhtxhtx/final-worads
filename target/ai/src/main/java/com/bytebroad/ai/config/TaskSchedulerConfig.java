package com.bytebroad.ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

/**
 * 任务调度器配置类
 * 解决TaskScheduler Bean找不到的问题
 */
@Configuration
public class TaskSchedulerConfig {

    /**
     * 定义TaskScheduler的Bean实例
     */
    @Bean
    public TaskScheduler taskScheduler() {
        // 使用Spring提供的ThreadPoolTaskScheduler实现
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        // 设置线程池大小（根据实际需求调整）
        scheduler.setPoolSize(5);
        // 设置线程名称前缀，便于日志追踪
        scheduler.setThreadNamePrefix("learning-reminder-scheduler-");
        // 设置任务执行超时时间
        scheduler.setAwaitTerminationSeconds(60);
        // 当JVM关闭时等待所有任务完成
        scheduler.setWaitForTasksToCompleteOnShutdown(true);
        return scheduler;
    }
}
