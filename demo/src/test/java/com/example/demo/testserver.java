package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment= SpringBootTest.WebEnvironment.NONE)

public class testserver {
    //创建想要测试类的对象
    //调用方法
    @Autowired//将容器中bean注入当前实例中
    private helloserver helloserver;
    @Test
    void Testserver(){
        helloserver.getbyID(12);
    }

}
