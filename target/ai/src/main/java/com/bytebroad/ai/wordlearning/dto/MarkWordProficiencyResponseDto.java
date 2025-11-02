
/*
@(#) MarkWordProficiencyResponseDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
/**
 * 标记单词掌握度返回参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "标记单词掌握度返回参数")
public class MarkWordProficiencyResponseDto {
    /**
     * 是否标记成功标识
     */
    @ApiModelProperty(value = "是否标记成功标识")
    private Boolean success;
    /**
     * 下次复习时间
     */
    @ApiModelProperty(value = "下次复习时间")
    private Long nextReviewTime;
}
		
