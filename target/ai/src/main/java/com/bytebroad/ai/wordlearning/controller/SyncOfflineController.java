package com.bytebroad.ai.wordlearning.controller;

import com.bytebroad.ai.wordlearning.common.ApiResponse;
import com.bytebroad.ai.wordlearning.dto.*;
import com.bytebroad.ai.wordlearning.service.WordLearningService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/wordlearning")
@Api(tags = "学习记录与离线同步")
public class SyncOfflineController {

    @Autowired
    private WordLearningService wordLearningService;

    @PostMapping("/syncOfflineOperations")
    @ApiOperation(value = "同步离线操作记录", notes = "一次性同步离线收藏或掌握度标记操作")
    public ApiResponse<String> syncOfflineOperations(@RequestBody List<OfflineOperationDto> operations) {
        log.info("收到离线操作同步请求，共 {} 条", operations.size());
        try {
            for (OfflineOperationDto op : operations) {
                if ("favorite".equalsIgnoreCase(op.getType())) {
                    if (op.isStatus()) {
                        // 构造收藏请求对象
                        CollectWordRequestDto dto = new CollectWordRequestDto(op.getUserId(), op.getWordId());
                        wordLearningService.collectWord(dto);
                    } else {
                        // 构造取消收藏请求对象
                        CancelCollectionRequestDto dto = new CancelCollectionRequestDto(op.getUserId(), op.getWordId());
                        wordLearningService.cancelCollection(dto);
                    }
                } else if ("mastery".equalsIgnoreCase(op.getType())) {
                    // 构造掌握度标记请求对象
                    MarkWordProficiencyRequestDto dto = new MarkWordProficiencyRequestDto(op.getUserId(), op.getWordId(), op.isStatus() ? 5L : 1L);
                    wordLearningService.markWordProficiency(dto);
                }
            }
            return ApiResponse.ok("同步完成");
        } catch (Exception e) {
            log.error("离线操作同步异常：", e);
            return ApiResponse.error("同步失败：" + e.getMessage());
        }
    }
}