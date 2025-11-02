
/*
@(#) PlayWordPronunciationRequestDto.java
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
 * 播放单词发音请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "播放单词发音请求参数")
public class PlayWordPronunciationRequestDto {
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID", required = true, notes = "长度:36")
    @Builder.Default
    private String wordId = "";
    /**
     * 用户网络状态
     */
    @ApiModelProperty(value = "用户网络状态", notes = "枚举值:0(离线),1(在线) 默认:1")
    @Builder.Default
    private Long networkStatus = 1L;
}
		
