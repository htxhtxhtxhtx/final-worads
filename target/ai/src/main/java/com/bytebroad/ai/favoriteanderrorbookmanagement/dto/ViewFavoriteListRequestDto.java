
/*
@(#) ViewFavoriteListRequestDto.java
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
 * 查看收藏列表请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查看收藏列表请求参数")
public class ViewFavoriteListRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, example = "")
    @Builder.Default
    private String userId = "";
    /**
     * 单词关键词
     */
    @ApiModelProperty(value = "单词关键词", required = false, example = "")
    @Builder.Default
    private String wordKeyword = "";
    /**
     * 词库名称
     */
    @ApiModelProperty(value = "词库名称", required = false, example = "")
    @Builder.Default
    private String libraryName = "";
    /**
     * 当前页码
     */
    @ApiModelProperty(value = "当前页码", required = true, example = "")
    @Builder.Default
    private Integer currentPage = 1;
    /**
     * 每页数量
     */
    @ApiModelProperty(value = "每页数量", required = true, example = "")
    @Builder.Default
    private Integer pageSize = 20;
}
		
