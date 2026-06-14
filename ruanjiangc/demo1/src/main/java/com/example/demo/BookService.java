package com.example.demo;

public interface BookService {
    public student findById(Integer id);
    public student updateById(Integer id,String name);
    public void delById(Integer id);
}
