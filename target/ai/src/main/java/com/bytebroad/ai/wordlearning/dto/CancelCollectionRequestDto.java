
/*
@(#) CancelCollectionRequestDto.java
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
 * 取消收藏单词请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "取消收藏单词请求参数")
public class CancelCollectionRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, notes = "长度:36")
    @Builder.Default
    private String userId = "";
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID", required = true, notes = "长度:36")
    @Builder.Default
    private String wordId = "";
}
		
