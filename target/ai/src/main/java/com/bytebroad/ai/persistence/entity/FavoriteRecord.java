
/*
@(#) FavoriteRecord.java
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
 * 收藏记录实体类
 * 对应数据库表: favorite_record
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 1.0.0-SNAPSHOT
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("favorite_record")
public class FavoriteRecord {
    /**
     * 收藏ID
     * 数据库字段: favorite_id
     */
    @TableId(value = "favorite_id", type = IdType.ASSIGN_UUID)
    private String favoriteId;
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
     * 收藏时间
     * 数据库字段: favorite_time
     */
    @TableField("favorite_time")
    private Long favoriteTime;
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
        
