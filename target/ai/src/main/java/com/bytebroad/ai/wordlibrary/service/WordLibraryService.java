
/*
@(#) WordLibraryService.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.service;
import com.bytebroad.ai.wordlibrary.dto.*;
/**
 * 词库管理服务接口
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 */
public interface WordLibraryService {
    /**
     * 分页查询词库列表
     *
     * @param request 分页查询请求参数
     * @return 分页查询结果
     */
    PageQueryWordLibrariesResponseDto pageQueryWordLibraries(PageQueryWordLibrariesRequestDto request);
    /**
     * 查看词库详情（含单词列表）
     *
     * @param request 查看词库详情请求参数
     * @return 词库详情及单词列表
     */
    GetLibraryDetailWithWordsResponseDto getLibraryDetailWithWords(GetLibraryDetailWithWordsRequestDto request);
    /**
     * 切换用户当前学习词库
     *
     * @param request 切换词库请求参数
     * @return 切换结果
     */
    SwitchUserCurrentLibraryResponseDto switchUserCurrentLibrary(SwitchUserCurrentLibraryRequestDto request);
    /**
     * 导入自定义词库
     *
     * @param request 导入请求参数（包含词库名称、文件、用户ID等）
     * @return 导入结果（可返回成功标识或新建词库ID）
     */
    ImportCustomLibraryResponseDto importCustomLibrary(ImportCustomLibraryRequestDto request);

}
		
