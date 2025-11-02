package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@ApiModel(description = "根据用户ID查询站内信请求DTO")
public class QueryStationLettersRequestDto {

    @ApiModelProperty(value = "用户ID", required = true, example = "12345678-xxxx-xxxx-xxxx-1234567890ab")
    @NotBlank(message = "用户ID不能为空")
    @Size(max = 36, message = "用户ID长度不能超过36位")
    private String userId;

    @ApiModelProperty(value = "当前页码", example = "1")
    private Integer currentPage = 1;

    @ApiModelProperty(value = "每页数量", example = "10")
    private Integer pageSize = 10;

    @ApiModelProperty(value = "是否查询已读（0-未读，1-已读，null-全部）", example = "null")
    private Long readStatus;
}