/*
@(#) WordLearningController.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.bytebroad.ai.persistence.entity.LearningRecord;
import com.bytebroad.ai.persistence.entity.WordLibrary;
import com.bytebroad.ai.persistence.mapper.LearningRecordMapper;
import com.bytebroad.ai.persistence.mapper.WordLibraryMapper;
import com.bytebroad.ai.persistence.mapper.WordMapper;
import com.bytebroad.ai.wordlearning.common.ApiResponse;
import com.bytebroad.ai.wordlearning.dto.*;
import com.bytebroad.ai.wordlearning.service.WordLearningService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bytebroad.ai.persistence.entity.Word;
import java.util.List;

import java.util.Map;

/**
 * 背单词学习控制器
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Slf4j
@RestController
@RequestMapping("/api/wordlearning")
@Api(tags = "背单词学习管理")
public class WordLearningController {

    @Autowired
    private WordLearningService wordLearningService;
    /*
        @Autowired
        private LearningRecordMapper learningRecordMapper;

        @Autowired
        private WordMapper wordMapper;


     */
    @Autowired
    private LearningRecordMapper learningRecordMapper;

    @Autowired
    private WordMapper wordMapper;

    @Autowired
    private WordLibraryMapper wordLibraryMapper;

    /**
     * 获取艾宾浩斯单词学习列表
     *
     * @param request 获取艾宾浩斯单词学习列表请求参数
     * @return 获取艾宾浩斯单词学习列表响应参数
     */
    @PostMapping("/getebbinghauswordlist")
    @ApiOperation(value = "获取艾宾浩斯单词学习列表", notes = "获取艾宾浩斯单词学习列表")
    public GetEbbinghausWordListResponseDto getEbbinghausWordList(@RequestBody GetEbbinghausWordListRequestDto request) {
        return wordLearningService.getEbbinghausWordList(request);
    }

    /**
     * 标记单词掌握度（驱动艾宾浩斯曲线）
     *
     * @param request 标记单词掌握度请求参数
     * @return 标记单词掌握度响应参数
     */
    @PostMapping("/markwordproficiency")
    @ApiOperation(value = "标记单词掌握度（驱动艾宾浩斯曲线）", notes = "标记单词掌握度（驱动艾宾浩斯曲线）")
    public MarkWordProficiencyResponseDto markWordProficiency(@RequestBody MarkWordProficiencyRequestDto request) {
        return wordLearningService.markWordProficiency(request);
    }
    /**
     * 收藏单词
     *
     * @param request 收藏单词请求参数
     * @return 收藏单词响应参数
     */
    @PostMapping("/collectword")
    @ApiOperation(value = "收藏单词", notes = "收藏单词")
    public ApiResponse<CollectWordResponseDto> collectWord(@RequestBody CollectWordRequestDto request) {
        try {
            log.info("收藏单词请求: {}", request);
            CollectWordResponseDto responseDto = wordLearningService.collectWord(request);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("收藏单词异常", e);
            return ApiResponse.error("收藏单词失败：" + e.getMessage());
        }
    }

    /**
     * 取消收藏单词
     *
     * @param request 取消收藏单词请求参数
     * @return 取消收藏单词响应参数
     */
    @PostMapping("/cancelcollection")
    @ApiOperation(value = "取消收藏单词", notes = "取消收藏单词")
    public ApiResponse<CancelCollectionResponseDto> cancelCollection(@RequestBody CancelCollectionRequestDto request) {
        try {
            log.info("取消收藏请求: {}", request);
            CancelCollectionResponseDto responseDto = wordLearningService.cancelCollection(request);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("取消收藏异常", e);
            return ApiResponse.error("取消收藏失败：" + e.getMessage());
        }
    }

    /**
     * 播放单词发音
     *
     * @param request 播放单词发音请求参数
     * @return 播放单词发音响应参数
     */
    @PostMapping("/playwordpronunciation")
    @ApiOperation(value = "播放单词发音", notes = "播放单词发音")
    public ApiResponse<PlayWordPronunciationResponseDto> playWordPronunciation(
            @RequestBody PlayWordPronunciationRequestDto request) {
        try {
            log.info("播放单词发音请求: {}", request);
            PlayWordPronunciationResponseDto responseDto = wordLearningService.playWordPronunciation(request);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("播放单词发音异常", e);
            return ApiResponse.error("播放发音失败：" + e.getMessage());
        }
    }

    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表响应参数
     */
    @PostMapping("/getwrongwordlist")
    @ApiOperation(value = "查看错题列表（艾宾浩斯错题复习入口）", notes = "查看错题列表（艾宾浩斯错题复习入口）")
    public ApiResponse<GetWrongWordListResponseDto> getWrongWordList(
            @RequestBody GetWrongWordListRequestDto request) {
        try {
            log.info("查看错题列表请求: {}", request);
            GetWrongWordListResponseDto responseDto = wordLearningService.getWrongWordList(request);
            return ApiResponse.ok(responseDto);
        } catch (Exception e) {
            log.error("获取错题列表异常", e);
            return ApiResponse.error("获取错题列表失败：" + e.getMessage());
        }
    }


}