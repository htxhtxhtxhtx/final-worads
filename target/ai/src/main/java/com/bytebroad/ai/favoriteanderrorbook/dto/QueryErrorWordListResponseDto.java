
/*
@(#) QueryErrorWordListResponseDto.java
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
 * 查询用户的错题列表响应参数
 *
 * @author lism
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查询用户的错题列表响应参数")
public class QueryErrorWordListResponseDto {
    /**
     * 错题总条数
     */
    @ApiModelProperty(value = "错题总条数")
    private Long totalRecords;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数")
    private Integer totalPages;
    /**
     * 错题列表
     */
    @ApiModelProperty(value = "错题列表")
    private List<ErrorWordInfoDto> errorWordList;
}
		
