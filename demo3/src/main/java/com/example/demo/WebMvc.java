package com.example.demo;

import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

public class WebMvc implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry){
        registry.addResourceHandler("/backen/**").addResourceLocations("classpath:/backen/");
        //addResourceHandlers设置访问路径
        //addResourceLocations设置资源目录
    }
}
