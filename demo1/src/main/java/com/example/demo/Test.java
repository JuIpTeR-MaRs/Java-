package com.example.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class Test implements DBconnect{
    @Override
    public void cinfig(){
        System.out.println("测试环境");
    }
}
