package com.learn.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 文件上传配置（资源/任务附件）
 */
@Configuration
public class FileUploadConfig implements WebMvcConfigurer {
    @Value("${file.upload-path}")
    private String uploadPath;
    @Value("${file.access-path}")
    private String accessPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射文件访问路径
        registry.addResourceHandler(accessPath)
                .addResourceLocations("file:" + uploadPath);
    }
}