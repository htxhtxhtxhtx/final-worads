
/*
@(#) CancelCollectionResponseDto.java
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
 * 取消收藏单词返回参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "取消收藏单词返回参数")
public class CancelCollectionResponseDto {
    /**
     * 是否取消收藏成功标识
     */
    @ApiModelProperty(value = "是否取消收藏成功标识")
    private Boolean success;
}
		
