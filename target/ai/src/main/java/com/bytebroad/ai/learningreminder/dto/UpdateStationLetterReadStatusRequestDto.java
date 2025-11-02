package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@ApiModel(description = "标记站内信为已读的请求DTO")
public class UpdateStationLetterReadStatusRequestDto {

    @ApiModelProperty(value = "用户ID", required = true, example = "12345678-xxxx-xxxx-xxxx-1234567890ab")
    @NotBlank(message = "用户ID不能为空")
    @Size(max = 36, message = "用户ID长度不能超过36位")
    private String userId;

    @ApiModelProperty(value = "站内信ID", required = true, example = "sl_123456")
    @NotBlank(message = "站内信ID不能为空")
    @Size(max = 36, message = "站内信ID长度不能超过36位")
    private String stationLetterId;
}