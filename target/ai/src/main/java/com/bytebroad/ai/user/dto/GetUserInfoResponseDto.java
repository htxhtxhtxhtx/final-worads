
// /*
// @(#) GetUserInfoResponseDto.java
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
//  * 获取用户信息响应参数
//  *
//  * @author lism(lism@bytebroad.com)
//  * @version 1.0.0-SNAPSHOT
//  * @since 1.0.0-SNAPSHOT
//  */
// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @ApiModel(description = "获取用户信息响应参数")
// public class GetUserInfoResponseDto {
//     /**
//      * 用户ID
//      */
//     @ApiModelProperty(value = "用户ID", example = "")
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
//      * 邮箱
//      */
//     @ApiModelProperty(value = "邮箱", example = "")
//     private String email;
//     /**
//      * 头像URL
//      */
//     @ApiModelProperty(value = "头像URL", example = "")
//     private String avatarUrl;
//     /**
//      * 当前词库ID
//      */
//     @ApiModelProperty(value = "当前词库ID", example = "")
//     private Long currentThesaurusId;
//     /**
//      * 每日新词目标
//      */
//     @ApiModelProperty(value = "每日新词目标", example = "")
//     private Long dailyNewWordGoal;
//     /**
//      * 学习提醒开关
//      */
//     @ApiModelProperty(value = "学习提醒开关", example = "")
//     private Long learningReminderSwitch;
//     /**
//      * 提醒时间
//      */
//     @ApiModelProperty(value = "提醒时间", example = "")
//     private Long reminderTime;
//     /**
//      * 提醒方式
//      */
//     @ApiModelProperty(value = "提醒方式", example = "")
//     private String reminderMethod;
// }
		
/*
@(#) GetUserInfoResponseDto.java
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
 * 获取用户信息响应参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "获取用户信息响应参数")
public class GetUserInfoResponseDto {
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
     * 账号
     */
    @ApiModelProperty(value = "账号", example = "")
    private String account;

    /**
     * 邮箱
     */
    @ApiModelProperty(value = "邮箱", example = "")
    private String email;

    /**
     * 头像URL
     */
    @ApiModelProperty(value = "头像URL", example = "")
    private String avatarUrl;

    /**
     * 当前词库ID
     * （与User实体类一致：String类型，匹配数据库VARCHAR(36)）
     */
    @ApiModelProperty(value = "当前词库ID", example = "")
    private String currentThesaurusId;  // 类型由Long改为String

    /**
     * 每日新词目标
     * （与User实体类一致：String类型，匹配数据库VARCHAR(36)）
     */
    @ApiModelProperty(value = "每日新词目标", example = "")
    private Integer dailyNewWordGoal;  // 类型由Long改为String

    /**
     * 学习提醒开关
     * （与User实体类一致：Long类型，匹配数据库BIGINT）
     */
    @ApiModelProperty(value = "学习提醒开关", example = "")
    private Integer learningReminderSwitch;

    /**
     * 提醒时间
     * （与User实体类一致：String类型，匹配数据库VARCHAR(20)）
     */
    @ApiModelProperty(value = "提醒时间", example = "")
    private String reminderTime;  // 类型由Long改为String

    /**
     * 提醒方式
     */
    @ApiModelProperty(value = "提醒方式", example = "")
    private String reminderMethod;
}