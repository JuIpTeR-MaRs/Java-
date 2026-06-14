package com.example.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class test implements DBconnect{
    @Override
    public void Config() {
        System.out.println("test");
    }
}
