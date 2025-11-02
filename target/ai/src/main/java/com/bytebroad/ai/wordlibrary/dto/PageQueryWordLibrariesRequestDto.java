
/*
@(#) PageQueryWordLibrariesRequestDto.java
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
 * 分页查询词库列表请求参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "分页查询词库列表请求参数")
public class PageQueryWordLibrariesRequestDto {
    /**
     * 当前页码 <<必填 最小值:1 默认:1 >>
     */
    @ApiModelProperty(value = "当前页码", required = true, example = "1")
    @Builder.Default
    private Integer currentPage = 1;
    /**
     * 每页数量 <<必填 最小值:1 默认:10 >>
     */
    @ApiModelProperty(value = "每页数量", required = true, example = "10")
    @Builder.Default
    private Integer pageSize = 10;
    /**
     * 词库名称 <<非必填 最大长度:100 >>
     */
    @ApiModelProperty(value = "词库名称", example = "英语四级词汇")
    private String libraryName;

    /**
     * 用户ID <<非必填>>
     */
    @ApiModelProperty(value = "用户ID", example = "u001", notes = "用于过滤只显示自己上传的自定义词库")
    private String userId;
}
		
