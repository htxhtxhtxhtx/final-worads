
/*
@(#) SwitchUserCurrentLibraryResponseDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 切换用户当前学习词库返回参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "切换用户当前学习词库返回参数")
public class SwitchUserCurrentLibraryResponseDto {
    /**
     * 是否切换成功标识
     */
    @ApiModelProperty(value = "是否切换成功标识")
    private Boolean success;
    @ApiModelProperty(value = "返回信息")
    private String message;
}
		
