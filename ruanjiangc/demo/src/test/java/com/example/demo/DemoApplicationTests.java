package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.EnableLoadTimeWeaving;
import org.springframework.data.redis.core.BoundGeoOperations;
import org.springframework.data.redis.core.BoundHashOperations;
import org.springframework.data.redis.core.BoundListOperations;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class DemoApplicationTests {
    @Autowired
    private UserResp userResp;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    void contextLoads() {
        User user=new User(1,"eqq");
        userResp.save(user);
        Optional<User>u=userResp.findById(1);
        System.out.println(u);

    }
    @Test
    void Stringtest(){
        stringRedisTemplate.boundValueOps("name").set("li");
        String name =stringRedisTemplate.boundValueOps("name").get();
        System.out.println(name);
    }
    @Test
    void ListTest(){
        BoundListOperations<String,String> hobby= stringRedisTemplate.boundListOps("hobbby");
        //在绑定的键中插入值
        //list双向链表值
        hobby.leftPush("read");
        hobby.rightPush("eat");
        List<String> hobb=hobby.range(0,1);//(获取的shoul首位,截至)
        System.out.println(hobb);

    }
    @Test
    void hashTest(){
        BoundHashOperations<>
        hashname 是 aaa

    }
}
