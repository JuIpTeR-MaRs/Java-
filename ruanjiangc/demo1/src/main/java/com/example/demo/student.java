package com.example.demo;//映射数据库表

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

@Entity//实体类
@Table(name="student")//指定数据表

public class student {
    @Id//主键
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name="age")
    private int age;

    public student() {

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }


}
