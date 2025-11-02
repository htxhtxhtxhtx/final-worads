
/*
@(#) FavoriteWordInfoDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbookmanagement.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 收藏单词信息DTO
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "收藏单词信息DTO")
public class FavoriteWordInfoDto {
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID", example = "")
    @Builder.Default
    private String wordId = "";
    /**
     * 单词文本
     */
    @ApiModelProperty(value = "单词文本", example = "")
    @Builder.Default
    private String wordText = "";
    /**
     * 音标
     */
    @ApiModelProperty(value = "音标", example = "")
    @Builder.Default
    private String phoneticSymbol = "";
    /**
     * 词性
     */
    @ApiModelProperty(value = "词性", example = "")
    @Builder.Default
    private String partOfSpeech = "";
    /**
     * 释义
     */
    @ApiModelProperty(value = "释义", example = "")
    @Builder.Default
    private String meaning = "";
        /**
     * 例句
     */
    @ApiModelProperty(value = "例句", example = "")
    @Builder.Default
    private String example = "";
    /**
     * 收藏时间
     */
    @ApiModelProperty(value = "收藏时间", example = "")
    @Builder.Default
    private Long favoriteTime = 0L;

            /**
     * 词库名称
     */
    @ApiModelProperty(value = "词库名称", example = "")
    @Builder.Default
    private String libraryName = "";
}
		
