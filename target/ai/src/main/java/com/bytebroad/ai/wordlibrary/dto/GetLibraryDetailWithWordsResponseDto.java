
/*
@(#) GetLibraryDetailWithWordsResponseDto.java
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
import java.util.List;
/**
 * 查看词库详情（含单词列表）返回参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "查看词库详情（含单词列表）返回参数")
public class GetLibraryDetailWithWordsResponseDto {
    /**
     * 词库基础信息
     */
    @ApiModelProperty(value = "词库基础信息")
    private WordLibraryDetailDto libraryInfo;
    /**
     * 命中总条数
     */
    @ApiModelProperty(value = "命中总条数")
    private Long total;
    /**
     * 总页数
     */
    @ApiModelProperty(value = "总页数")
    private Integer totalPages;
    /**
     * 单词列表
     */
    @ApiModelProperty(value = "单词列表")
    private List<WordInfoDto> words;
}
		
