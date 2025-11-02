
package com.bytebroad.ai.learningreminder.controller;

import com.bytebroad.ai.learningreminder.dto.*;
import com.bytebroad.ai.learningreminder.service.LearningreminderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam; // 补充导入ApiParam
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated; // 补充导入Validated
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // 补充导入RequestBody
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学习提醒管理控制器
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 * @代工厂 000厂
 */
@Slf4j
@RestController
@RequestMapping("/api/learningreminder")
@Api(tags = "学习提醒管理")
public class LearningreminderController {

    @Autowired
    private LearningreminderService learningreminderService;

    /**
     * 触发每日学习提醒
     *
     * @return 触发每日学习提醒返回参数
     */
    @PostMapping("/triggerDailyLearningReminder")
    @ApiOperation(value = "触发每日学习提醒", notes = "无需传递任何参数，调用即可触发每日学习提醒")
    public TriggerDailyLearningReminderResponseDto triggerDailyLearningReminder() {
        // 关键修复：使用DTO的Builder创建实例（兼容私有构造方法），无需请求体
        TriggerDailyLearningReminderRequestDto request = TriggerDailyLearningReminderRequestDto.builder().build();
        return learningreminderService.triggerDailyLearningReminder(request);
    }

    /**
     * 根据用户ID查询站内信列表
     *
     * @param request 查询请求参数（用户ID必传，支持分页、阅读状态筛选）
     * @return 站内信列表（含总记录数、总页数）
     */
    @PostMapping("/queryStationLetters")
    @ApiOperation(value = "查询用户站内信", notes = "根据用户ID查询未删除的站内信，支持分页和阅读状态筛选")
    public QueryStationLettersResponseDto queryStationLetters(
            @ApiParam(value = "查询请求参数", required = true)
            @RequestBody @Validated QueryStationLettersRequestDto request
    ) {
        log.info("接收查询站内信请求，参数：{}", request);
        return learningreminderService.queryStationLettersByUserId(request);
    }

    @PostMapping("/markAsRead")
    @ApiOperation(value = "标记站内信为已读", notes = "用户查看站内信后，将未读状态更新为已读")
    public UpdateStationLetterReadStatusResponseDto markAsRead(
            @ApiParam(value = "标记已读请求参数", required = true)
            @RequestBody @Validated UpdateStationLetterReadStatusRequestDto request
    ) {
        log.info("接收标记站内信为已读请求，参数：{}", request);
        return learningreminderService.markAsRead(request);
    }

  /**
     * 批量删除站内信
     *
     * @param request 批量删除请求参数（用户ID和站内信ID列表）
     * @return 批量删除结果
     */
    @PostMapping("/deleteStationLetters")
    @ApiOperation(value = "批量删除站内信", notes = "批量删除已读的站内信，未读消息不允许删除")
    public DeleteStationLettersResponseDto deleteStationLetters(
            @ApiParam(value = "批量删除请求参数", required = true)
            @RequestBody @Validated DeleteStationLettersRequestDto request
    ) {
        log.info("接收批量删除站内信请求，用户ID：{}，站内信数量：{}",
                request.getUserId(), request.getStationLetterIds().size());
        return learningreminderService.deleteStationLetters(request);
    }
}