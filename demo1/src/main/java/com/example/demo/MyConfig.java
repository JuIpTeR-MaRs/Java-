package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration//将类定义为配置类，在系统运行时自动扫描运行
public class MyConfig {
    @Bean//将该对象创建并保存
    public User test(){
       return new User();
    }
    @Bean
    public myservice test1(){
        return new myservice();//返回了两个对象
    }
    @Bean("FS")//需要为其设置bean名称，只后的url地址就是bean名称/
    public FirstServlet firstServlet(){
        return new FirstServlet();
    }
    @Bean("Ss")//http://localhost/Ss/
    public SecondServlet secondServlet(){
        return new SecondServlet();
    }
}
//编写两个servlet文件
//在mycobfig中创建组件配置，即方法，在该方法中返回该servlet创建对象
//运行启动类后，在对应url页面中显示servlet响应信息