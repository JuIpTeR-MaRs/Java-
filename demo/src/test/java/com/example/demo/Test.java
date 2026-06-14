package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT) //随机端口服务器 //用于修饰单元测试类:四个属性可以设置webEn设置webw环境
@AutoConfigureMockMvc//web虚拟调用功能
public class Test {
    @org.junit.jupiter.api.Test
    void testweb(@Autowired MockMvc mvc)throws Exception{
        //创建虚拟请求，访问对应路由 /hello
        MockHttpServletRequestBuilder buider= MockMvcRequestBuilders.get("/hello");
        //执行刚设置的请求

        mvc.perform(buider);

    }
}
