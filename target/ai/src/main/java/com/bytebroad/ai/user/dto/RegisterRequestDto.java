
/*
@(#) RegisterRequestDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.user.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 用户注册请求参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "用户注册请求参数")
public class RegisterRequestDto {
    /**
     * 邮箱
     */
    @ApiModelProperty(value = "邮箱", required = true, example = "")
    private String email;
    /**
     * 密码
     */
    @ApiModelProperty(value = "密码", required = true, example = "")
    private String password;
}
		
