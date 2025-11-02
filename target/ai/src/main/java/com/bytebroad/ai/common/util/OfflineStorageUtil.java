package com.bytebroad.ai.common.util;

import com.bytebroad.ai.persistence.entity.ErrorRecord;
import com.bytebroad.ai.persistence.entity.FavoriteRecord;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 离线数据存储工具类
 * 用于本地存储用户操作和数据
 */
@Slf4j
@Component
public class OfflineStorageUtil {
    private final String OFFLINE_DIR = "offline_data/";
    private final String ERROR_RECORD_FILE = "error_records.json";
    private final String FAVORITE_RECORD_FILE = "favorite_records.json";
    private final String SYNC_FLAG_FILE = "sync_flag.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    // 初始化离线存储目录
    @PostConstruct
    public void init() {
        File dir = new File(OFFLINE_DIR);
        if (!dir.exists()) {
            boolean mkdirs = dir.mkdirs();
            if (!mkdirs) {
                log.error("创建离线存储目录失败: {}", OFFLINE_DIR);
            }
        }
    }

    // 保存单条错题记录到本地（自动去重）
    public void saveOfflineErrorRecord(ErrorRecord record) {
        try {
            List<ErrorRecord> records = loadOfflineErrorRecords();
            // 去重处理：如果已存在相同userId和wordId的记录则更新
            boolean updated = false;
            for (int i = 0; i < records.size(); i++) {
                ErrorRecord existing = records.get(i);
                if (existing.getUserId().equals(record.getUserId())
                        && existing.getWordId().equals(record.getWordId())) {
                    records.set(i, record);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                records.add(record);
            }
            saveOfflineErrorRecords(records); // 复用批量保存方法
        } catch (Exception e) {
            log.error("保存离线错题记录失败", e);
        }
    }

    // 批量保存错题记录（覆盖式保存）
    public void saveOfflineErrorRecords(List<ErrorRecord> records) {
        try {
            String json = objectMapper.writeValueAsString(records);
            Files.write(Paths.get(OFFLINE_DIR + ERROR_RECORD_FILE), json.getBytes());
        } catch (Exception e) {
            log.error("批量保存离线错题记录失败", e);
        }
    }

    // 加载本地错题记录
    public List<ErrorRecord> loadOfflineErrorRecords() {
        try {
            File file = new File(OFFLINE_DIR + ERROR_RECORD_FILE);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            String json = new String(Files.readAllBytes(Paths.get(OFFLINE_DIR + ERROR_RECORD_FILE)));
            return objectMapper.readValue(json, new TypeReference<List<ErrorRecord>>() {});
        } catch (Exception e) {
            log.error("加载离线错题记录失败", e);
            return new ArrayList<>();
        }
    }

    // 保存单条收藏记录到本地（自动去重）
    public void saveOfflineFavoriteRecord(FavoriteRecord record) {
        try {
            List<FavoriteRecord> records = loadOfflineFavoriteRecords();
            // 去重处理
            boolean updated = false;
            for (int i = 0; i < records.size(); i++) {
                FavoriteRecord existing = records.get(i);
                if (existing.getUserId().equals(record.getUserId())
                        && existing.getWordId().equals(record.getWordId())) {
                    records.set(i, record);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                records.add(record);
            }
            saveOfflineFavoriteRecords(records); // 复用批量保存方法
        } catch (Exception e) {
            log.error("保存离线收藏记录失败", e);
        }
    }

    // 批量保存收藏记录（覆盖式保存）
    public void saveOfflineFavoriteRecords(List<FavoriteRecord> records) {
        try {
            String json = objectMapper.writeValueAsString(records);
            Files.write(Paths.get(OFFLINE_DIR + FAVORITE_RECORD_FILE), json.getBytes());
        } catch (Exception e) {
            log.error("批量保存离线收藏记录失败", e);
        }
    }

    // 加载本地收藏记录
    public List<FavoriteRecord> loadOfflineFavoriteRecords() {
        try {
            File file = new File(OFFLINE_DIR + FAVORITE_RECORD_FILE);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            String json = new String(Files.readAllBytes(Paths.get(OFFLINE_DIR + FAVORITE_RECORD_FILE)));
            return objectMapper.readValue(json, new TypeReference<List<FavoriteRecord>>() {});
        } catch (Exception e) {
            log.error("加载离线收藏记录失败", e);
            return new ArrayList<>();
        }
    }

    // 标记需要同步的数据
    public void markSyncRequired(String type) {
        try {
            Map<String, Boolean> syncFlags = checkSyncRequired();
            syncFlags.put(type, true);
            String json = objectMapper.writeValueAsString(syncFlags);
            Files.write(Paths.get(OFFLINE_DIR + SYNC_FLAG_FILE), json.getBytes());
        } catch (Exception e) {
            log.error("标记同步状态失败", e);
        }
    }

    // 检查是否有需要同步的数据
    public Map<String, Boolean> checkSyncRequired() {
        try {
            File file = new File(OFFLINE_DIR + SYNC_FLAG_FILE);
            if (!file.exists()) {
                return new HashMap<>();
            }
            String json = new String(Files.readAllBytes(Paths.get(OFFLINE_DIR + SYNC_FLAG_FILE)));
            return objectMapper.readValue(json, new TypeReference<Map<String, Boolean>>() {});
        } catch (Exception e) {
            log.error("检查同步状态失败", e);
            return new HashMap<>();
        }
    }

    // 清除同步标记
    public void clearSyncFlag(String type) {
        try {
            Map<String, Boolean> syncFlags = checkSyncRequired();
            syncFlags.remove(type);
            String json = objectMapper.writeValueAsString(syncFlags);
            Files.write(Paths.get(OFFLINE_DIR + SYNC_FLAG_FILE), json.getBytes());
        } catch (Exception e) {
            log.error("清除同步标记失败", e);
        }
    }

    // 清空本地错题记录
    public void clearOfflineErrorRecords() {
        try {
            Files.write(Paths.get(OFFLINE_DIR + ERROR_RECORD_FILE), "[]".getBytes());
        } catch (IOException e) {
            log.error("清空离线错题记录失败", e);
        }
    }

    // 清空本地收藏记录
    public void clearOfflineFavoriteRecords() {
        try {
            Files.write(Paths.get(OFFLINE_DIR + FAVORITE_RECORD_FILE), "[]".getBytes());
        } catch (IOException e) {
            log.error("清空离线收藏记录失败", e);
        }
    }
}
