
/*
@(#) DeleteErrorWordsRequestDto.java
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
import java.util.List;
/**
 * 删除错题请求参数
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "删除错题请求参数")
public class DeleteErrorWordsRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, example = "user-uuid")
    @Builder.Default
    private String userId = "";
    /**
     * 单词ID列表
     */
    @ApiModelProperty(value = "单词ID列表", required = true)
    private List<String> wordIds;
}
		
