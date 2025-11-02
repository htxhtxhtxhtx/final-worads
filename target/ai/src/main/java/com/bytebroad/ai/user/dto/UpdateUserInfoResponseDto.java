
/*
@(#) UpdateUserInfoResponseDto.java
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
 * 更新用户信息响应参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "更新用户信息响应参数")
public class UpdateUserInfoResponseDto {
    /**
     * 是否修改成功标识
     */
    @ApiModelProperty(value = "是否修改成功标识", example = "")
    private Boolean success;

    @ApiModelProperty(value = "头像URL")
    private String avatarUrl;  // ✅ 新增返回字段
}
		
