
/*
@(#) FavoriteAndErrorBookManagementService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbookmanagement.service;
import com.bytebroad.ai.favoriteanderrorbookmanagement.dto.*;
/**
 * 收藏本和错题本管理服务接口
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
public interface FavoriteAndErrorBookManagementService {
    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表返回参数
     */
    ViewErrorListResponseDto viewErrorList(ViewErrorListRequestDto request);
    /**
     * 查看收藏列表
     *
     * @param request 查看收藏列表请求参数
     * @return 查看收藏列表返回参数
     */
    ViewFavoriteListResponseDto viewFavoriteList(ViewFavoriteListRequestDto request);
}
		
