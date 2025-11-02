
/*
@(#) LearningRecord.java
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
 * 学习记录实体类
 * 对应数据库表: learning_record
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("learning_record")
public class LearningRecord {
    /**
     * 记录ID
     * 数据库字段: record_id
     */
    @TableId(value = "record_id", type = IdType.ASSIGN_UUID)
    private String recordId;
    /**
     * 用户ID
     * 数据库字段: user_id
     */
    @TableField("user_id")
    private String userId;
    /**
     * 单词ID
     * 数据库字段: word_id
     */
    @TableField("word_id")
    private String wordId;
    /**
     * 掌握度[1-不认识、3-模糊、5-认识]
     * 数据库字段: proficiency
     */
    @TableField("proficiency")
    private Long proficiency;
    /**
     * 学习时间
     * 数据库字段: study_time
     */
    @TableField("study_time")
    private Long studyTime;
    /**
     * 下次复习时间
     * 数据库字段: next_review_time
     */
    @TableField("next_review_time")
    private Long nextReviewTime;
    /**
     * 创建时间
     * 数据库字段: create_time
     */
    @TableField("create_time")
    private Long createTime;
    /**
     * 修改时间
     * 数据库字段: update_time
     */
    @TableField("update_time")
    private Long updateTime;
    /**
     * 逻辑删除标识[N-未删除, Y-已删除]
     * 数据库字段: delete_flag
     */
    @TableField("delete_flag")
    private String deleteFlag;
}
        
