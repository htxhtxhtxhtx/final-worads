package com.bytebroad.ai.wordlearning.dto;

import com.bytebroad.ai.persistence.entity.Word;
import lombok.Data;
import java.util.List;

@Data
public class GetLibraryDetailWithWordsResponseDto {
        private int code;
        private String msg;
        private String libraryName; // 词库名称
        private int total;          // 查询条数
        private List<Word> words;   // 单词列表

}