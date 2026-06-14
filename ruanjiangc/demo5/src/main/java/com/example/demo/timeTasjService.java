package com.example.demo;

import org.springframework.scheduling.annotation.Scheduled;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class timeTasjService {
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private Integer count=1;
    private Integer count2=1;
    private Integer count3=1;
    @Scheduled(fixedDelay=2000)
    public void fixedRarte(){
        System.out.println("第"+count+"次执行，时间为"+ LocalDateTime.now().format(dtf));
        count++;
    }
    @Scheduled(fixedDelay=2000)
    public void fixedRate(){
        System.out.println("Delay第"+count2+"次执行，时间为"+ LocalDateTime.now().format(dtf));
        count2++;
    }
    @Scheduled(cron = "* * * * * ?")
    public void cron(){
        System.out.println("cron第"+count3+"次执行，时间为"+ LocalDateTime.now().format(dtf));
        count3++;
    }
}
