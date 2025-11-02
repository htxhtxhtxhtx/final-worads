package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "批量删除站内信的响应DTO")
public class DeleteStationLettersResponseDto {

    @ApiModelProperty(value = "操作是否成功")
    private boolean success;

    @ApiModelProperty(value = "提示信息")
    private String message;
    @ApiModelProperty(value = "成功删除的数量")
    private int deletedCount;
    @ApiModelProperty(value = "删除失败的数量")
    private int failedCount;  
}
    
