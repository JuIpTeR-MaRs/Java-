package com.example.war;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class WarApplicationTests {
    @Autowired//用于注入对象值
    private person person;
    @Test
    void contextLoads() {
        System.out.println(person);
    }

}
