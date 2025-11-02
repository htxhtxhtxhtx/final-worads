package com.bytebroad.ai.learningreminder.dto;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 批量删除站内信请求DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "批量删除站内信的请求DTO")
public class DeleteStationLettersRequestDto {
    @NotBlank(message = "用户ID不能为空")
    private String userId;
    
    @NotEmpty(message = "至少选择一条站内信")
    private List<String> stationLetterIds; // 站内信ID列表
}