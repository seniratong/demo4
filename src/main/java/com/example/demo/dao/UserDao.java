package com.example.demo.dao;

import com.example.demo.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDao {

    // 根据用户名查询用户
    User findByUsername(String username);
}