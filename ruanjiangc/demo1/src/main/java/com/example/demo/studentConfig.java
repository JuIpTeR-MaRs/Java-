package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class studentConfig {
    @Autowired
    private BookService bookService;
   @RequestMapping("/find/{id}")
    public student findById(@PathVariable Integer id){
        return bookService.findById(id);
    }
    @RequestMapping("update/{id}/{name}")
    public student uodateById(@PathVariable Integer id,@PathVariable String name){
       return bookService.updateById(id,name);
    }
    @RequestMapping("delete/{id}")
    public void delById(@PathVariable Integer id){
       bookService.delById(id);
    }
}
