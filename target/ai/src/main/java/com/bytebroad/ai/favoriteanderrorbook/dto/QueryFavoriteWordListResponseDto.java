
/*
@(#) QueryFavoriteWordListResponseDto.java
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
 * 查询用户的收藏列表响应参数
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查询用户的收藏列表响应参数")
public class QueryFavoriteWordListResponseDto {
    /**
     * 收藏总条数
     */
    @ApiModelProperty(value = "收藏总条数")
    private Long totalRecords;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数")
    private Integer totalPages;
    /**
     * 收藏列表
     */
    @ApiModelProperty(value = "收藏列表")
    private List<FavoriteWordInfoDto> favoriteWordList;
}
		
