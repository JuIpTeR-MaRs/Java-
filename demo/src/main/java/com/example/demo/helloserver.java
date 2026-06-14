package com.example.demo;

import org.springframework.stereotype.Service;

@Service//表示是servicer层
public class helloserver {
    public void getbyID(Integer id){
        System.out.println("get id:"+id);
    }
}
