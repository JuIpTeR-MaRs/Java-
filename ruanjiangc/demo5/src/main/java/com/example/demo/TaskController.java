package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.concurrent.Future;

@RestController
public class TaskController {
    @Autowired
    private AsyncTaskService asyncTaskService;
    @RequestMapping("/send")
    public String send() throws  InterruptedException
    {
        asyncTaskService.sendSMS();
        return LocalDateTime.now().withNano(0)+"成功调用";
    }
    @RequestMapping("/sale")
    public String sales()throws Exception{
        long startTime =System.currentTimeMillis();
        Future<Integer> f1 = asyncTaskService.sales("北京");
        Future<Integer> f2 = asyncTaskService.sales("广州");
        long et =System.currentTimeMillis();
        long endTime =System.currentTimeMillis();
        System.out.println("总共"+et+"金额"+"耗时"+(et-startTime));
        return  LocalDateTime.now().withNano(0)+"成功统计";
    }
}
