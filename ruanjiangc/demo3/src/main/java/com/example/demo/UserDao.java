package com.example.demo;

import ch.qos.logback.core.model.INamedModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDao {
    @Autowired
    JdbcTemplate jdbcTemplate;//该类进行数据库的操作
    //查询用户信息
    public UserDTO getUserByUsername(String username){
        String SQL="SELECT * "+" FROM user WHERE username=?";
        //连接数据库查询用户
        List<UserDTO> list  =jdbcTemplate.query(SQL,new BeanPropertyRowMapper<>(UserDTO.class),username);
        if(list !=null&&list.size()==1){//查询到数据且记录只有一个
            return list.get(0);
        }
        return null ;
    }
    //查询权限
    public List<String>findPrivilegesByuserId(Integer userid){
        String sql="SELECT u.username,p.authority "+" FROM user u,priv p,user_priv up "+" WHERE up.user_id=u.id AND up.priv_id=p.id AND u.username=?";
        List<Privilege> list  =jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Privilege.class),userid);
        List<String> pri=new ArrayList<>();
        list.forEach(privilege -> pri.add(privilege.getAuthority()));
        return pri;
    }
}
