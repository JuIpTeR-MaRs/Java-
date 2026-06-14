package com.example.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class Dev implements DBconnect{
    @Override
    public void Config() {
        System.out.println("Dev");
    }
}
