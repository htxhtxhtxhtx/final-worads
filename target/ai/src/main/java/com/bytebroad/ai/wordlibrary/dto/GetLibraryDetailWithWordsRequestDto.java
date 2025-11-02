
/*
@(#) GetLibraryDetailWithWordsRequestDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 查看词库详情（含单词列表）请求参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查看词库详情（含单词列表）请求参数")
public class GetLibraryDetailWithWordsRequestDto {
    /**
     * 词库ID <<必填 长度:36 >>
     */
    @ApiModelProperty(value = "词库ID", required = true)
    private String libraryId;
    /**
     * 当前页码 <<必填 最小值:1 默认:1 >>
     */
    @ApiModelProperty(value = "当前页码", required = true, example = "1")
    @Builder.Default
    private Integer currentPage = 1;
    /**
     * 每页数量 <<必填 最小值:1 默认:20 >>
     */
    @ApiModelProperty(value = "每页数量", required = true, example = "20")
    @Builder.Default
    private Integer pageSize = 20;
    /**
     * 单词关键词 <<非必填 最大长度:50 >>
     */
    @ApiModelProperty(value = "单词关键词")
    private String keyword;
}
		
