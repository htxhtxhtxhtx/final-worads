package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
@ApiModel(description = "根据用户ID查询站内信响应DTO")
public class QueryStationLettersResponseDto {

    @ApiModelProperty(value = "总记录数")
    private Long totalRecords;

    @ApiModelProperty(value = "总页数")
    private Integer totalPages;

    @ApiModelProperty(value = "站内信列表")
    private List<StationLetterInfoDto> stationLetterList;
}