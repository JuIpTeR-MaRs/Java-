package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//指定当前类是控制器组件
public class hello {
    //用注解指定路由
    @GetMapping("/hello")//指定get访问
    public String hello(){
        return "hello ";
    }
}
