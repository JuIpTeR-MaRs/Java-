package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import javax.sql.DataSource;

@Configuration
public class WebSecurityConfig {
    @Autowired
    private DataSource dataSource;
    //数据密码编译器
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
        //BCryptPasswordEncoder有很多的密码编译器
    }
    @Bean
    public UserDetailsService userDetailsService(){
        String userSQL="SELECT * "+" FROM user WHERE username=?";
        String  autSQL ="SELECT u.username,p.authority "+" FROM user u,priv p,user_priv up "+" WHERE up.user_id=u.id AND up.priv_id=p.id AND u.username=?";
        JdbcUserDetailsManager users=new JdbcUserDetailsManager();
        users.setDataSource(dataSource);
        users.setUsersByUsernameQuery(userSQL);
        users.setAuthoritiesByUsernameQuery(autSQL);
        return users;
    }

}
