package com.example.demo;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

@Service
public class AsyncTaskService {
    //调用短信验证
    //延时
    //执行成功
    @Async//表示该方法是异步方法，调用时不需要等待完成
    public void sendSMS()throws InterruptedException{
        System.out.println("Sending SMS...");
        System.out.println(LocalDateTime.now().withNano(0)+"开始调用");
        long startTime =System.currentTimeMillis();
        Thread.sleep(5000);
        long endTime =System.currentTimeMillis();
        System.out.println(LocalDateTime.now().withNano(0)+"结束调用");
        System.out.println("总耗时"+(endTime-startTime));
    }
    @Async
    public Future<Integer> sales(String area) throws InterruptedException{
        System.out.println(LocalDateTime.now().withNano(0)+"开始统计"+area+"金额");
        //使用随机数模拟不同的延时
        int time =new Random().nextInt(5)+1;
        long startTime =System.currentTimeMillis();
        Thread.sleep(time*5000);
        long endTime =System.currentTimeMillis();
        System.out.println(LocalDateTime.now().withNano(0)+"结束统计"+area+"金额");
        return  new AsyncResult<Integer>(time+1000);
    }
}
