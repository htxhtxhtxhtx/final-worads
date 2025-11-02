
/*
@(#) SwitchUserCurrentLibraryRequestDto.java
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
 * 切换用户当前学习词库请求参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "切换用户当前学习词库请求参数")
public class SwitchUserCurrentLibraryRequestDto {
    /**
     * 词库ID <<必填 长度:36 >>
     */
    @ApiModelProperty(value = "词库ID", required = true)
    private String libraryId;
    /**
     * 用户ID <<必填 长度:36 >>
     */
    @ApiModelProperty(value = "用户ID", required = true)
    private String userId;
}
		
