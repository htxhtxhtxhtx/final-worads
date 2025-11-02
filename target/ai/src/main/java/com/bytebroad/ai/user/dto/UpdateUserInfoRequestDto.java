
// /*
// @(#) UpdateUserInfoRequestDto.java
// @author lism(lism@bytebroad.com)
// @version 1.0.0-SNAPSHOT
// @copyright 润建股份有限公司
// @代工厂 000厂
// */
// package com.bytebroad.ai.user.dto;
// import io.swagger.annotations.ApiModel;
// import io.swagger.annotations.ApiModelProperty;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// /**
//  * 更新用户信息请求参数
//  *
//  * @author lism(lism@bytebroad.com)
//  * @version 1.0.0-SNAPSHOT
//  * @since 1.0.0-SNAPSHOT
//  */
// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @ApiModel(description = "更新用户信息请求参数")
// public class UpdateUserInfoRequestDto {
//     /**
//      * 用户ID
//      */
//     @ApiModelProperty(value = "用户ID", required = true, example = "")
//     private String userId;
//     /**
//      * 用户名
//      */
//     @ApiModelProperty(value = "用户名", example = "")
//     private String username;
//     /**
//      * 账号
//      */
//     @ApiModelProperty(value = "账号", example = "")
//     private String account;
//     /**
//      * 密码
//      */
//     @ApiModelProperty(value = "密码", example = "")
//     private String password;
//     /**
//      * 头像URL
//      */
//     @ApiModelProperty(value = "头像URL", example = "")
//     private String avatarUrl;
//     /**
//      * 当前词库ID
//      */
//     @ApiModelProperty(value = "当前词库ID", example = "")
//     private String currentThesaurusId;
//     /**
//      * 每日新词目标
//      */
//     @ApiModelProperty(value = "每日新词目标", example = "")
//     private Integer dailyNewWordGoal;
//     /**
//      * 学习提醒开关
//      */
//     @ApiModelProperty(value = "学习提醒开关", example = "")
//     private Integer learningReminderSwitch;
//     /**
//      * 提醒时间
//      */
//     @ApiModelProperty(value = "提醒时间", example = "")
//     private String reminderTime;
//     /**
//      * 提醒方式
//      */
//     @ApiModelProperty(value = "提醒方式", example = "")
//     private String reminderMethod;
// }
		
/*
@(#) UpdateUserInfoRequestDto.java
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
 * 更新用户信息请求参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "更新用户信息请求参数")
public class UpdateUserInfoRequestDto {
    @ApiModelProperty(value = "用户ID", required = true)
    private String userId;
    @ApiModelProperty(value = "用户名")
    private String username;
    @ApiModelProperty(value = "账号")
    private String account;
    @ApiModelProperty(value = "密码")
    private String password;
    @ApiModelProperty(value = "头像URL")
    private String avatarUrl;
    @ApiModelProperty(value = "当前词库ID")
    private String currentThesaurusId;
    @ApiModelProperty(value = "每日新词目标")
    private Integer dailyNewWordGoal;      // ✅ 改回 Integer
    @ApiModelProperty(value = "学习提醒开关[1-启用,0-禁用]")
    private Integer learningReminderSwitch; // ✅ 改回 Integer
    @ApiModelProperty(value = "提醒时间")
    private String reminderTime;
    @ApiModelProperty(value = "提醒方式")
    private String reminderMethod;

}