
/*
@(#) Word.java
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
 * 单词实体类
 * 对应数据库表: word
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("word")
public class Word {
    /**
     * 单词ID
     * 数据库字段: id VARCHAR(36) NOT NULL
     */
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;
    /**
     * 所属词库ID
     * 数据库字段: library_id BIGINT NOT NULL
     */
    @TableField("library_id")
    private String libraryId;
    /**
     * 单词文本
     * 数据库字段: text VARCHAR(50) NOT NULL
     */
    @TableField("text")
    private String text;
    /**
     * 音标
     * 数据库字段: phonetic VARCHAR(100)
     */
    @TableField("phonetic")
    private String phonetic;
    /**
     * 词性
     * 数据库字段: part_of_speech VARCHAR(20)
     */
    @TableField("part_of_speech")
    private String partOfSpeech;
    /**
     * 释义
     * 数据库字段: definition TEXT NOT NULL
     */
    @TableField("definition")
    private String definition;
    /**
     * 例句
     * 数据库字段: example TEXT
     */
    @TableField("example")
    private String example;
    /**
     * 发音URL
     * 数据库字段: pronunciation_url VARCHAR(255)
     */
    @TableField("pronunciation_url")
    private String pronunciationUrl;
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

    /** ✅ 新增字段  */
    @TableField("custom_flag")
    private Long customFlag;
}
        
