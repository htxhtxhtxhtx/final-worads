
/*
@(#) WrongWordInfoDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
/**
 * 错题信息DTO
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "错题信息")
public class WrongWordInfoDto {
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID")
    private String wordId;
    /**
     * 单词文本
     */
    @ApiModelProperty(value = "单词文本")
    private String text;
    /**
     * 音标
     */
    @ApiModelProperty(value = "音标")
    private String phonetic;
    /**
     * 词性
     */
    @ApiModelProperty(value = "词性")
    private String partOfSpeech;
    /**
     * 释义
     */
    @ApiModelProperty(value = "释义")
    private String definition;
    /**
     * 例句
     */
    @ApiModelProperty(value = "例句")
    private String example;
    /**
     * 错误次数
     */
    @ApiModelProperty(value = "错误次数")
    private Integer errorCount;
    /**
     * 最近错误时间
     */
    @ApiModelProperty(value = "最近错误时间")
    private Long lastErrorTime;
    /**
     * 下次复习时间
     */
    @ApiModelProperty(value = "下次复习时间")
    private Long nextReviewTime;
}
		
