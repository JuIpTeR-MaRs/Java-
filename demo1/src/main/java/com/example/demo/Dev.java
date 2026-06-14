package com.example.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class Dev implements DBconnect{
    @Override
    public void cinfig(){
        System.out.println("开发环境");
    }
}
