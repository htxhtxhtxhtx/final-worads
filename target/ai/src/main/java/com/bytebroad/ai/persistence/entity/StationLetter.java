
/*
@(#) StationLetter.java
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
 * 站内信实体类
 * 对应数据库表: station_letter
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @since 2024
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("station_letter")
public class StationLetter {
    /**
     * 站内信ID
     * 字段长度: 36
     * 非空
     */
    @TableId(value = "station_letter_id", type = IdType.ASSIGN_UUID)
    private String stationLetterId;
    /**
     * 用户ID
     * 字段长度: 36
     * 非空
     */
    @TableField("user_id")
    private String userId;
    /**
     * 标题
     * 字段长度: 50
     * 非空
     */
    @TableField("title")
    private String title;
    /**
     * 内容
     * 字段长度: 500
     * 非空
     */
    @TableField("content")
    private String content;
    /**
     * 跳转链接
     * 字段长度: 255
     * 非空
     */
    @TableField("jump_link")
    private String jumpLink;
    /**
     * 已读状态
     * 非空
     */
    @TableField("read_status")
    private Long readStatus;
    /**
     * 创建时间
     * 非空
     */
    @TableField("create_time")
    private Long createTime;
    /**
     * 修改时间
     * 可空
     */
    @TableField("update_time")
    private Long updateTime;
    /**
     * 逻辑删除标识[N-未删除, Y-已删除]
     * 字段长度: 8
     * 默认'N'
     */
    @TableField("delete_flag")
    private String deleteFlag;
}
        
