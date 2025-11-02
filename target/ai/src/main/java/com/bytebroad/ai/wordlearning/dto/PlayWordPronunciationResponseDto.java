
/*
@(#) PlayWordPronunciationResponseDto.java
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
 * 播放单词发音返回参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "播放单词发音返回参数")
public class PlayWordPronunciationResponseDto {
    /**
     * 发音URL
     */
    @ApiModelProperty(value = "发音URL")
    private String pronunciationUrl;
    /**
     * 发音合成参数
     */
    @ApiModelProperty(value = "发音合成参数")
    private String synthesisParams;
    /**
     * 是否播放成功标识
     */
    @ApiModelProperty(value = "是否播放成功标识")
    private Boolean success;

    /**
     * 返回提示信息（例如错误或成功说明）
     */
    @ApiModelProperty(value = "返回提示信息")
    private String message;
    /**
     * 播放模式（online 表示在线发音，offline 表示离线合成）
     */
    @ApiModelProperty(value = "播放模式（online 表示在线发音，offline 表示离线合成）")
    private String playMode;
}
		
