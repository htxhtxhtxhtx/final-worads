package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "站内信详情DTO")
    public class StationLetterInfoDto {

        @ApiModelProperty(value = "站内信ID" ,example="")
        @Builder.Default
        private String stationLetterId="";

        @ApiModelProperty(value = "标题", example="")
        @Builder.Default
        private String title="";

        @ApiModelProperty(value = "内容", example="")
        @Builder.Default
        private String content="";

        @ApiModelProperty(value = "跳转链接" ,example="")
        @Builder.Default
        private String jumpLink="";

        @ApiModelProperty(value = "阅读状态（0-未读，1-已读）",example="")
        @Builder.Default
        private Long readStatus=0L;

        @ApiModelProperty(value = "创建时间（时间戳）" ,example="")
        @Builder.Default
        private Long createTime=0L;
    }