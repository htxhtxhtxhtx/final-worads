
/*
@(#) EbbinghausScheduler.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.components;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
/**
 * 艾宾浩斯遗忘曲线调度器
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Slf4j
@Component
public class EbbinghausScheduler {
    /**
     * 定时检查需要复习的单词（每天凌晨2点执行）
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void checkReviewWords() {
        log.info("开始执行艾宾浩斯遗忘曲线定时任务：检查需要复习的单词");
        // 实际实现会在这里添加具体的业务逻辑
        // 例如：查询需要复习的学习记录，发送提醒等
        log.info("艾宾浩斯遗忘曲线定时任务执行完成");
    }
}
		
