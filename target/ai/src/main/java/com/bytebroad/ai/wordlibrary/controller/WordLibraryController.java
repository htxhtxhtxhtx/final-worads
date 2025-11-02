
/*
@(#) WordLibraryController.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.controller;
import com.bytebroad.ai.wordlibrary.dto.*;
import com.bytebroad.ai.wordlibrary.service.WordLibraryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bytebroad.ai.common.ApiResponse;
import com.bytebroad.ai.wordlibrary.dto.ImportCustomLibraryResponseDto;
import com.bytebroad.ai.wordlibrary.dto.ImportCustomLibraryResponseDto;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 词库管理控制器
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Slf4j
@RestController
@RequestMapping("/api/wordlibrary")
@Api(tags = "词库管理")
public class WordLibraryController {
    @Autowired
    private WordLibraryService wordLibraryService;
    /**
     * 分页查询词库列表
     *
     * @param request 分页查询请求参数
     * @return 分页查询结果
     */
    @PostMapping("/pageQueryWordLibraries")
    @ApiOperation(value = "分页查询词库列表", notes = "分页查询词库列表")
    public PageQueryWordLibrariesResponseDto pageQueryWordLibraries(@RequestBody PageQueryWordLibrariesRequestDto request) {
        return wordLibraryService.pageQueryWordLibraries(request);
    }
    /**
     * 查看词库详情（含单词列表）
     *
     * @param request 查看词库详情请求参数
     * @return 词库详情及单词列表
     */
    @PostMapping("/getLibraryDetailWithWords")
    @ApiOperation(value = "查看词库详情（含单词列表）", notes = "查看词库详情（含单词列表）")
    public GetLibraryDetailWithWordsResponseDto getLibraryDetailWithWords(@RequestBody GetLibraryDetailWithWordsRequestDto request) {
        return wordLibraryService.getLibraryDetailWithWords(request);
    }
    /**
     * 切换用户当前学习词库
     *
     * @param request 切换词库请求参数
     * @return 切换结果
     */
    @PostMapping("/switchUserCurrentLibrary")
    @ApiOperation(value = "切换用户当前学习词库", notes = "切换用户当前学习词库")
    public SwitchUserCurrentLibraryResponseDto switchUserCurrentLibrary(@RequestBody SwitchUserCurrentLibraryRequestDto request) {
        return wordLibraryService.switchUserCurrentLibrary(request);
    }

    /**
     * 导入自定义词库接口
     */
    @PostMapping("/importCustomLibrary")
    @ApiOperation(value = "导入自定义词库", notes = "上传文件并创建用户自定义词库")
    public ApiResponse<ImportCustomLibraryResponseDto> importCustomLibrary(
            @ModelAttribute ImportCustomLibraryRequestDto request) {
        try {
            ImportCustomLibraryResponseDto response = wordLibraryService.importCustomLibrary(request);
            return ApiResponse.ok(response);
        } catch (Exception e) {
            log.error("自定义词库导入失败:", e);
            return ApiResponse.error("导入失败：" + e.getMessage());
        }
    }

}
		
