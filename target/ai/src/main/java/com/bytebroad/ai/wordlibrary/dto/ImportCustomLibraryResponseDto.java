package com.bytebroad.ai.wordlibrary.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "导入自定义词库响应参数")
public class ImportCustomLibraryResponseDto {

    @ApiModelProperty(value = "导入结果标识")
    private Boolean success;

    @ApiModelProperty(value = "新建的词库ID")
    private String libraryId;

    @ApiModelProperty(value = "导入的词库名称")
    private String libraryName;   // 👈 新增字段

    @ApiModelProperty(value = "导入的单词数量")
    private Integer wordCount;

    @ApiModelProperty(value = "提示信息")
    private String msg;
}