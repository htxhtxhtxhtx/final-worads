
/*
@(#) ErrorWordInfoDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbook.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 错题信息DTO
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "错题信息")
public class ErrorWordInfoDto {
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID")
    private String wordId;
    /**
     * 单词文本
     */
    @ApiModelProperty(value = "单词文本")
    private String wordText;
    /**
     * 音标
     */
    @ApiModelProperty(value = "音标")
    private String phoneticSymbol;
    /**
     * 词性
     */
    @ApiModelProperty(value = "词性")
    private String partOfSpeech;
    /**
     * 释义
     */
    @ApiModelProperty(value = "释义")
    private String meaning;
    /**
     * 错误次数
     */
    @ApiModelProperty(value = "错误次数")
    private Long errorCount;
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
		
