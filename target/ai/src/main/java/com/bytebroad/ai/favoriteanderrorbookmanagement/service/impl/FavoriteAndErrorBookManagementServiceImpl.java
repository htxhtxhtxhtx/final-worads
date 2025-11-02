
/*
@(#) FavoriteAndErrorBookManagementServiceImpl.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbookmanagement.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bytebroad.ai.favoriteanderrorbookmanagement.dto.*;
import com.bytebroad.ai.favoriteanderrorbookmanagement.service.FavoriteAndErrorBookManagementService;
import com.bytebroad.ai.persistence.entity.*;
import com.bytebroad.ai.persistence.mapper.ErrorRecordMapper;
import com.bytebroad.ai.persistence.mapper.FavoriteRecordMapper;
import com.bytebroad.ai.persistence.mapper.WordLibraryMapper;
import com.bytebroad.ai.persistence.mapper.WordMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.ArrayList;
import java.util.List;
/**
 * 收藏本和错题本管理服务实现类
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Slf4j
@Service
public class FavoriteAndErrorBookManagementServiceImpl implements FavoriteAndErrorBookManagementService {
    @Autowired
    private ErrorRecordMapper errorRecordMapper;
    @Autowired
    private FavoriteRecordMapper favoriteRecordMapper;
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private WordLibraryMapper wordLibraryMapper;
    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表返回参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ViewErrorListResponseDto viewErrorList(ViewErrorListRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty() || request.getUserId().length() > 36) {
            throw new IllegalArgumentException("用户ID不能为空且长度不能超过36位");
        }
        if (request.getPageSize() == null || request.getPageSize() < 1) {
            throw new IllegalArgumentException("每页数量必须为正整数且大于等于1");
        }
        if (request.getCurrentPage() == null || request.getCurrentPage() < 1) {
            throw new IllegalArgumentException("当前页码必须为正整数且大于等于1");
        }
        if (request.getWordKeyword() != null && !request.getWordKeyword().isEmpty() && request.getWordKeyword().length() > 50) {
            throw new IllegalArgumentException("单词关键词长度不能超过50位");
        }
        if (request.getLibraryName() != null && !request.getLibraryName().isEmpty() && request.getLibraryName().length() > 100) {
            throw new IllegalArgumentException("词库名称长度不能超过100位");
        }
        // 构建查询条件
        QueryWrapper<ErrorRecord> errorQueryWrapper = new QueryWrapper<>();
        errorQueryWrapper.eq("user_id", request.getUserId());
        errorQueryWrapper.eq("delete_flag", "N");
        // 分页处理
        IPage<ErrorRecord> errorPage = new Page<>(request.getCurrentPage(), request.getPageSize());
        IPage<ErrorRecord> errorRecordPage = errorRecordMapper.selectPage(errorPage, errorQueryWrapper);
        ViewErrorListResponseDto responseDto = new ViewErrorListResponseDto();
        responseDto.setTotalRecords(errorRecordPage.getTotal());
        responseDto.setTotalPages((int) Math.ceil((double) errorRecordPage.getTotal() / request.getPageSize()));
        List<ErrorWordInfoDto> errorList = new ArrayList<>();
        if (errorRecordPage.getRecords() != null && !errorRecordPage.getRecords().isEmpty()) {
            for (ErrorRecord errorRecord : errorRecordPage.getRecords()) {
                Word word = wordMapper.selectById(errorRecord.getWordId());
                if (word != null) {
                    // 新增：查询词库信息
                WordLibrary wordLibrary = wordLibraryMapper.selectById(word.getLibraryId());
                String libraryName = wordLibrary != null ? wordLibrary.getName() : "未知词库";
                    // 处理搜索条件（单词关键词、词库名称）
                    boolean matchKeyword = true;
                    boolean matchLibrary = true;
                    
                    if (StringUtils.hasText(request.getWordKeyword())) {
                        if (!word.getText().contains(request.getWordKeyword())) {
                            matchKeyword = false;
                        }
                    }
                    
                    if (StringUtils.hasText(request.getLibraryName())) {
                        // WordLibrary wordLibrary = wordLibraryMapper.selectById(word.getLibraryId());
                        if (wordLibrary != null && !wordLibrary.getName().contains(request.getLibraryName())) {
                            matchLibrary = false;
                        }
                    }
                    
                    if (matchKeyword && matchLibrary) {
                        ErrorWordInfoDto errorWordInfoDto = ErrorWordInfoDto.builder()
                                .wordId(word.getId())
                                .wordText(word.getText())
                                .phoneticSymbol(word.getPhonetic())
                                .partOfSpeech(word.getPartOfSpeech())
                                .meaning(word.getDefinition())
                                .example(word.getExample())
                                .errorCount((long) errorRecord.getErrorCount())
                                .lastErrorTime(errorRecord.getLastErrorTime())
                                .nextReviewTime(errorRecord.getNextReviewTime())
                                .libraryName(libraryName)
                                .build();
                        errorList.add(errorWordInfoDto);
                    }
                }
            }
            
            // 按艾宾浩斯优先级排序（这里简化为按错误次数降序排列，再按最近错误时间降序排列）
            errorList.sort((o1, o2) -> {
                int errorCountCompare = o2.getErrorCount().compareTo(o1.getErrorCount());
                if (errorCountCompare != 0) {
                    return errorCountCompare;
                }
                return o2.getLastErrorTime().compareTo(o1.getLastErrorTime());
            });
        }
        responseDto.setErrorList(errorList);
        return responseDto;
    }
    /**
     * 查看收藏列表
     *
     * @param request 查看收藏列表请求参数
     * @return 查看收藏列表返回参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ViewFavoriteListResponseDto viewFavoriteList(ViewFavoriteListRequestDto request) {
        // 参数校验
        if (request.getUserId() == null || request.getUserId().isEmpty() || request.getUserId().length() > 36) {
            throw new IllegalArgumentException("用户ID不能为空且长度不能超过36位");
        }
        if (request.getCurrentPage() == null || request.getCurrentPage() < 1) {
            throw new IllegalArgumentException("当前页码必须为正整数且大于等于1");
        }
        if (request.getPageSize() == null || request.getPageSize() < 1) {
            throw new IllegalArgumentException("每页数量必须为正整数且大于等于1");
        }
        if (request.getWordKeyword() != null && !request.getWordKeyword().isEmpty() && request.getWordKeyword().length() > 50) {
            throw new IllegalArgumentException("单词关键词长度不能超过50位");
        }
        if (request.getLibraryName() != null && !request.getLibraryName().isEmpty() && request.getLibraryName().length() > 100) {
            throw new IllegalArgumentException("词库名称长度不能超过100位");
        }
        // 构建查询条件
        QueryWrapper<FavoriteRecord> favoriteQueryWrapper = new QueryWrapper<>();
        favoriteQueryWrapper.eq("user_id", request.getUserId());
        favoriteQueryWrapper.eq("delete_flag", "N");
        favoriteQueryWrapper.orderByDesc("favorite_time");
        // 分页处理
        IPage<FavoriteRecord> favoritePage = new Page<>(request.getCurrentPage(), request.getPageSize());
        IPage<FavoriteRecord> favoriteRecordPage = favoriteRecordMapper.selectPage(favoritePage, favoriteQueryWrapper);
        ViewFavoriteListResponseDto responseDto = new ViewFavoriteListResponseDto();
        responseDto.setTotalRecords(favoriteRecordPage.getTotal());
        responseDto.setTotalPages((int) Math.ceil((double) favoriteRecordPage.getTotal() / request.getPageSize()));
        List<FavoriteWordInfoDto> favoriteList = new ArrayList<>();
        if (favoriteRecordPage.getRecords() != null && !favoriteRecordPage.getRecords().isEmpty()) {
            for (FavoriteRecord favoriteRecord : favoriteRecordPage.getRecords()) {
                Word word = wordMapper.selectById(favoriteRecord.getWordId());
                if (word != null) {
                    // 新增：查询词库信息
                WordLibrary wordLibrary = wordLibraryMapper.selectById(word.getLibraryId());
                String libraryName = wordLibrary != null ? wordLibrary.getName() : "未知词库";
                    // 处理搜索条件（单词关键词、词库名称）
                    boolean matchKeyword = true;
                    boolean matchLibrary = true;
                    
                    if (StringUtils.hasText(request.getWordKeyword())) {
                        if (!word.getText().contains(request.getWordKeyword())) {
                            matchKeyword = false;
                        }
                    }
                    
                    if (StringUtils.hasText(request.getLibraryName())) {
                        // WordLibrary wordLibrary = wordLibraryMapper.selectById(word.getLibraryId());
                        if (wordLibrary != null && !wordLibrary.getName().contains(request.getLibraryName())) {
                            matchLibrary = false;
                        }
                    }
                    
                    if (matchKeyword && matchLibrary) {
                        FavoriteWordInfoDto favoriteWordInfoDto = FavoriteWordInfoDto.builder()
                                .wordId(word.getId())
                                .wordText(word.getText())
                                .phoneticSymbol(word.getPhonetic())
                                .partOfSpeech(word.getPartOfSpeech())
                                .meaning(word.getDefinition())
                                .example(word.getExample())
                                .favoriteTime(favoriteRecord.getFavoriteTime())
                                .libraryName(libraryName)
                                .build();
                        favoriteList.add(favoriteWordInfoDto);
                    }
                }
            }
        }
        responseDto.setFavoriteList(favoriteList);
        return responseDto;
    }
}
		
