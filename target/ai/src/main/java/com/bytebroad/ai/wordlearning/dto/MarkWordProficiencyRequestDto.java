
/*
@(#) MarkWordProficiencyRequestDto.java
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
 * 标记单词掌握度请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "标记单词掌握度请求参数")
public class MarkWordProficiencyRequestDto {
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, notes = "长度:36")
    @Builder.Default
    private String userId = "";
    /**
     * 单词ID
     */
    @ApiModelProperty(value = "单词ID", required = true, notes = "长度:36")
    @Builder.Default
    private String wordId = "";
    /**
     * 掌握度
     */
    @ApiModelProperty(value = "掌握度", required = true, notes = "枚举值:1(不认识),3(模糊),5(认识)")
    private Long proficiency;
}
		
