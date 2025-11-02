
/*
@(#) ViewErrorListResponseDto.java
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
import java.util.List;
/**
 * 查看错题列表返回参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查看错题列表返回参数")
public class ViewErrorListResponseDto {
    /**
     * 错题总条数
     */
    @ApiModelProperty(value = "错题总条数", example = "")
    @Builder.Default
    private Long totalRecords = 0L;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数", example = "")
    @Builder.Default
    private Integer totalPages = 0;
    /**
     * 错题列表
     */
    @ApiModelProperty(value = "错题列表", example = "")
    @Builder.Default
    private List<ErrorWordInfoDto> errorList = null;
}
		
