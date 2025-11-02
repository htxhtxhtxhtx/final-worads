
-- @(#) schema.sql
-- @author lism(lism@bytebroad.com)
-- @version 1.0.0-SNAPSHOT
-- @copyrigt 润建股份有限公司
-- @factory 000厂
CREATE TABLE user (
    id VARCHAR(36) NOT NULL COMMENT '用户 ID',
    username VARCHAR(50) COMMENT '用户名',
    account VARCHAR(20) COMMENT '账号',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    email VARCHAR(100) NOT NULL COMMENT '邮箱',
    avatar_url VARCHAR(255) COMMENT '头像 URL',
    current_thesaurus_id VARCHAR(36) COMMENT '当前词库 ID',
    daily_new_word_goal VARCHAR(36) COMMENT '每日新词目标',
    learning_reminder_switch BIGINT DEFAULT 0 COMMENT '学习提醒开关',
    reminder_time VARCHAR(20) COMMENT '提醒时间',
    reminder_method VARCHAR(20) COMMENT '提醒方式',
    creator VARCHAR(32) COMMENT '创建人',
    create_time BIGINT COMMENT '创建时间',
    modifier VARCHAR(32) COMMENT '修改人',
    update_time BIGINT COMMENT '修改时间',
    delete_flag VARCHAR(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
    user_role VARCHAR(8) DEFAULT '0' COMMENT '角色[0-普通用户, 1-管理员]',
    PRIMARY KEY (id)
) COMMENT='用户表';
        
CREATE TABLE word_library (
    id VARCHAR(36) NOT NULL COMMENT '词库ID',
    name VARCHAR(100) NOT NULL COMMENT '词库名称',
    type BIGINT NOT NULL COMMENT '词库类型[0-内置词库、1-自定义词库]',
    user_id VARCHAR(32) NULL COMMENT '所属用户ID',
    word_count INT NOT NULL DEFAULT 0 COMMENT '单词总数',
    status INT NOT NULL COMMENT '状态[0-停用、1-启用]',
    create_time BIGINT NOT NULL COMMENT '创建时间',
    update_time BIGINT NOT NULL COMMENT '更新时间',
    delete_flag VARCHAR(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
    PRIMARY KEY (id)
);
-- 单词表
CREATE TABLE word (
    id VARCHAR(36) NOT NULL COMMENT '单词ID',
    library_id BIGINT NOT NULL COMMENT '所属词库ID',
    text VARCHAR(50) NOT NULL COMMENT '单词文本',
    phonetic VARCHAR(100) NULL COMMENT '音标',
    part_of_speech VARCHAR(20) NULL COMMENT '词性',
    definition TEXT NOT NULL COMMENT '释义',
    example TEXT NULL COMMENT '例句',
    pronunciation_url VARCHAR(255) NULL COMMENT '发音URL',
    custom_flag BIGINT NOT NULL DEFAULT 0 COMMENT '是否自定义[0-内置、1-用户导入]',
    create_time BIGINT NOT NULL COMMENT '创建时间',
    update_time BIGINT COMMENT '修改时间',
    delete_flag VARCHAR(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
    PRIMARY KEY (id)
);

DROP TABLE IF EXISTS `learning_record`;
CREATE TABLE `learning_record` (
  `record_id` varchar(36) NOT NULL COMMENT '记录ID',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `word_id` varchar(36) NOT NULL COMMENT '单词ID',
  `proficiency` bigint NOT NULL COMMENT '掌握度[1-不认识、3-模糊、5-认识]',
  `study_time` bigint NOT NULL COMMENT '学习时间',
  `next_review_time` bigint NOT NULL COMMENT '下次复习时间',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_time` bigint DEFAULT NULL COMMENT '修改时间',
  `delete_flag` varchar(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
  PRIMARY KEY (`record_id`)
) COMMENT='学习记录表';
-- ----------------------------
-- Table structure for favorite_record
-- ----------------------------
DROP TABLE IF EXISTS `favorite_record`;
CREATE TABLE `favorite_record` (
  `favorite_id` varchar(36) NOT NULL COMMENT '收藏ID',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `word_id` varchar(36) NOT NULL COMMENT '单词ID',
  `favorite_time` bigint NOT NULL COMMENT '收藏时间',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_time` bigint DEFAULT NULL COMMENT '修改时间',
  `delete_flag` varchar(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
  PRIMARY KEY (`favorite_id`)
) COMMENT='收藏记录表';
-- ----------------------------
-- Table structure for error_record
-- ----------------------------
DROP TABLE IF EXISTS `error_record`;
CREATE TABLE `error_record` (
  `error_id` varchar(36) NOT NULL COMMENT '错题ID',
  `user_id` varchar(36) NOT NULL COMMENT '用户ID',
  `word_id` varchar(36) NOT NULL COMMENT '单词ID',
  `error_count` int NOT NULL COMMENT '错误次数',
  `last_error_time` bigint NOT NULL COMMENT '最近错误时间',
  `next_review_time` bigint DEFAULT NULL COMMENT '下次复习时间',
  `create_time` bigint DEFAULT NULL COMMENT '创建时间',
  `update_time` bigint DEFAULT NULL COMMENT '修改时间',
  `delete_flag` varchar(8) DEFAULT 'N' COMMENT '逻辑删除标识[N-未删除, Y-已删除]',
  PRIMARY KEY (`error_id`)
) COMMENT='错题记录表';

