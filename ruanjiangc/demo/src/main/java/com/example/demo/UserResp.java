package com.example.demo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserResp extends CrudRepository<User,Integer> {//<要使用的实体类，标识属性的数据类型>

}
