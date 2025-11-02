
/*
@(#) FavoriteAndErrorBookService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbook.service;
import com.bytebroad.ai.favoriteanderrorbook.dto.*;
/**
 * 收藏本和错题本服务接口
 *
 * @author lism
 * @version 1.0.0
 */
public interface FavoriteAndErrorBookService {
    /**
     * 查询用户的错题列表
     *
     * @param request 查询错题列表请求参数
     * @return 查询错题列表响应参数
     */
    QueryErrorWordListResponseDto queryErrorWordList(QueryErrorWordListRequestDto request);
    /**
     * 添加单词到错题本
     *
     * @param request 添加错题请求参数
     * @return 添加错题响应参数
     */
    AddErrorWordResponseDto addErrorWord(AddErrorWordRequestDto request);
    /**
     * 删除错题
     *
     * @param request 删除错题请求参数
     * @return 删除错题响应参数
     */
    DeleteErrorWordsResponseDto deleteErrorWords(DeleteErrorWordsRequestDto request);
    /**
     * 查询用户的收藏列表
     *
     * @param request 查询收藏列表请求参数
     * @return 查询收藏列表响应参数
     */
    QueryFavoriteWordListResponseDto queryFavoriteWordList(QueryFavoriteWordListRequestDto request);
}
		
