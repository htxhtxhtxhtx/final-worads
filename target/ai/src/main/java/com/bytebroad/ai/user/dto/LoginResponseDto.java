
/*
@(#) LoginResponseDto.java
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
 * 用户登录响应参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "用户登录响应参数")
public class LoginResponseDto {
    /**
     * 是否登录成功标识
     */
    @ApiModelProperty(value = "是否登录成功标识", example = "")
    private Boolean success;
    /**
     * JWT Token
     */
    @ApiModelProperty(value = "JWT Token", example = "")
    private String token;
    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", example = "")
    private String userId;
    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户名", example = "")
    private String username;
        /**
     * 角色
     */
    @ApiModelProperty(value = "角色", example = "")
    private String userRole;
}
		
