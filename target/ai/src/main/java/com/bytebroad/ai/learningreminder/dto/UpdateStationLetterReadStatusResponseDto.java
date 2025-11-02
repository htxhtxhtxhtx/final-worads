package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@ApiModel(description = "标记站内信为已读的响应DTO")
public class UpdateStationLetterReadStatusResponseDto {

    @ApiModelProperty(value = "操作是否成功")
    private boolean success;

    @ApiModelProperty(value = "提示信息")
    private String message;
}