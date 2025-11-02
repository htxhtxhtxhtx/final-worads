/*
@(#) ImportCustomLibraryRequestDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.wordlibrary.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * 导入自定义词库请求参数
 *
 * @author lism
 * @version 1.0.0-SNAPSHOT
 */
@Data
@ApiModel(description = "导入自定义词库请求参数")
public class ImportCustomLibraryRequestDto {

    /**
     * 词库名称
     */
    @ApiModelProperty(value = "词库名称", required = true, notes = "用户自定义词库名称")
    private String libraryName;

    /**
     * 文件类型（txt 或 excel）
     */
    @ApiModelProperty(value = "文件类型", required = true, notes = "文件类型：txt 或 excel")
    private String fileType;

    /**
     * 上传文件（MultipartFile）
     */
    @ApiModelProperty(value = "词库文件", required = true, notes = "上传的词库文件")
    private MultipartFile file;

    @ApiModelProperty(value = "默认例句（可选）")
    private String example;

    /**
     * 用户ID
     */
    @ApiModelProperty(value = "用户ID", required = true, notes = "词库所属用户ID")
    private String userId;
}