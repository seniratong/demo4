package com.example.demo.service.impl;

import com.example.demo.dao.UserDao;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public User login(String username, String password) {
        // 1. 根据用户名查用户
        User user = userDao.findByUsername(username);
        // 2. 非空判断 + 密码严格比对（区分大小写）
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}