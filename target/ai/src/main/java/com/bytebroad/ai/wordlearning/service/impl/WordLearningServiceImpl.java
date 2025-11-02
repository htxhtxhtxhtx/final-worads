
/*
@(#) WordLearningServiceImpl.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bytebroad.ai.persistence.entity.*;
import com.bytebroad.ai.persistence.mapper.*;
import com.bytebroad.ai.wordlearning.dto.*;
import com.bytebroad.ai.wordlearning.service.WordLearningService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 背单词学习服务实现类
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Slf4j
@Service
public class WordLearningServiceImpl implements WordLearningService {
    @Autowired
    private LearningRecordMapper learningRecordMapper;
    
    @Autowired
    private FavoriteRecordMapper favoriteRecordMapper;
    
    @Autowired
    private ErrorRecordMapper errorRecordMapper;
    
    @Autowired
    private WordMapper wordMapper;
    
    @Autowired
    private UserMapper userMapper;
    /**
     * 获取艾宾浩斯单词学习列表
     *
     * @param request 获取艾宾浩斯单词学习列表请求参数
     * @return 获取艾宾浩斯单词学习列表响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public GetEbbinghausWordListResponseDto getEbbinghausWordList(GetEbbinghausWordListRequestDto request) {
        // 1. 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordBankId() == null || request.getWordBankId().isEmpty()) {
            throw new IllegalArgumentException("词库ID不能为空");
        }
        int pageSize = request.getPageSize() == null || request.getPageSize() < 1 ? 10 : request.getPageSize();
        int currentPage = request.getCurrentPage() == null || request.getCurrentPage() < 1 ? 1 : request.getCurrentPage();

        GetEbbinghausWordListResponseDto response = new GetEbbinghausWordListResponseDto();
        long currentTime = System.currentTimeMillis();

        // 2. 查询已掌握单词（掌握度≥5视为已掌握，可根据业务调整阈值）
        List<String> masteredWordIds = getMasteredWordIds(request.getUserId());

        // 3. 查询需复习的单词（排除已掌握单词）
        List<LearningRecord> reviewRecords = getReviewRecords(request.getUserId(), currentTime, masteredWordIds);
        List<String> reviewWordIds = reviewRecords.stream()
                .map(LearningRecord::getWordId)
                .collect(Collectors.toList());

        // 4. 计算需要补充的新单词数量（总需求 = pageSize - 复习单词数）
        int needNewWords = Math.max(0, pageSize - reviewRecords.size());
        List<Word> newWords = new ArrayList<>();

        if (needNewWords > 0) {
            // 查询词库中未学习的新单词（排除复习单词和已掌握单词）
            newWords = getNewWords(request.getWordBankId(), reviewWordIds, masteredWordIds, needNewWords);
        }

        // 5. 合并复习单词和新单词，确保总数量不超过pageSize
        List<WordInfoDto> wordList = mergeWordList(reviewRecords, newWords, pageSize);

        // 6. 封装结果
        response.setTotalHits((long) wordList.size());
        response.setTotalPages(1); // 单次查询只返回一页
        response.setWordList(wordList);

        return response;
    }

    /**
     * 获取已掌握单词ID列表（掌握度≥5）
     */
    private List<String> getMasteredWordIds(String userId) {
        QueryWrapper<LearningRecord> masteredQuery = new QueryWrapper<>();
        masteredQuery.eq("user_id", userId)
                .ge("proficiency", 5) // 掌握度≥5视为已掌握
                .eq("delete_flag", "N");

        return learningRecordMapper.selectList(masteredQuery).stream()
                .map(LearningRecord::getWordId)
                .collect(Collectors.toList());
    }

    /**
     * 获取需复习的单词记录（排除已掌握单词）
     */
    private List<LearningRecord> getReviewRecords(String userId, long currentTime, List<String> masteredWordIds) {
        QueryWrapper<LearningRecord> reviewQuery = new QueryWrapper<>();
        reviewQuery.eq("user_id", userId)
                .lt("next_review_time", currentTime) // 复习时间已到
                .eq("delete_flag", "N")
                .notIn(!masteredWordIds.isEmpty(), "word_id", masteredWordIds); // 排除已掌握单词

        return learningRecordMapper.selectList(reviewQuery);
    }

    /**
     * 获取新单词（排除复习单词和已掌握单词）
     */
    private List<Word> getNewWords(String wordBankId, List<String> reviewWordIds,
                                   List<String> masteredWordIds, int needNewWords) {
        // 合并需要排除的单词ID（复习中 + 已掌握）
        List<String> excludeIds = new ArrayList<>(reviewWordIds);
        excludeIds.addAll(masteredWordIds);

        QueryWrapper<Word> wordQuery = new QueryWrapper<>();
        wordQuery.eq("library_id", wordBankId)
                .eq("delete_flag", "N")
                .notIn(!excludeIds.isEmpty(), "id", excludeIds); // 排除已学习的单词

        // 只查询需要的数量
        Page<Word> newWordPage = new Page<>(1, needNewWords);
        IPage<Word> wordPage = wordMapper.selectPage(newWordPage, wordQuery);

        return wordPage.getRecords();
    }

    /**
     * 合并复习单词和新单词，控制总数量
     */
    private List<WordInfoDto> mergeWordList(List<LearningRecord> reviewRecords,
                                            List<Word> newWords, int pageSize) {
        List<WordInfoDto> wordList = new ArrayList<>();

        // 先添加复习单词
        for (LearningRecord record : reviewRecords) {
            Word word = wordMapper.selectById(record.getWordId());
            if (word == null) continue; // 避免单词已被删除的情况

            WordInfoDto wordInfo = buildWordInfoDto(word, record.getNextReviewTime());
            wordList.add(wordInfo);

            if (wordList.size() >= pageSize) {
                break; // 达到目标数量则停止
            }
        }

        // 再添加新单词补充不足
        if (wordList.size() < pageSize) {
            for (Word word : newWords) {
                WordInfoDto wordInfo = buildWordInfoDto(word, null); // 新单词无复习时间
                wordList.add(wordInfo);

                if (wordList.size() >= pageSize) {
                    break; // 达到目标数量则停止
                }
            }
        }

        return wordList;
    }
//     工具方法：构建WordInfoDto
    private WordInfoDto buildWordInfoDto(Word word, Long nextReviewTime) {
        return WordInfoDto.builder()
                .wordId(word.getId())
                .text(word.getText())
                .phonetic(word.getPhonetic())
                .partOfSpeech(word.getPartOfSpeech())
                .definition(word.getDefinition())
                .example(word.getExample())
                .pronunciationUrl(word.getPronunciationUrl())
                .nextReviewTime(nextReviewTime)
                .build();
    }
    /**
     * 标记单词掌握度（驱动艾宾浩斯曲线）
     *
     * @param request 标记单词掌握度请求参数
     * @return 标记单词掌握度响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public MarkWordProficiencyResponseDto markWordProficiency(MarkWordProficiencyRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordId() == null || request.getWordId().isEmpty()) {
            throw new IllegalArgumentException("单词ID不能为空");
        }
        if (request.getProficiency() == null || 
            (request.getProficiency() != 1 && request.getProficiency() != 3 && request.getProficiency() != 5)) {
            throw new IllegalArgumentException("掌握度必须为1、3或5");
        }
        MarkWordProficiencyResponseDto response = new MarkWordProficiencyResponseDto();
        
        // 计算下次复习时间（简化版艾宾浩斯曲线算法）
        long nextReviewTime = calculateNextReviewTime(request.getProficiency());
        
        // 记录学习数据
        QueryWrapper<LearningRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", request.getUserId());
        queryWrapper.eq("word_id", request.getWordId());
        queryWrapper.eq("delete_flag", "N");
        
        LearningRecord existingRecord = learningRecordMapper.selectOne(queryWrapper);
        long currentTime = System.currentTimeMillis();
        
        if (existingRecord != null) {
            // 更新现有记录
            existingRecord.setProficiency(request.getProficiency());
            existingRecord.setStudyTime(currentTime);
            existingRecord.setNextReviewTime(nextReviewTime);
            existingRecord.setUpdateTime(currentTime);
            learningRecordMapper.updateById(existingRecord);
        } else {
            // 创建新记录
            LearningRecord newRecord = new LearningRecord();
            newRecord.setRecordId(UUID.randomUUID().toString());
            newRecord.setUserId(request.getUserId());
            newRecord.setWordId(request.getWordId());
            newRecord.setProficiency(request.getProficiency());
            newRecord.setStudyTime(currentTime);
            newRecord.setNextReviewTime(nextReviewTime);
            newRecord.setCreateTime(currentTime);
            newRecord.setUpdateTime(currentTime);
            newRecord.setDeleteFlag("N");
            learningRecordMapper.insert(newRecord);
        }
        
        // 联动错题（如果掌握度为1或3，则增加错题记录）
        if (request.getProficiency() == 1 || request.getProficiency() == 3) {
            QueryWrapper<ErrorRecord> errorQueryWrapper = new QueryWrapper<>();
            errorQueryWrapper.eq("user_id", request.getUserId());
            errorQueryWrapper.eq("word_id", request.getWordId());
            errorQueryWrapper.eq("delete_flag", "N");
            
            ErrorRecord existingErrorRecord = errorRecordMapper.selectOne(errorQueryWrapper);
            
            if (existingErrorRecord != null) {
                // 更新错题记录
                existingErrorRecord.setErrorCount(existingErrorRecord.getErrorCount() + 1);
                existingErrorRecord.setLastErrorTime(currentTime);
                existingErrorRecord.setNextReviewTime(nextReviewTime);
                existingErrorRecord.setUpdateTime(currentTime);
                errorRecordMapper.updateById(existingErrorRecord);
            } else {
                // 创建新错题记录
                ErrorRecord newErrorRecord = new ErrorRecord();
                newErrorRecord.setErrorId(UUID.randomUUID().toString());
                newErrorRecord.setUserId(request.getUserId());
                newErrorRecord.setWordId(request.getWordId());
                newErrorRecord.setErrorCount(1);
                newErrorRecord.setLastErrorTime(currentTime);
                newErrorRecord.setNextReviewTime(nextReviewTime);
                newErrorRecord.setCreateTime(currentTime);
                newErrorRecord.setUpdateTime(currentTime);
                newErrorRecord.setDeleteFlag("N");
                errorRecordMapper.insert(newErrorRecord);
            }
        }
        
        response.setSuccess(true);
        response.setNextReviewTime(nextReviewTime);
        
        return response;
    }
    /**
     * 收藏单词
     *
     * @param request 收藏单词请求参数
     * @return 收藏单词响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CollectWordResponseDto collectWord(CollectWordRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordId() == null || request.getWordId().isEmpty()) {
            throw new IllegalArgumentException("单词ID不能为空");
        }
        CollectWordResponseDto response = new CollectWordResponseDto();
        
        // 去重校验
        QueryWrapper<FavoriteRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", request.getUserId());
        queryWrapper.eq("word_id", request.getWordId());
        queryWrapper.eq("delete_flag", "N");
        
        FavoriteRecord existingRecord = favoriteRecordMapper.selectOne(queryWrapper);
        if (existingRecord != null) {
            response.setSuccess(false);
            return response;
        }
        
        // 插入收藏记录
        FavoriteRecord newRecord = new FavoriteRecord();
        newRecord.setFavoriteId(UUID.randomUUID().toString());
        newRecord.setUserId(request.getUserId());
        newRecord.setWordId(request.getWordId());
        long currentTime = System.currentTimeMillis();
        newRecord.setFavoriteTime(currentTime);
        newRecord.setCreateTime(currentTime);
        newRecord.setUpdateTime(currentTime);
        newRecord.setDeleteFlag("N");
        
        favoriteRecordMapper.insert(newRecord);
        
        response.setSuccess(true);
        return response;
    }
    /**
     * 取消收藏单词
     *
     * @param request 取消收藏单词请求参数
     * @return 取消收藏单词响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CancelCollectionResponseDto cancelCollection(CancelCollectionRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getWordId() == null || request.getWordId().isEmpty()) {
            throw new IllegalArgumentException("单词ID不能为空");
        }
        CancelCollectionResponseDto response = new CancelCollectionResponseDto();
        
        // 存在性校验
        QueryWrapper<FavoriteRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", request.getUserId());
        queryWrapper.eq("word_id", request.getWordId());
        queryWrapper.eq("delete_flag", "N");
        
        FavoriteRecord existingRecord = favoriteRecordMapper.selectOne(queryWrapper);
        if (existingRecord == null) {
            response.setSuccess(false);
            return response;
        }
        
        // 删除收藏记录（逻辑删除）
        existingRecord.setDeleteFlag("Y");
        existingRecord.setUpdateTime(System.currentTimeMillis());
        favoriteRecordMapper.updateById(existingRecord);
        
        response.setSuccess(true);
        return response;
    }
    /**
     * 播放单词发音
     *
     * @param request 播放单词发音请求参数
     * @return 播放单词发音响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public PlayWordPronunciationResponseDto playWordPronunciation(PlayWordPronunciationRequestDto request) {
        // 参数校验
        if (request.getWordId() == null || request.getWordId().isEmpty()) {
            throw new IllegalArgumentException("单词ID不能为空");
        }
        PlayWordPronunciationResponseDto response = new PlayWordPronunciationResponseDto();
        
        // 验证单词是否存在
        QueryWrapper<Word> wordQueryWrapper = new QueryWrapper<>();
        wordQueryWrapper.eq("id", request.getWordId());
        wordQueryWrapper.eq("delete_flag", "N");
        
        Word word = wordMapper.selectOne(wordQueryWrapper);
        if (word == null) {
            throw new IllegalArgumentException("单词不存在");
        }
        
        // 判断网络状态
        if (request.getNetworkStatus() == null) {
            request.setNetworkStatus(1L); // 默认在线
        }
        
        if (request.getNetworkStatus() == 1) {
            // 使用单词表中的发音URL
            response.setPronunciationUrl(word.getPronunciationUrl());
        } else {
            // 获取单词文本并封装发音参数（模拟）
            response.setSynthesisParams("{\"text\":\"" + word.getText() + "\",\"voice\":\"default\"}");
        }
        
        response.setSuccess(true);
        return response;
    }
    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表响应参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public GetWrongWordListResponseDto getWrongWordList(GetWrongWordListRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        if (request.getPageSize() == null || request.getPageSize() < 1) {
            throw new IllegalArgumentException("每页数量必须为正整数");
        }
        if (request.getCurrentPage() == null || request.getCurrentPage() < 1) {
            throw new IllegalArgumentException("当前页码必须为正整数");
        }
        GetWrongWordListResponseDto response = new GetWrongWordListResponseDto();
        
        // 分页参数
        Page<ErrorRecord> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        
        // 筛选用户错题记录
        QueryWrapper<ErrorRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", request.getUserId());
        queryWrapper.eq("delete_flag", "N");
        queryWrapper.orderByDesc("last_error_time"); // 按最近错误时间排序
        
        IPage<ErrorRecord> errorPage = errorRecordMapper.selectPage(page, queryWrapper);
        
        // 关联学习记录获取下次复习时间
        List<WrongWordInfoDto> wrongWordList = new ArrayList<>();
        for (ErrorRecord errorRecord : errorPage.getRecords()) {
            // 获取单词信息
            QueryWrapper<Word> wordQueryWrapper = new QueryWrapper<>();
            wordQueryWrapper.eq("id", errorRecord.getWordId());
            wordQueryWrapper.eq("delete_flag", "N");
            
            Word word = wordMapper.selectOne(wordQueryWrapper);
            if (word != null) {
                WrongWordInfoDto wrongWordInfo = WrongWordInfoDto.builder()
                        .wordId(word.getId())
                        .text(word.getText())
                        .phonetic(word.getPhonetic())
                        .partOfSpeech(word.getPartOfSpeech())
                        .definition(word.getDefinition())
                        .example(word.getExample())
                        .errorCount(errorRecord.getErrorCount())
                        .lastErrorTime(errorRecord.getLastErrorTime())
                        .nextReviewTime(errorRecord.getNextReviewTime())
                        .build();
                
                wrongWordList.add(wrongWordInfo);
            }
        }
        
        response.setTotalWrongWords(errorPage.getTotal());
        response.setTotalPages((int) errorPage.getPages());
        response.setWrongWordList(wrongWordList);
        
        return response;
    }
    /**
     * 计算下次复习时间（简化版艾宾浩斯曲线算法）
     *
     * @param proficiency 掌握度
     * @return 下次复习时间戳
     */
    private long calculateNextReviewTime(Long proficiency) {
        long currentTime = System.currentTimeMillis();
        long interval = 0; // 间隔时间（毫秒）
        
        // 根据掌握度确定复习间隔
        switch (proficiency.intValue()) {
            case 1: // 不认识
                interval = 1000 * 60 * 60 * 24; // 1天后
                break;
            case 3: // 模糊
                interval = 1000 * 60 * 60 * 24 * 3; // 3天后
                break;
            case 5: // 认识
                interval = 1000 * 60 * 60 * 24 * 7; // 7天后
                break;
            default:
                interval = 1000 * 60 * 60 * 24; // 默认1天后
        }
        
        return currentTime + interval;
    }
}
		
