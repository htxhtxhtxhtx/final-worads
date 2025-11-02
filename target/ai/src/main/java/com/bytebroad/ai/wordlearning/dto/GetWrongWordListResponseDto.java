
/*
@(#) GetWrongWordListResponseDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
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
public class GetWrongWordListResponseDto {
    /**
     * 错题总条数
     */
    @ApiModelProperty(value = "错题总条数")
    private Long totalWrongWords;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数")
    private Integer totalPages;
    /**
     * 错题列表
     */
    @ApiModelProperty(value = "错题列表")
    private List<WrongWordInfoDto> wrongWordList;
}
		
