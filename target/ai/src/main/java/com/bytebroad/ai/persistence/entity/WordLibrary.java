
/*
@(#) WordLibrary.java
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
 * 词库实体类
 * 对应数据库表: word_library
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("word_library")
public class WordLibrary {
    /**
     * 词库ID
     * 数据库字段: id VARCHAR(36) NOT NULL
     */
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;
    /**
     * 词库名称
     * 数据库字段: name VARCHAR(100) NOT NULL
     */
    @TableField("name")
    private String name;
    /**
     * 词库类型[0-内置词库,1-自定义词库]
     * 数据库字段: type BIGINT NOT NULL
     */
    @TableField("type")
    private Long type;
    /**
     * 单词总数
     * 数据库字段: word_count BIGINT NOT NULL DEFAULT 0
     */
    @TableField("word_count")
    private Long wordCount;
    /**
     * 状态[1-启用，0-禁用]
     * 数据库字段: status BIGINT NOT NULL
     */
    @TableField("status")
    private Long status;
    /**
     * 用户ID
     * 数据库字段: user_id VARCHAR(36)
     */
    @TableField("user_id")
    private String userId;
    /**
     * 创建时间
     * 数据库字段: create_time BIGINT
     */
    @TableField("create_time")
    private Long createTime;
    /**
     * 更新时间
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
        
