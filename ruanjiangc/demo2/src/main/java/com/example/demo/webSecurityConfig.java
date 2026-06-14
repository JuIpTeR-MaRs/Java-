package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration//配置类注解
public class webSecurityConfig {
    @Bean
    public UserDetailsService userDetailsService(){
        //自定义内存算法认证通过InMemoryUserDetailsManager管路
        InMemoryUserDetailsManager user=new InMemoryUserDetailsManager();
        //定义了一个内存身份
        user.createUser(User.withUsername("zhangsan").password("{noop}84916325").roles("ADMIN").build());//noop表示用的是明文密码，不进行加密的密码
        return user;    //将生成的user交给spring容器管理
    }
}
