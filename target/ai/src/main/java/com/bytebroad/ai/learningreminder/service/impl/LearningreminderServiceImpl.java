/*
@(#) LearningreminderServiceImpl.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.learningreminder.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bytebroad.ai.learningreminder.dto.*;
import com.bytebroad.ai.learningreminder.service.LearningreminderService;
import com.bytebroad.ai.persistence.entity.StationLetter;
import com.bytebroad.ai.persistence.entity.User;
import com.bytebroad.ai.persistence.mapper.StationLetterMapper;
import com.bytebroad.ai.persistence.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.concurrent.atomic.AtomicInteger;
// 导入ArrayList（解决"找不到符号: 类 ArrayList"）
import java.util.ArrayList;
// 导入List（支持ArrayList声明）
import java.util.List;

/**
 * 学习提醒管理服务实现类
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 * @代工厂 000厂
 */
@Slf4j
@Service
public class LearningreminderServiceImpl implements LearningreminderService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private StationLetterMapper stationLetterMapper;

    // @Override
    // @Transactional(rollbackFor = Exception.class)
    // public TriggerDailyLearningReminderResponseDto triggerDailyLearningReminder(TriggerDailyLearningReminderRequestDto request) {
    //     log.info("开始触发每日学习提醒");
    //     int sendCount = 0;

    //     try {
    //         // 1. 筛选目标用户
    //         LocalTime currentTime = LocalTime.now().withSecond(0).withNano(0);
    //         String currentTimeStr = currentTime.format(DateTimeFormatter.ofPattern("HHmm"));

    //         QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
    //         userQueryWrapper.eq("learning_reminder_switch", 1)
    //                         .eq("reminder_time", currentTimeStr)
    //                         .eq("delete_flag", "N");

    //         List<User> targetUsers = userMapper.selectList(userQueryWrapper);
    //         log.info("当前时间[{}]，匹配到用户{}人", currentTimeStr, targetUsers.size());

    //         // 2. 生成提醒内容
    //         String title = "【智能背单词】今日学习提醒";
    //         String content = "您的背单词时间到了，按艾宾浩斯节奏巩固，记忆更深刻～ 点击查看学习计划";
    //         String jumpLink = "/learning/plan";
    //         long currentTimestamp = System.currentTimeMillis();

    //         // 3. 发送站内信
    //         for (User user : targetUsers) {
    //             try {
    //                 StationLetter stationLetter = StationLetter.builder()
    //                         .stationLetterId(UUID.randomUUID().toString())
    //                         .userId(user.getId())
    //                         .title(title)
    //                         .content(content)
    //                         .jumpLink(jumpLink)
    //                         .readStatus(0L)
    //                         .createTime(currentTimestamp)
    //                         .updateTime(currentTimestamp)
    //                         .deleteFlag("N")
    //                         .build();

    //                 stationLetterMapper.insert(stationLetter);
    //                 sendCount++;
    //             } catch (Exception e) {
    //                 log.error("用户[{}]发送失败", user.getId(), e);
    //             }
    //         }

    //         log.info("提醒触发完成，成功发送{}条", sendCount);
            
    //         // 修复：使用DTO的Builder创建实例（兼容私有构造）
    //         return TriggerDailyLearningReminderResponseDto.builder().build();

    //     } catch (Exception e) {
    //         log.error("触发提醒异常", e);
    //         // 修复：使用DTO的Builder创建实例
    //         return TriggerDailyLearningReminderResponseDto.builder().build();
    //     }
    // }
//     @Override
// @Transactional(rollbackFor = Exception.class)
// public void triggerLearningReminderByTime(String timeStr) {
//     log.info("开始触发[{}]的学习提醒", timeStr);
//     int sendCount = 0;

//     try {
//         // 1. 筛选该时间点设置的用户（复用原有逻辑，时间参数改为传入的timeStr）
//         QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
//         userQueryWrapper.eq("learning_reminder_switch", 1)
//                         .eq("reminder_time", timeStr) // 使用传入的时间筛选
//                         .eq("delete_flag", "N");

//         List<User> targetUsers = userMapper.selectList(userQueryWrapper);
//         log.info("时间[{}]，匹配到用户{}人", timeStr, targetUsers.size());

//         // 2. 生成提醒内容（与原有逻辑一致）
//         String title = "【智能背单词】今日学习提醒";
//         String content = "您的背单词时间到了，按艾宾浩斯节奏巩固，记忆更深刻～ 点击查看学习计划";
//         String jumpLink = "/learning/plan";
//         long currentTimestamp = System.currentTimeMillis();

//         // 3. 发送站内信（与原有逻辑一致）
//         for (User user : targetUsers) {
//             try {
//                 StationLetter stationLetter = StationLetter.builder()
//                         .stationLetterId(UUID.randomUUID().toString())
//                         .userId(user.getId())
//                         .title(title)
//                         .content(content)
//                         .jumpLink(jumpLink)
//                         .readStatus(0L)
//                         .createTime(currentTimestamp)
//                         .updateTime(currentTimestamp)
//                         .deleteFlag("N")
//                         .build();

//                 stationLetterMapper.insert(stationLetter);
//                 sendCount++;
//             } catch (Exception e) {
//                 log.error("用户[{}]发送失败", user.getId(), e);
//             }
//         }

//         log.info("[{}]的提醒触发完成，成功发送{}条", timeStr, sendCount);

//     } catch (Exception e) {
//         log.error("[{}]的提醒触发异常", timeStr, e);
//         throw e; // 抛出异常让任务调度器记录
//     }
// }

   /**
     * 手动触发每日学习提醒（兼容原有接口）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public TriggerDailyLearningReminderResponseDto triggerDailyLearningReminder(TriggerDailyLearningReminderRequestDto request) {
        log.info("开始手动触发每日学习提醒");
        int sendCount = 0;

        try {
            // 1. 筛选所有开启提醒的用户（忽略时间，手动触发时发送给所有符合条件用户）
            QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
            userQueryWrapper.eq("learning_reminder_switch", 1)
                            .eq("delete_flag", "N");

            List<User> targetUsers = userMapper.selectList(userQueryWrapper);
            log.info("手动触发提醒，匹配到用户{}人", targetUsers.size());

            // 2. 生成提醒内容
            String title = "【智能背单词】今日学习提醒";
            String content = "您的背单词时间到了，按艾宾浩斯节奏巩固，记忆更深刻～ 点击查看学习计划";
            String jumpLink = "/learning/plan";
            long currentTimestamp = System.currentTimeMillis();

            // 3. 发送站内信
            for (User user : targetUsers) {
                try {
                    StationLetter stationLetter = StationLetter.builder()
                            .stationLetterId(UUID.randomUUID().toString())
                            .userId(user.getId())
                            .title(title)
                            .content(content)
                            .jumpLink(jumpLink)
                            .readStatus(0L)
                            .createTime(currentTimestamp)
                            .updateTime(currentTimestamp)
                            .deleteFlag("N")
                            .build();

                    stationLetterMapper.insert(stationLetter);
                    sendCount++;
                } catch (Exception e) {
                    log.error("用户[{}]发送失败", user.getId(), e);
                }
            }

            log.info("手动提醒触发完成，成功发送{}条", sendCount);
            
            // 返回成功响应
            return TriggerDailyLearningReminderResponseDto.builder()
                    .success(true)
                    .message("触发成功，共发送" + sendCount + "条提醒")
                    .build();

        } catch (Exception e) {
            log.error("手动触发提醒异常", e);
            // 返回失败响应
            return TriggerDailyLearningReminderResponseDto.builder()
                    .success(false)
                    .message("触发失败：" + e.getMessage())
                    .build();
        }
    }

    /**
     * 按指定时间触发学习提醒（定时任务调用）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void triggerLearningReminderByTime(String timeStr) {
        log.info("开始触发[{}]的学习提醒", timeStr);
        int sendCount = 0;

        try {
            // 1. 筛选该时间点设置的用户
            QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
            userQueryWrapper.eq("learning_reminder_switch", 1)
                            .eq("reminder_time", timeStr) // 按指定时间筛选
                            .eq("delete_flag", "N");

            List<User> targetUsers = userMapper.selectList(userQueryWrapper);
            log.info("时间[{}]，匹配到用户{}人", timeStr, targetUsers.size());

            // 2. 生成提醒内容
            String title = "【智能背单词】今日学习提醒";
            String content = "您的背单词时间到了，按艾宾浩斯节奏巩固，记忆更深刻～ 点击查看学习计划";
            String jumpLink = "/learning/plan";
            long currentTimestamp = System.currentTimeMillis();

            // 3. 发送站内信
            for (User user : targetUsers) {
                try {
                    StationLetter stationLetter = StationLetter.builder()
                            .stationLetterId(UUID.randomUUID().toString())
                            .userId(user.getId())
                            .title(title)
                            .content(content)
                            .jumpLink(jumpLink)
                            .readStatus(0L)
                            .createTime(currentTimestamp)
                            .updateTime(currentTimestamp)
                            .deleteFlag("N")
                            .build();

                    stationLetterMapper.insert(stationLetter);
                    sendCount++;
                } catch (Exception e) {
                    log.error("用户[{}]发送失败", user.getId(), e);
                }
            }

            log.info("[{}]的提醒触发完成，成功发送{}条", timeStr, sendCount);

        } catch (Exception e) {
            log.error("[{}]的提醒触发异常", timeStr, e);
            throw e; // 抛出异常便于任务调度器记录
        }
    }
  @Override
    @Transactional(rollbackFor = Exception.class)
    public QueryStationLettersResponseDto queryStationLettersByUserId(QueryStationLettersRequestDto request) {
        log.info("开始根据用户ID查询站内信，请求参数：{}", request);

        // 参数校验
        if (request.getCurrentPage() == null || request.getCurrentPage() < 1) {
            request.setCurrentPage(1);
        }
        if (request.getPageSize() == null || request.getPageSize() < 1 || request.getPageSize() > 50) {
            request.setPageSize(10);
        }

        // 构建查询条件
        QueryWrapper<StationLetter> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", request.getUserId())
                    .eq("delete_flag", "N")
                    .orderByDesc("create_time");

        if (request.getReadStatus() != null) {
            queryWrapper.eq("read_status", request.getReadStatus());
        }

        // 分页查询
        IPage<StationLetter> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        IPage<StationLetter> stationLetterPage = stationLetterMapper.selectPage(page, queryWrapper);

        // 关键修改：引用独立的StationLetterInfoDto，转换逻辑调整
        List<StationLetterInfoDto> dtoList = stationLetterPage.getRecords().stream()
                .map(entity -> StationLetterInfoDto.builder()
                        .stationLetterId(entity.getStationLetterId())
                        .title(entity.getTitle())
                        .content(entity.getContent())
                        .jumpLink(entity.getJumpLink())
                        .readStatus(entity.getReadStatus()) // 与DTO的Long类型匹配
                        .createTime(entity.getCreateTime()) // 与DTO的Long类型匹配
                        .build())
                .collect(Collectors.toList());

        // 封装响应（stationLetterList直接传入独立DTO的列表）
        return QueryStationLettersResponseDto.builder()
                .totalRecords(stationLetterPage.getTotal())
                .totalPages((int) Math.ceil((double) stationLetterPage.getTotal() / request.getPageSize()))
                .stationLetterList(dtoList) // 类型完全匹配
                .build();
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public UpdateStationLetterReadStatusResponseDto markAsRead(UpdateStationLetterReadStatusRequestDto request) {
        log.info("开始标记站内信为已读，用户ID：{}，站内信ID：{}", request.getUserId(), request.getStationLetterId());
        
        // 1. 参数校验
        if (request.getUserId() == null || request.getUserId().length() > 36) {
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(false)
                    .message("用户ID格式错误")
                    .build();
        }
        if (request.getStationLetterId() == null || request.getStationLetterId().length() > 36) {
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(false)
                    .message("站内信ID格式错误")
                    .build();
        }
        
        // 2. 查询站内信是否存在且属于该用户
        QueryWrapper<StationLetter> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("station_letter_id", request.getStationLetterId())
                    .eq("user_id", request.getUserId())
                    .eq("delete_flag", "N");
        
        StationLetter stationLetter = stationLetterMapper.selectOne(queryWrapper);
        if (stationLetter == null) {
            log.warn("站内信不存在或不属于该用户，用户ID：{}，站内信ID：{}", request.getUserId(), request.getStationLetterId());
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(false)
                    .message("站内信不存在或已被删除")
                    .build();
        }
        
        // 3. 如果已是已读状态，直接返回成功
        if (stationLetter.getReadStatus() == 1L) {
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(true)
                    .message("已是已读状态")
                    .build();
        }
        
        // 4. 更新为已读状态
        stationLetter.setReadStatus(1L);
        stationLetter.setUpdateTime(System.currentTimeMillis());
        int updateCount = stationLetterMapper.updateById(stationLetter);
        
        if (updateCount > 0) {
            log.info("标记站内信为已读成功，站内信ID：{}", request.getStationLetterId());
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(true)
                    .message("标记已读成功")
                    .build();
        } else {
            log.error("标记站内信为已读失败，站内信ID：{}", request.getStationLetterId());
            return UpdateStationLetterReadStatusResponseDto.builder()
                    .success(false)
                    .message("标记已读失败，请重试")
                    .build();
        }
    }

/**
 * 批量删除站内信（未读消息不允许删除）
 */
@Override
@Transactional(rollbackFor = Exception.class)
public DeleteStationLettersResponseDto deleteStationLetters(DeleteStationLettersRequestDto request) {
    log.info("开始批量删除站内信，用户ID：{}，站内信数量：{}", 
            request.getUserId(), request.getStationLetterIds().size());
    
    // 参数校验（与deleteErrorWords保持一致）
    if (request.getUserId() == null || request.getUserId().isEmpty()) {
        throw new IllegalArgumentException("用户ID不能为空");
    }
    if (request.getStationLetterIds() == null || request.getStationLetterIds().isEmpty()) {
        throw new IllegalArgumentException("站内信ID列表不能为空");
    }
    
    int deletedCount = 0;
    int failedCount = 0;
    
    // 遍历所有要删除的站内信ID（普通for循环，与参考方法一致）
    for (int i = 0; i < request.getStationLetterIds().size(); i++) {
        String stationLetterId = request.getStationLetterIds().get(i);
        
        try {
            // 1. 查询站内信是否存在且属于该用户
            QueryWrapper<StationLetter> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("station_letter_id", stationLetterId)
                    .eq("user_id", request.getUserId())
                    .eq("delete_flag", "N");
            
            StationLetter stationLetter = stationLetterMapper.selectOne(queryWrapper);
            if (stationLetter == null) {
                log.warn("站内信不存在或已删除，ID：{}", stationLetterId);
                failedCount++;
                continue;
            }
            
            // 2. 验证消息是否已读
            if (stationLetter.getReadStatus() == 0L) {
                log.warn("未读消息不允许删除，ID：{}", stationLetterId);
                failedCount++;
                continue;
            }
            
            // 3. 执行逻辑删除
            stationLetter.setDeleteFlag("Y");
            stationLetter.setUpdateTime(System.currentTimeMillis());
            int updateCount = stationLetterMapper.updateById(stationLetter);
            
            if (updateCount > 0) {
                deletedCount++;
                log.info("站内信删除成功，ID：{}", stationLetterId);
            } else {
                log.error("站内信删除失败，ID：{}", stationLetterId);
                failedCount++;
            }
        } catch (Exception e) {
            log.error("删除站内信异常，ID：{}", stationLetterId, e);
            failedCount++;
        }
    }
    
    // 构建响应结果（简化，无单条失败详情）
    boolean isSuccess = failedCount == 0;
    String message = isSuccess ? 
            String.format("成功删除%d条站内信", deletedCount) : 
            String.format("批量删除完成，成功%d条，失败%d条", deletedCount, failedCount);
    
    return DeleteStationLettersResponseDto.builder()
            .success(isSuccess)
            .message(message)
            .deletedCount(deletedCount)
            .failedCount(failedCount)
            .build();
}
}