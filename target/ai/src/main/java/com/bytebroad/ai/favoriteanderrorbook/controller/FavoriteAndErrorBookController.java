
/*
@(#) FavoriteAndErrorBookController.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.favoriteanderrorbook.controller;
import com.bytebroad.ai.favoriteanderrorbook.dto.*;
import com.bytebroad.ai.favoriteanderrorbook.service.FavoriteAndErrorBookService;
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
 * 收藏本和错题本控制器
 *
 * @author lism
 * @version 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/favoriteanderrorbook")
@Api(tags = "收藏本和错题本管理")
public class FavoriteAndErrorBookController {
    @Autowired
    private FavoriteAndErrorBookService favoriteAndErrorBookService;
    /**
     * 查询用户的错题列表（艾宾浩斯错题复习入口）
     *
     * @param request 查询错题列表请求参数
     * @return 查询错题列表响应参数
     */

    /**
     * 添加单词到错题本
     *
     * @param request 添加错题请求参数
     * @return 添加错题响应参数
     */
    @PostMapping("/addErrorWord")
    @ApiOperation(value = "添加单词到错题本")
    @ApiResponses({
        @ApiResponse(code = 200, message = "ok"),
        @ApiResponse(code = 400, message = "Bad request"),
        @ApiResponse(code = 401, message = "Unauthorized"),
        @ApiResponse(code = 403, message = "Forbidden"),
        @ApiResponse(code = 404, message = "Not found"),
        @ApiResponse(code = 500, message = "Internal error"),
        @ApiResponse(code = 504, message = "Service unavailable")
    })
    public AddErrorWordResponseDto addErrorWord(@RequestBody AddErrorWordRequestDto request) {
        return favoriteAndErrorBookService.addErrorWord(request);
    }
    /**
     * 删除错题
     *
     * @param request 删除错题请求参数
     * @return 删除错题响应参数
     */
    @PostMapping("/deleteErrorWords")
    @ApiOperation(value = "删除错题")
    @ApiResponses({
        @ApiResponse(code = 200, message = "ok"),
        @ApiResponse(code = 400, message = "Bad request"),
        @ApiResponse(code = 401, message = "Unauthorized"),
        @ApiResponse(code = 403, message = "Forbidden"),
        @ApiResponse(code = 404, message = "Not found"),
        @ApiResponse(code = 500, message = "Internal error"),
        @ApiResponse(code = 504, message = "Service unavailable")
    })
    public DeleteErrorWordsResponseDto deleteErrorWords(@RequestBody DeleteErrorWordsRequestDto request) {
        return favoriteAndErrorBookService.deleteErrorWords(request);
    }
    // /**
    //  * 查询用户的收藏列表
    //  *
    //  * @param request 查询收藏列表请求参数
    //  * @return 查询收藏列表响应参数
    //  */
    // @PostMapping("/queryFavoriteWordList")
    // @ApiOperation(value = "查看收藏列表1")
    // @ApiResponses({
    //     @ApiResponse(code = 200, message = "ok"),
    //     @ApiResponse(code = 400, message = "Bad request"),
    //     @ApiResponse(code = 401, message = "Unauthorized"),
    //     @ApiResponse(code = 403, message = "Forbidden"),
    //     @ApiResponse(code = 404, message = "Not found"),
    //     @ApiResponse(code = 500, message = "Internal error"),
    //     @ApiResponse(code = 504, message = "Service unavailable")
    // })
    // public QueryFavoriteWordListResponseDto queryFavoriteWordList(@RequestBody QueryFavoriteWordListRequestDto request) {
    //     return favoriteAndErrorBookService.queryFavoriteWordList(request);
    // }
}
		
