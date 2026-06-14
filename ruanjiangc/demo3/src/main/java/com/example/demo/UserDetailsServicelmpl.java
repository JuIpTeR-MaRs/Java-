package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServicelmpl implements UserDetailsService {
    @Autowired
    private  UserDao userDao;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDTO userDTO=userDao.getUserByUsername(username);
        if (userDTO==null){
            return null;//查询不到
        }
        //查询到，根据用户id确认权限
        List<String> pri=userDao.findPrivilegesByuserId(userDTO.getId());
        String[] priArray=new String[pri.size()];
        pri.toArray(priArray);//将查询到的数据转换成了数组
        UserDetails userDetails= User.withUsername(userDTO.getUsername()).password((userDTO.getPassword())).authorities(priArray).build();

        return userDetails;

    }



}
