
/*
@(#) GetWrongWordListRequestDto.java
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
 * 查看错题列表请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查看错题列表请求参数")
public class GetWrongWordListRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, notes = "长度:36")
    @Builder.Default
    private String userId = "";
    /**
     * 每页数量
     */
    @ApiModelProperty(value = "每页数量", required = true, notes = "最小值:1 默认:20")
    @Builder.Default
    private Integer pageSize = 20;
    /**
     * 当前页码
     */
    @ApiModelProperty(value = "当前页码", required = true, notes = "最小值:1 默认:1")
    @Builder.Default
    private Integer currentPage = 1;
}
		
