package com.bytebroad.ai.wordlearning.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

/**
 * 离线操作记录传输对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ApiModel(description = "离线操作记录传输对象")
public class OfflineOperationDto {

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "单词ID")
    private String wordId;

    @ApiModelProperty(value = "操作类型（favorite 或 mastery）")
    private String type;

    @ApiModelProperty(value = "操作状态：收藏/取消收藏 或 掌握度等级")
    private boolean status;

    @ApiModelProperty(value = "创建时间戳")
    private Long createTime;
}