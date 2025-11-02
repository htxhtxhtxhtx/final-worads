
/*
@(#) LearningreminderService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.learningreminder.service;
import com.bytebroad.ai.learningreminder.dto.*;
/**
 * 学习提醒管理服务接口
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 * @代工厂 000厂
 */
public interface LearningreminderService {
    /**
     * 触发每日学习提醒
     *
     * @param request 触发每日学习提醒请求参数
     * @return 触发每日学习提醒返回参数
     */
    TriggerDailyLearningReminderResponseDto triggerDailyLearningReminder(TriggerDailyLearningReminderRequestDto request);
    /**
     * 查询站内信
     *
     * @param request 查询站内信请求参数
     * @return 查询站内信返回参数
     */
    QueryStationLettersResponseDto queryStationLettersByUserId(QueryStationLettersRequestDto request);
    /**
     * 标记站内信已读
     *
     * @param request 标记站内信已读请求参数
     * @return 标记站内信已读返回参数
     */
    UpdateStationLetterReadStatusResponseDto markAsRead(UpdateStationLetterReadStatusRequestDto request);

/**
     * 按指定时间触发学习提醒
     * @param timeStr 时间字符串，格式HHmm
     */
    void triggerLearningReminderByTime(String timeStr);
    /**
     * 批量删除站内信
     *
     * @param request 批量删除站内信请求参数
     * @return 批量删除站内信返回参数
     */
    DeleteStationLettersResponseDto deleteStationLetters(DeleteStationLettersRequestDto request);
}

