
/*
@(#) WordLibraryServiceImpl.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bytebroad.ai.persistence.entity.*;
import com.bytebroad.ai.persistence.mapper.WordLibraryMapper;
import com.bytebroad.ai.persistence.mapper.WordMapper;
import com.bytebroad.ai.persistence.mapper.UserMapper;
import com.bytebroad.ai.wordlibrary.dto.*;
import com.bytebroad.ai.wordlibrary.service.WordLibraryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
/**
 * 词库管理服务实现类
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
@Slf4j
@Service
public class WordLibraryServiceImpl implements WordLibraryService {
    @Autowired
    private WordLibraryMapper wordLibraryMapper;
    @Autowired
    private WordMapper wordMapper;
    @Autowired
    private UserMapper userMapper;
    /**
     * 分页查询词库列表
     *
     * @param request 分页查询请求参数
     * @return 分页查询结果
     */
    @Override
    @Transactional(readOnly = true)
    public PageQueryWordLibrariesResponseDto pageQueryWordLibraries(PageQueryWordLibrariesRequestDto request) {
        // 参数校验
        if (request.getCurrentPage() < 1) {
            throw new IllegalArgumentException("当前页码必须大于等于1");
        }
        if (request.getPageSize() < 1) {
            throw new IllegalArgumentException("每页数量必须大于等于1");
        }
        if (request.getLibraryName() != null && request.getLibraryName().length() > 100) {
            throw new IllegalArgumentException("词库名称长度不能超过100个字符");
        }
// 构建查询条件
        QueryWrapper<WordLibrary> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.eq("delete_flag", "N");

        if (request.getUserId() != null && !request.getUserId().isEmpty()) {
            queryWrapper.and(w ->
                    w.eq("type", 0L)
                            .or()
                            .eq("type", 1L).eq("user_id", request.getUserId())
            );
        } else {
            queryWrapper.eq("type", 0L);
        }
        
        // 按词库名称模糊匹配
        if (request.getLibraryName() != null && !request.getLibraryName().isEmpty()) {
            queryWrapper.like("name", request.getLibraryName());
        }
        // 分页查询
        IPage<WordLibrary> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        IPage<WordLibrary> resultPage = wordLibraryMapper.selectPage(page, queryWrapper);
        // 转换为DTO


        List<WordLibraryInfoDto> libraryInfoDtos = new ArrayList<>();
        for (int i = 0; i < resultPage.getRecords().size(); i++) {
            WordLibrary record = resultPage.getRecords().get(i);

            // ✅ 实时统计该词库的单词数量
            long count = wordMapper.selectCount(
                    new QueryWrapper<Word>()
                            .eq("library_id", record.getId())
                            .eq("delete_flag", "N")
            );
            WordLibraryInfoDto dto = WordLibraryInfoDto.builder()
                    .libraryId(record.getId())
                    .libraryName(record.getName())
                    .libraryType(record.getType())
                    .wordCount((int) count)
                    .status(record.getStatus().intValue())
                    .createTime(record.getCreateTime())
                    .build();
            libraryInfoDtos.add(dto);
        }
        // 封装返回结果
        return PageQueryWordLibrariesResponseDto.builder()
                .total(resultPage.getTotal())
                .totalPages((int) resultPage.getPages())
                .libraries(libraryInfoDtos)
                .build();
    }
    /**
     * 查看词库详情（含单词列表）
     *
     * @param request 查看词库详情请求参数
     * @return 词库详情及单词列表
     */
    @Override
    @Transactional(readOnly = true)
    public GetLibraryDetailWithWordsResponseDto getLibraryDetailWithWords(GetLibraryDetailWithWordsRequestDto request) {
        // 参数校验
        if (request.getLibraryId() == null || request.getLibraryId().length() > 36) {
            throw new IllegalArgumentException("词库ID不能为空且长度必须小于36个字符");
        }
        if (request.getCurrentPage() < 1) {
            throw new IllegalArgumentException("当前页码必须大于等于1");
        }
        if (request.getPageSize() < 1) {
            throw new IllegalArgumentException("每页数量必须大于等于1");
        }
        if (request.getKeyword() != null && request.getKeyword().length() > 50) {
            throw new IllegalArgumentException("单词关键词长度不能超过50个字符");
        }
        // 验证词库ID是否存在且未删除，并且是内置词库
        QueryWrapper<WordLibrary> libraryQueryWrapper = new QueryWrapper<>();
        libraryQueryWrapper.eq("id", request.getLibraryId());
        libraryQueryWrapper.in("type", 0L, 1L);                // ✅ 同时查内置、自定义
        libraryQueryWrapper.eq("delete_flag", "N"); // 未删除
        WordLibrary wordLibrary = wordLibraryMapper.selectOne(libraryQueryWrapper);
        
        if (wordLibrary == null) {
            throw new IllegalArgumentException("指定的词库不存在或已被删除");
        }
        // 查询词库基础信息
        WordLibraryDetailDto libraryDetailDto = WordLibraryDetailDto.builder()
                .libraryId(wordLibrary.getId())
                .libraryName(wordLibrary.getName())
                .libraryType(wordLibrary.getType())
                .wordCount(wordLibrary.getWordCount().intValue())
                .status(wordLibrary.getStatus().intValue())
                .createTime(wordLibrary.getCreateTime())
                .build();
        // 构建单词查询条件
        QueryWrapper<Word> wordQueryWrapper = new QueryWrapper<>();
        wordQueryWrapper.eq("library_id", request.getLibraryId());
        wordQueryWrapper.eq("delete_flag", "N"); // 未删除
        
        // 按单词关键词模糊查询
        if (request.getKeyword() != null && !request.getKeyword().isEmpty()) {
            wordQueryWrapper.like("text", request.getKeyword());
        }
        
        // 按单词文本正序排序
        wordQueryWrapper.orderByAsc("text");
        // 分页查询单词
        IPage<Word> wordPage = new Page<>(request.getCurrentPage(), request.getPageSize());
        IPage<Word> resultWordPage = wordMapper.selectPage(wordPage, wordQueryWrapper);
        // 转换为DTO
        List<WordInfoDto> wordInfoDtos = new ArrayList<>();
        for (int i = 0; i < resultWordPage.getRecords().size(); i++) {
            Word record = resultWordPage.getRecords().get(i);
            WordInfoDto dto = WordInfoDto.builder()
                    .wordId(record.getId())
                    .wordText(record.getText())
                    .phonetic(record.getPhonetic())
                    .partOfSpeech(record.getPartOfSpeech())
                    .meaning(record.getDefinition())
                    .exampleSentence(record.getExample())
                    .pronunciationUrl(record.getPronunciationUrl())
                    .build();
            wordInfoDtos.add(dto);
        }
        // 封装返回结果
        return GetLibraryDetailWithWordsResponseDto.builder()
                .libraryInfo(libraryDetailDto)
                .total(resultWordPage.getTotal())
                .totalPages((int) resultWordPage.getPages())
                .words(wordInfoDtos)
                .build();
    }
    /**
     * 切换用户当前学习词库
     *
     * @param request 切换词库请求参数
     * @return 切换结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public SwitchUserCurrentLibraryResponseDto switchUserCurrentLibrary(SwitchUserCurrentLibraryRequestDto request) {
        SwitchUserCurrentLibraryResponseDto response = new SwitchUserCurrentLibraryResponseDto();
        try {
            // 参数校验
            if (request.getLibraryId() == null || request.getLibraryId().toString().length() > 36) {
                response.setSuccess(false);
                response.setMessage("词库ID不能为空且长度必须小于36个字符");
                return response;
            }
            if (request.getUserId() == null || request.getUserId().toString().length() > 36) {
                response.setSuccess(false);
                response.setMessage("用户ID不能为空且长度必须小于36个字符");
                return response;
            }

            // 验证词库是否存在
            QueryWrapper<WordLibrary> libraryQuery = new QueryWrapper<>();
            libraryQuery.eq("id", request.getLibraryId()).eq("delete_flag", "N");
            WordLibrary wordLibrary = wordLibraryMapper.selectOne(libraryQuery);
            if (wordLibrary == null) {
                response.setSuccess(false);
                response.setMessage("指定的词库不存在或已被删除");
                return response;
            }

            // 验证用户是否存在
            QueryWrapper<User> userQuery = new QueryWrapper<>();
            userQuery.eq("id", request.getUserId()).eq("delete_flag", "N");
            User user = userMapper.selectOne(userQuery);
            if (user == null) {
                response.setSuccess(false);
                response.setMessage("指定的用户不存在或已被删除");
                return response;
            }

            // 更新当前词库 ID
            User updateUser = new User();
            updateUser.setId(request.getUserId());
            updateUser.setCurrentThesaurusId(request.getLibraryId());
            int rows = userMapper.updateById(updateUser);
            if (rows > 0) {
                response.setSuccess(true);
                response.setMessage("切换词库成功");
            } else {
                response.setSuccess(false);
                response.setMessage("切换词库失败：未更新任何记录");
            }

        } catch (Exception e) {
            log.error("切换词库发生异常: {}", e.getMessage(), e);
            response.setSuccess(false);
            response.setMessage("服务器内部错误: " + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }
        return response;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ImportCustomLibraryResponseDto importCustomLibrary(ImportCustomLibraryRequestDto request){
        // 参数校验
        if (request.getLibraryName() == null || request.getLibraryName().isEmpty()) {
            throw new IllegalArgumentException("词库名称不能为空");
        }
        if (request.getFile() == null || request.getFile().isEmpty()) {
            throw new IllegalArgumentException("上传文件不能为空");
        }

        long currentTime = System.currentTimeMillis();
        String libraryId = java.util.UUID.randomUUID().toString();

        // 1️⃣ 新建词库记录
        WordLibrary library = new WordLibrary();
        library.setId(libraryId);
        library.setName(request.getLibraryName());
        library.setType(1L); // 用户自定义词库
        library.setUserId(request.getUserId());

        library.setStatus(1L);
        library.setDeleteFlag("N");
        library.setCreateTime(currentTime);
        library.setUpdateTime(currentTime);
        wordLibraryMapper.insert(library);

        // 2️⃣ 解析文件内容
        List<Word> words = new ArrayList<>();
        try {
            String fileType = request.getFileType().toLowerCase();
            if ("txt".equals(fileType)) {
                java.io.BufferedReader reader =
                        new java.io.BufferedReader(new java.io.InputStreamReader(request.getFile().getInputStream(), "UTF-8"));
                String line;
                while ((line = reader.readLine()) != null) {
                    // 每行格式：单词,音标,词性,释义
                    String[] parts = line.split(",");
                    if (parts.length < 4) continue;
                    Word w = buildWord(libraryId, parts[0], parts[1], parts[2], parts[3],parts[4]);
                    words.add(w);
                }
                reader.close();
            } else if ("excel".equals(fileType)) {
                org.apache.poi.ss.usermodel.Workbook workbook =
                        org.apache.poi.ss.usermodel.WorkbookFactory.create(request.getFile().getInputStream());
                org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheetAt(0);
                for (org.apache.poi.ss.usermodel.Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
                    String text = getCellValue(row.getCell(0));
                    String phonetic = getCellValue(row.getCell(1));
                    String partOfSpeech = getCellValue(row.getCell(2));
                    String definition = getCellValue(row.getCell(3));
                    String example=getCellValue(row.getCell(4));
                    Word w = buildWord(libraryId, text, phonetic, partOfSpeech, definition,example);
                    words.add(w);
                }
                workbook.close();
            }

            // 批量插入单词
            for (Word w : words) {
                wordMapper.insert(w);
            }

            // 更新词库单词数
            library.setWordCount((long)words.size());
            wordLibraryMapper.updateById(library);

            return ImportCustomLibraryResponseDto.builder()
                    .success(true)
                    .libraryId(libraryId)
                    .libraryName(request.getLibraryName())
                    .wordCount(words.size())
                    .msg("导入成功，新增 " + words.size() + " 个单词")
                    .build();
        } catch (Exception e) {
            log.error("导入自定义词库失败:", e);
            throw new RuntimeException("导入文件解析失败：" + e.getMessage());
        }
    }

    /** Excel单元格转字符串工具方法 */
    private String getCellValue(org.apache.poi.ss.usermodel.Cell cell) {
        if (cell == null) return "";
        cell.setCellType(org.apache.poi.ss.usermodel.CellType.STRING);
        return cell.getStringCellValue().trim();
    }

    /** 构建 Word 实体对象 */
    private Word buildWord(String libraryId, String text, String phonetic, String partOfSpeech, String definition,String example) {
        long t = System.currentTimeMillis();
        Word w = new Word();
        w.setId(java.util.UUID.randomUUID().toString());
        w.setLibraryId(libraryId);
        w.setText(text);
        w.setPhonetic(phonetic);
        w.setPartOfSpeech(partOfSpeech);
        w.setDefinition(definition);
        w.setExample(example != null ? example : "");
        w.setPronunciationUrl("");
        w.setCustomFlag(1L);
        w.setCreateTime(t);
        w.setUpdateTime(t);
        w.setDeleteFlag("N");
        return w;
    }

}
		
