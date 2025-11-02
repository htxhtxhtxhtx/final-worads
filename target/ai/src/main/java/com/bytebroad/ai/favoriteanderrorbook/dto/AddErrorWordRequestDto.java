
/*
@(#) AddErrorWordRequestDto.java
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
 * 添加单词到错题本请求参数
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "添加单词到错题本请求参数")
public class AddErrorWordRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, example = "user-uuid")
    @Builder.Default
    private String userId = "";
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID", required = true, example = "word-uuid")
    @Builder.Default
    private String wordId = "";
}
		
