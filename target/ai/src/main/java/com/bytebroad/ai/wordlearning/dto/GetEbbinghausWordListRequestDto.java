
/*
@(#) GetEbbinghausWordListRequestDto.java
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
 * 获取艾宾浩斯单词学习列表请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "获取艾宾浩斯单词学习列表请求参数")
public class GetEbbinghausWordListRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, notes = "长度:36")
    @Builder.Default
    private String userId = "";
    /**
     * 词库ID
     */
    @ApiModelProperty(value = "词库ID", required = true, notes = "长度:36")
    @Builder.Default
    private String wordBankId = "";
    /**
     * 每页数量
     */
    @ApiModelProperty(value = "每页数量", required = true, notes = "最小值:1 默认:10")
    @Builder.Default
    private Integer pageSize = 10;
    /**
     * 当前页码
     */
    @ApiModelProperty(value = "当前页码", required = true, notes = "最小值:1 默认:1")
    @Builder.Default
    private Integer currentPage = 1;
}
		
