package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository//通过注解标注
public interface UserRespos extends JpaRepository<user,Integer> {
    user findByIdAndName(Integer id, String name);
    //通过命名规则定义方法
    user findByAgeOrId(Integer age, Integer id);
    //通过注解的形式定义方法
    //@Query在这个注解中写入JPQL(查询语言)  和sql语句区别为：sql使用表中字段查询 JPQL使用实体类和实体类中的属性进行查询
}
