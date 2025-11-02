//package com.bytebroad.ai.config;//package com.bytebroad.ai.config;
////
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
///**
// * WebMvcConfig
// * 用于配置静态资源映射，让 uploads 文件夹可以被直接访问。
// */
//@Configuration
//public class WebMvcConfig implements WebMvcConfigurer {
//
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 映射 http://localhost:8088/uploads/** 到本地磁盘 C:/uploads/
//        registry.addResourceHandler("/uploads/**")
//                .addResourceLocations("file:C:/uploads/");
//    }
//}
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration
//public class WebMvcConfig implements WebMvcConfigurer {
//
//    @Value("${avatar.upload-path}")
//    private String uploadPath;  // 本地存储路径：/opt/app/avatars/
//
//    @Value("${avatar.access-path}")
//    private String accessPath;  // URL路径前缀：/avatars/**
//
//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 关键：将URL路径映射到本地存储路径
//        registry.addResourceHandler(accessPath)
//                .addResourceLocations("file:" + uploadPath);
//        // 例如：访问 http://localhost:8088/avatars/123.jpg → 对应本地 /opt/app/avatars/123.jpg
//    }
//}

package com.bytebroad.ai.config;  // 必须在主启动类的子包下（如 com.bytebroad.ai 下）

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration  // 必须加此注解，让Spring识别为配置类
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${avatar.upload-path}")
    private String uploadPath;  // 读取配置的本地文件路径

    @Value("${avatar.access-path}")
    private String accessPath;  // 读取配置的URL前缀

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 核心：将 URL 前缀 /avatars/** 映射到本地文件路径（必须加 file: 前缀）
        String resourceLocation = "file:" + uploadPath;

        // 打印映射关系（启动时查看控制台，确认路径正确）
        System.out.println("静态资源映射：" + accessPath + " → " + resourceLocation);

        registry.addResourceHandler(accessPath)
                .addResourceLocations(resourceLocation)
                .setCachePeriod(0);  // 开发环境禁用缓存，避免旧图干扰
    }
}
