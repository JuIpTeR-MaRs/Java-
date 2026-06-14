package com.example.demo;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
@Service
@Transactional
@CacheConfig(cacheNames = "student")//统一管理缓存名称

public class BookServiceImpl implements BookService{

    @Autowired

    private StudentRepoistory studentRepoistory;
    @Override
    @Cacheable(key="#id")//标注查询方法的缓存。将id当作key
    public student findById(Integer id) {
       return studentRepoistory.findById(id).get();//通过数据库操作返回一条信息
    }
@CachePut(key="#id")
    @Override
    public student updateById(Integer id, String name) {
        student s=this.findById(id);
        s.setName(name);
        return  studentRepoistory.save(s);
    }
@CacheEvict(key="#id")
    @Override
    public void delById(Integer id) {
        studentRepoistory.deleteById(id);
    }
}
