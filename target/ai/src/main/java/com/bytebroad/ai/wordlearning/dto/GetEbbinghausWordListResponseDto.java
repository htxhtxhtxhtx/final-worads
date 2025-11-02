
/*
@(#) GetEbbinghausWordListResponseDto.java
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
 * 获取艾宾浩斯单词学习列表返回参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "获取艾宾浩斯单词学习列表返回参数")
public class GetEbbinghausWordListResponseDto {



    /**
     * 命中总条数
     */
    @ApiModelProperty(value = "命中总条数")
    private Long totalHits;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数")
    private Integer totalPages;
    /**
     * 单词学习列表
     */
    @ApiModelProperty(value = "单词学习列表")
    private List<WordInfoDto> wordList;

}
		
