package com.example.demo;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity//标注该类为实体类
@Table(name="user")
public class user {
    @Id//标注主键
    @GeneratedValue(strategy= GenerationType.IDENTITY)//生成策略为数据库自动生成
    @Column(name="id")
    private Integer id;
    //当前熟悉和数据表的字段之间也要关联
    //1.名称一致
    //2.通过注解@Column
    @Column(name="name")
    private String name;
    @Column(name="age")
    private Integer age;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
