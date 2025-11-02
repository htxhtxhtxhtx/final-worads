
/*
@(#) FavoriteAndErrorBookManagementController.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbookmanagement.controller;
import com.bytebroad.ai.favoriteanderrorbookmanagement.dto.*;
import com.bytebroad.ai.favoriteanderrorbookmanagement.service.FavoriteAndErrorBookManagementService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * 收藏本和错题本管理控制器
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Slf4j
@RestController
@RequestMapping("/api/favoriteanderrorbookmanagement")
@Api(tags = "收藏本和错题本管理")
public class FavoriteAndErrorBookManagementController {
    @Autowired
    private FavoriteAndErrorBookManagementService favoriteAndErrorBookManagementService;
    /**
     * 查看错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查看错题列表请求参数
     * @return 查看错题列表返回参数
     */
    @PostMapping("/viewErrorList")
    @ApiOperation(value = "查看错题列表（艾宾浩斯错题复习入口）", notes = "查看错题列表（艾宾浩斯错题复习入口）")
    @ApiResponses({
            @ApiResponse(code = 200, message = "ok"),
            @ApiResponse(code = 400, message = "Bad request"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Forbidden"),
            @ApiResponse(code = 404, message = "Not found"),
            @ApiResponse(code = 500, message = "Internal error"),
            @ApiResponse(code = 504, message = "Service unavailable")
    })
    public ViewErrorListResponseDto viewErrorList(@RequestBody ViewErrorListRequestDto request) {
        return favoriteAndErrorBookManagementService.viewErrorList(request);
    }
    /**
     * 查看收藏列表
     *
     * @param request 查看收藏列表请求参数
     * @return 查看收藏列表返回参数
     */
    @PostMapping("/viewFavoriteList")
    @ApiOperation(value = "查看收藏列表", notes = "查看收藏列表")
    @ApiResponses({
            @ApiResponse(code = 200, message = "ok"),
            @ApiResponse(code = 400, message = "Bad request"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Forbidden"),
            @ApiResponse(code = 404, message = "Not found"),
            @ApiResponse(code = 500, message = "Internal error"),
            @ApiResponse(code = 504, message = "Service unavailable")
    })
    public ViewFavoriteListResponseDto viewFavoriteList(@RequestBody ViewFavoriteListRequestDto request) {
        return favoriteAndErrorBookManagementService.viewFavoriteList(request);
    }
}
		
