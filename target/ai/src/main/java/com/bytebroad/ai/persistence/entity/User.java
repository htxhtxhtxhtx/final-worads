
// /*
// @(#) User.java
// @author lism(lism@bytebroad.com)
// @version 1.0.0-SNAPSHOT
// @copyrigt 润建股份有限公司
// @factory 000厂
// */
// package com.bytebroad.ai.persistence.entity;
// import com.baomidou.mybatisplus.annotation.*;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// /**
//  * 用户实体类
//  * 对应数据库表: user
//  *
//  * @author lism(lism@bytebroad.com)
//  * @version 1.0.0-SNAPSHOT
//  * @since 1.0.0-SNAPSHOT
//  */
// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// @TableName("user")
// public class User {
//     /**
//      * 用户 ID
//      * 数据库字段: id VARCHAR(36) NOT NULL
//      */
//     @TableId(value = "id", type = IdType.ASSIGN_UUID)
//     private String id;
//     /**
//      * 用户名
//      * 数据库字段: username VARCHAR(50)
//      */
//     @TableField("username")
//     private String username;
//     /**
//      * 账号
//      * 数据库字段: account VARCHAR(20)
//      */
//     @TableField("account")
//     private String account;
//     /**
//      * 密码
//      * 数据库字段: password VARCHAR(100) NOT NULL
//      */
//     @TableField("password")
//     private String password;
//     /**
//      * 邮箱
//      * 数据库字段: email VARCHAR(100) NOT NULL
//      */
//     @TableField("email")
//     private String email;
//     /**
//      * 头像 URL
//      * 数据库字段: avatar_url VARCHAR(255)
//      */
//     @TableField("avatar_url")
//     private String avatarUrl;
//     /**
//      * 当前词库 ID
//      * 数据库字段: current_library_id BIGINT
//      */
//     @TableField("current_library_id")
//     private String currentLibraryId;
//     /**
//      * 每日新词目标
//      * 数据库字段: daily_new_words_goal BIGINT
//      */
//     @TableField("daily_new_words_goal")
//     private Long dailyNewWordsGoal;
//     /**
//      * 学习提醒开关[1 - 启用,0 - 禁用]
//      * 数据库字段: learning_reminder_switch BIGINT NOT NULL
//      */
//     @TableField("learning_reminder_switch")
//     private Long learningReminderSwitch;
//     /**
//      * 提醒时间
//      * 数据库字段: reminder_time BIGINT
//      */
//     @TableField("reminder_time")
//     private Long reminderTime;
//     /**
//      * 提醒方式
//      * 数据库字段: reminder_method VARCHAR(20)
//      */
//     @TableField("reminder_method")
//     private String reminderMethod;
//     /**
//      * 角色[0-普通用户，1-管理员]
//      * 数据库字段: role VARCHAR(8) NOT NULL
//      */
//     @TableField("role")
//     private String role;
//     /**
//      * 创建人
//      * 数据库字段: creator VARCHAR(32)
//      */
//     @TableField("creator")
//     private String creator;
//     /**
//      * 创建时间
//      * 数据库字段: create_time BIGINT
//      */
//     @TableField("create_time")
//     private Long createTime;
//     /**
//      * 修改人
//      * 数据库字段: modifier VARCHAR(32)
//      */
//     @TableField("modifier")
//     private String modifier;
//     /**
//      * 修改时间
//      * 数据库字段: update_time BIGINT
//      */
//     @TableField("update_time")
//     private Long updateTime;
//     /**
//      * 逻辑删除标识[N-未删除, Y-已删除]
//      * 数据库字段: delete_flag VARCHAR(8) DEFAULT 'N'
//      */
//     @TableField("delete_flag")
//     private String deleteFlag;
// }

/*
@(#) User.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyrigt 润建股份有限公司
@factory 000厂
*/
package com.bytebroad.ai.persistence.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户实体类
 * 对应数据库表: user
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("user")
public class User {
    /**
     * 用户 ID
     * 数据库字段: id VARCHAR(36) NOT NULL
     */
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    /**
     * 用户名
     * 数据库字段: username VARCHAR(50)
     */
    @TableField("username")
    private String username;

    /**
     * 账号
     * 数据库字段: account VARCHAR(20)
     */
    @TableField("account")
    private String account;

    /**
     * 密码
     * 数据库字段: password VARCHAR(100) NOT NULL
     */
    @TableField("password")
    private String password;

    /**
     * 邮箱
     * 数据库字段: email VARCHAR(100) NOT NULL
     */
    @TableField("email")
    private String email;

    /**
     * 头像 URL
     * 数据库字段: avatar_url VARCHAR(255)
     */
    @TableField("avatar_url")
    private String avatarUrl;

    /**
     * 当前词库 ID
     * 数据库字段: current_thesaurus_id VARCHAR(36)
     */
    @TableField("current_thesaurus_id") // 修正字段名与数据库一致
    private String currentThesaurusId; // 类型为String（匹配数据库VARCHAR）

    /**
     * 每日新词目标
     * 数据库字段: daily_new_word_goal VARCHAR(36)
     */
    @TableField("daily_new_word_goal") // 修正字段名（去掉复数s，与数据库一致）
    private Integer dailyNewWordGoal; // 类型为String（匹配数据库VARCHAR）

    /**
     * 学习提醒开关[1 - 启用,0 - 禁用]
     * 数据库字段: learning_reminder_switch BIGINT DEFAULT 0
     */
    @TableField("learning_reminder_switch")
    private Integer learningReminderSwitch; // 保持Long类型（匹配数据库BIGINT）

    /**
     * 提醒时间
     * 数据库字段: reminder_time VARCHAR(20)
     */
    @TableField("reminder_time")
    private String reminderTime; // 修正类型为String（匹配数据库VARCHAR）

    /**
     * 提醒方式
     * 数据库字段: reminder_method VARCHAR(20)
     */
    @TableField("reminder_method")
    private String reminderMethod;

    /**
     * 角色[0-普通用户, 1-管理员]
     * 数据库字段: user_role VARCHAR(8) DEFAULT '0'
     */
    @TableField("user_role") // 修正字段名与数据库一致（user_role而非role）
    private String userRole; // 修正属性名与字段名一致

    /**
     * 创建人
     * 数据库字段: creator VARCHAR(32)
     */
    @TableField("creator")
    private String creator;

    /**
     * 创建时间
     * 数据库字段: create_time BIGINT
     */
    @TableField("create_time")
    private Long createTime;

    /**
     * 修改人
     * 数据库字段: modifier VARCHAR(32)
     */
    @TableField("modifier")
    private String modifier;

    /**
     * 修改时间
     * 数据库字段: update_time BIGINT
     */
    @TableField("update_time")
    private Long updateTime;

    /**
     * 逻辑删除标识[N-未删除, Y-已删除]
     * 数据库字段: delete_flag VARCHAR(8) DEFAULT 'N'
     */
    @TableField("delete_flag")
    private String deleteFlag;
}