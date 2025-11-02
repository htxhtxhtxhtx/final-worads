package com.bytebroad.ai.user.dto;

import lombok.Data;

/**
 * 用户信息 DTO
 * 用于 getUserInfo 接口返回数据
 */
@Data
public class UserInfoDto {
    private String userId;
    private String currentThesaurusId; // 当前词库 ID
    private Integer dailyNewWordGoal;  // 每日新单词目标（页大小）
}