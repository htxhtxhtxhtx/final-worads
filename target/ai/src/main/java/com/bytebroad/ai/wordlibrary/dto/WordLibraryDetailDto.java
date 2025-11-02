
/*
@(#) WordLibraryDetailDto.java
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
 * 词库详细信息DTO
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "词库详细信息")
public class WordLibraryDetailDto {
    /**
     * 词库ID
     */
    @ApiModelProperty(value = "词库ID")
    private String libraryId;
    /**
     * 词库名称
     */
    @ApiModelProperty(value = "词库名称")
    private String libraryName;
    /**
     * 词库类型
     */
    @ApiModelProperty(value = "词库类型")
    private Long libraryType;
    /**
     * 单词总数
     */
    @ApiModelProperty(value = "单词总数")
    private Integer wordCount;
    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    private Integer status;
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private Long createTime;
}
		
