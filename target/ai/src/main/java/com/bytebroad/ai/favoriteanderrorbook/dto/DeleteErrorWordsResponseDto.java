
/*
@(#) DeleteErrorWordsResponseDto.java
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
 * 删除错题响应参数
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "删除错题响应参数")
public class DeleteErrorWordsResponseDto {
    /**
     * 是否删除成功标识
     */
    @ApiModelProperty(value = "是否删除成功标识")
    private Boolean success;
}
		
