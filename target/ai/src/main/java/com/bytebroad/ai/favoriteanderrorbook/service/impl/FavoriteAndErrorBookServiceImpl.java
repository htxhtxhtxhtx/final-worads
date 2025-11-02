package com.bytebroad.ai.favoriteanderrorbook.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bytebroad.ai.favoriteanderrorbook.dto.AddErrorWordRequestDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.AddErrorWordResponseDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.DeleteErrorWordsRequestDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.DeleteErrorWordsResponseDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.QueryErrorWordListRequestDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.QueryErrorWordListResponseDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.QueryFavoriteWordListRequestDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.QueryFavoriteWordListResponseDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.ErrorWordInfoDto;
import com.bytebroad.ai.favoriteanderrorbook.dto.FavoriteWordInfoDto;
import com.bytebroad.ai.favoriteanderrorbook.service.FavoriteAndErrorBookService;
import com.bytebroad.ai.persistence.entity.ErrorRecord;
import com.bytebroad.ai.persistence.entity.FavoriteRecord;
import com.bytebroad.ai.persistence.entity.Word;
import com.bytebroad.ai.persistence.mapper.ErrorRecordMapper;
import com.bytebroad.ai.persistence.mapper.FavoriteRecordMapper;
import com.bytebroad.ai.persistence.mapper.WordMapper;
import com.bytebroad.ai.common.util.OfflineStorageUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


/**
 * 收藏本和错题本服务实现类
 *
 * @author lism
 * @version 1.0.0
 */
@Slf4j
@Service
public class FavoriteAndErrorBookServiceImpl implements FavoriteAndErrorBookService {
    @Autowired
    private ErrorRecordMapper errorRecordMapper;
    @Autowired
    private FavoriteRecordMapper favoriteRecordMapper;
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private OfflineStorageUtil offlineStorageUtil;

    // 新增网络状态判断方法
    private boolean isOnline() {
        try {
            // 检查网络连接状态，通过访问百度判断
            InetAddress address = InetAddress.getByName("www.baidu.com");
            return address.isReachable(3000); // 3秒超时
        } catch (Exception e) {
            log.warn("检测网络连接失败，判定为离线状态", e);
            return false;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public QueryErrorWordListResponseDto queryErrorWordList(QueryErrorWordListRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getPageSize() == null || request.getPageSize() <= 0) {
            throw new IllegalArgumentException("每页数量必须为正整数");
        }
        if (request.getCurrentPage() == null || request.getCurrentPage() <= 0) {
            throw new IllegalArgumentException("当前页码必须为正整数");
        }

        if (isOnline()) {
            // 在线状态 - 从数据库查询
            // 构造分页对象
            IPage<ErrorRecord> page = new Page<>(request.getCurrentPage(), request.getPageSize());
            // 构造查询条件
            QueryWrapper<ErrorRecord> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", request.getUserId());
            queryWrapper.eq("delete_flag", "N");
            queryWrapper.orderByAsc("next_review_time"); // 按下次复习时间升序
            queryWrapper.orderByDesc("last_error_time"); // 按最近错误时间倒序
            // 分页查询错题记录
            IPage<ErrorRecord> errorRecordPage = errorRecordMapper.selectPage(page, queryWrapper);
            // 封装错题列表
            List<ErrorWordInfoDto> errorWordList = new ArrayList<>();
            List<ErrorRecord> errorRecords = errorRecordPage.getRecords();

            for (ErrorRecord errorRecord : errorRecords) {
                Word word = wordMapper.selectById(errorRecord.getWordId());
                if (word != null) {
                    ErrorWordInfoDto errorWordInfoDto = ErrorWordInfoDto.builder()
                            .wordId(word.getId())
                            .wordText(word.getText())
                            .phoneticSymbol(word.getPhonetic())
                            .partOfSpeech(word.getPartOfSpeech())
                            .meaning(word.getDefinition())
                            .errorCount((long) errorRecord.getErrorCount())
                            .lastErrorTime(errorRecord.getLastErrorTime())
                            .nextReviewTime(errorRecord.getNextReviewTime())
                            .build();
                    errorWordList.add(errorWordInfoDto);
                }
            }
            // 封装返回结果
            return QueryErrorWordListResponseDto.builder()
                    .totalRecords(errorRecordPage.getTotal())
                    .totalPages((int) errorRecordPage.getPages())
                    .errorWordList(errorWordList)
                    .build();
        } else {
            // 离线状态 - 从本地存储查询
            List<ErrorRecord> offlineRecords = offlineStorageUtil.loadOfflineErrorRecords();
            // 过滤当前用户的记录
            List<ErrorRecord> userRecords = offlineRecords.stream()
                    .filter(record -> request.getUserId().equals(record.getUserId())
                            && "N".equals(record.getDeleteFlag()))
                    .toList();

            // 分页处理
            int start = (request.getCurrentPage() - 1) * request.getPageSize();
            int end = Math.min(start + request.getPageSize(), userRecords.size());
            List<ErrorRecord> pageRecords = start < userRecords.size() ? userRecords.subList(start, end) : new ArrayList<>();

            // 封装结果
            List<ErrorWordInfoDto> errorWordList = new ArrayList<>();
            for (ErrorRecord errorRecord : pageRecords) {
                // 离线状态下可能没有Word信息，这里简化处理
                ErrorWordInfoDto errorWordInfoDto = ErrorWordInfoDto.builder()
                        .wordId(errorRecord.getWordId())
                        .errorCount((long) errorRecord.getErrorCount())
                        .lastErrorTime(errorRecord.getLastErrorTime())
                        .nextReviewTime(errorRecord.getNextReviewTime())
                        .build();
                errorWordList.add(errorWordInfoDto);
            }

            return QueryErrorWordListResponseDto.builder()
                    .totalRecords((long) userRecords.size())
                    .totalPages((int) Math.ceil((double) userRecords.size() / request.getPageSize()))
                    .errorWordList(errorWordList)
                    .build();
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AddErrorWordResponseDto addErrorWord(AddErrorWordRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordId() == null || request.getWordId().isEmpty()) {
            throw new IllegalArgumentException("单词ID不能为空");
        }

        if (isOnline()) {
            // 在线状态 - 正常数据库操作
            // 检查用户是否已添加该单词到错题记录表
            QueryWrapper<ErrorRecord> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", request.getUserId());
            queryWrapper.eq("word_id", request.getWordId());
            queryWrapper.eq("delete_flag", "N");

            ErrorRecord existingRecord = errorRecordMapper.selectOne(queryWrapper);
            if (existingRecord != null) {
                // 已存在该单词，返回添加失败结果
                return AddErrorWordResponseDto.builder().success(false).build();
            }
            // 插入错题记录表
            ErrorRecord errorRecord = new ErrorRecord();
            errorRecord.setErrorId(UUID.randomUUID().toString());
            errorRecord.setUserId(request.getUserId());
            errorRecord.setWordId(request.getWordId());
            errorRecord.setErrorCount(1); // 初始错误次数为1
            errorRecord.setLastErrorTime(System.currentTimeMillis()); // 设置最近错误时间为当前时间
            errorRecord.setCreateTime(System.currentTimeMillis());
            errorRecord.setUpdateTime(System.currentTimeMillis());
            errorRecord.setDeleteFlag("N");

            int result = errorRecordMapper.insert(errorRecord);
            return AddErrorWordResponseDto.builder().success(result > 0).build();
        } else {
            // 离线状态 - 保存到本地
            ErrorRecord errorRecord = new ErrorRecord();
            errorRecord.setErrorId(UUID.randomUUID().toString());
            errorRecord.setUserId(request.getUserId());
            errorRecord.setWordId(request.getWordId());
            errorRecord.setErrorCount(1);
            errorRecord.setLastErrorTime(System.currentTimeMillis());
            errorRecord.setCreateTime(System.currentTimeMillis());
            errorRecord.setUpdateTime(System.currentTimeMillis());
            errorRecord.setDeleteFlag("N");

            offlineStorageUtil.saveOfflineErrorRecord(errorRecord);
            offlineStorageUtil.markSyncRequired("error_record");
            return AddErrorWordResponseDto.builder()
                    .success(true)
                    .build();
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public DeleteErrorWordsResponseDto deleteErrorWords(DeleteErrorWordsRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordIds() == null || request.getWordIds().isEmpty()) {
            throw new IllegalArgumentException("单词ID列表不能为空");
        }

        if (isOnline()) {
            // 在线状态 - 数据库操作
            for (String wordId : request.getWordIds()) {
                // 检查单词是否存在于错题记录表
                QueryWrapper<ErrorRecord> queryWrapper = new QueryWrapper<>();
                queryWrapper.eq("user_id", request.getUserId());
                queryWrapper.eq("word_id", wordId);
                queryWrapper.eq("delete_flag", "N");

                ErrorRecord existingRecord = errorRecordMapper.selectOne(queryWrapper);
                if (existingRecord == null) {
                    throw new IllegalArgumentException("指定单词不在错题记录中");
                }

                // 逻辑删除
                existingRecord.setDeleteFlag("Y");
                existingRecord.setUpdateTime(System.currentTimeMillis());
                errorRecordMapper.updateById(existingRecord);
            }
            return DeleteErrorWordsResponseDto.builder().success(true).build();
        } else {
            // 离线状态 - 本地存储操作
            List<ErrorRecord> records = offlineStorageUtil.loadOfflineErrorRecords();
            for (String wordId : request.getWordIds()) {
                records.stream()
                        .filter(record -> request.getUserId().equals(record.getUserId())
                                && wordId.equals(record.getWordId())
                                && "N".equals(record.getDeleteFlag()))
                        .findFirst()
                        .ifPresent(record -> {
                            record.setDeleteFlag("Y");
                            record.setUpdateTime(System.currentTimeMillis());
                        });
            }
            // 保存更新后的记录
            // 注意：需要在OfflineStorageUtil中添加批量保存方法
            offlineStorageUtil.saveOfflineErrorRecords(records); // 假设新增此方法
            offlineStorageUtil.markSyncRequired("error_record");
            return DeleteErrorWordsResponseDto.builder()
                    .success(true)
                    .build();
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public QueryFavoriteWordListResponseDto queryFavoriteWordList(QueryFavoriteWordListRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getPageSize() == null || request.getPageSize() <= 0) {
            throw new IllegalArgumentException("每页数量必须为正整数");
        }
        if (request.getCurrentPage() == null || request.getCurrentPage() <= 0) {
            throw new IllegalArgumentException("当前页码必须为正整数");
        }

        if (isOnline()) {
            // 在线状态 - 数据库查询
            IPage<FavoriteRecord> page = new Page<>(request.getCurrentPage(), request.getPageSize());
            QueryWrapper<FavoriteRecord> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", request.getUserId());
            queryWrapper.eq("delete_flag", "N");
            queryWrapper.orderByDesc("favorite_time");

            IPage<FavoriteRecord> favoriteRecordPage = favoriteRecordMapper.selectPage(page, queryWrapper);
            List<FavoriteWordInfoDto> favoriteWordList = new ArrayList<>();

            for (FavoriteRecord favoriteRecord : favoriteRecordPage.getRecords()) {
                Word word = wordMapper.selectById(favoriteRecord.getWordId());
                if (word != null) {
                    FavoriteWordInfoDto favoriteWordInfoDto = FavoriteWordInfoDto.builder()
                            .wordId(word.getId())
                            .wordText(word.getText())
                            .phoneticSymbol(word.getPhonetic())
                            .partOfSpeech(word.getPartOfSpeech())
                            .meaning(word.getDefinition())
                            .favoriteTime(favoriteRecord.getFavoriteTime())
                            .build();
                    favoriteWordList.add(favoriteWordInfoDto);
                }
            }

            return QueryFavoriteWordListResponseDto.builder()
                    .totalRecords(favoriteRecordPage.getTotal())
                    .totalPages((int) favoriteRecordPage.getPages())
                    .favoriteWordList(favoriteWordList)
                    .build();
        } else {
            // 离线状态 - 本地存储查询
            List<FavoriteRecord> offlineRecords = offlineStorageUtil.loadOfflineFavoriteRecords();
            List<FavoriteRecord> userRecords = offlineRecords.stream()
                    .filter(record -> request.getUserId().equals(record.getUserId())
                            && "N".equals(record.getDeleteFlag()))
                    .toList();

            // 分页处理
            int start = (request.getCurrentPage() - 1) * request.getPageSize();
            int end = Math.min(start + request.getPageSize(), userRecords.size());
            List<FavoriteRecord> pageRecords = start < userRecords.size() ? userRecords.subList(start, end) : new ArrayList<>();

            // 封装结果
            List<FavoriteWordInfoDto> favoriteWordList = new ArrayList<>();
            for (FavoriteRecord favoriteRecord : pageRecords) {
                FavoriteWordInfoDto favoriteWordInfoDto = FavoriteWordInfoDto.builder()
                        .wordId(favoriteRecord.getWordId())
                        .favoriteTime(favoriteRecord.getFavoriteTime())
                        .build();
                favoriteWordList.add(favoriteWordInfoDto);
            }

            return QueryFavoriteWordListResponseDto.builder()
                    .totalRecords((long) userRecords.size())
                    .totalPages((int) Math.ceil((double) userRecords.size() / request.getPageSize()))
                    .favoriteWordList(favoriteWordList)
                    .build();
        }
    }
}
