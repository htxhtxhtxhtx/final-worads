
/*
@(#) WordLearningService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlearning.service;
import com.bytebroad.ai.wordlearning.dto.*;
/**
 * 背单词学习服务接口
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
public interface WordLearningService {
    /**
     * 获取艾宾浩斯单词学习列表
     *
     * @param request 获取艾宾浩斯单词学习列表请求参数
     * @return 获取艾宾浩斯单词学习列表响应参数
     */
    GetEbbinghausWordListResponseDto getEbbinghausWordList(GetEbbinghausWordListRequestDto request);
    /**
     * 标记单词掌握度（驱动艾宾浩斯曲线）
     *
     * @param request 标记单词掌握度请求参数
     * @return 标记单词掌握度响应参数
     */
    MarkWordProficiencyResponseDto markWordProficiency(MarkWordProficiencyRequestDto request);
    /**
     * 收藏单词
     *
     * @param request 收藏单词请求参数
     * @return 收藏单词响应参数
     */
    CollectWordResponseDto collectWord(CollectWordRequestDto request);
    /**
     * 取消收藏单词
     *
     * @param request 取消收藏单词请求参数
     * @return 取消收藏单词响应参数
     */
    CancelCollectionResponseDto cancelCollection(CancelCollectionRequestDto request);
    /**
     * 播放单词发音
     *
     * @param request 播放单词发音请求参数
     * @return 播放单词发音响应参数
     */
    PlayWordPronunciationResponseDto playWordPronunciation(PlayWordPronunciationRequestDto request);
    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表响应参数
     */
    GetWrongWordListResponseDto getWrongWordList(GetWrongWordListRequestDto request);
}
		
