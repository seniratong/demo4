package com.example.demo.dao;

import com.example.demo.entity.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl implements UserDao {

    @Override
    public User findByUsername(String username) {
        // 模拟从数据库查询用户
        if ("admin".equals(username)) {
            // 标准Java构造，直接传参，不要加username:/password:
            return new User("admin", "123456");
        }
        return null;
    }
}