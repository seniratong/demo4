package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/login")
    public Map<String, Object> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        User user = userService.login(username, password);
        if (user != null) {
            // 去掉msg: 冗余写法
            return Result.success("登录成功", user);
        }
        // 去掉code:、msg: 冗余写法
        return Result.error(401, "用户名或密码错误");
    }
}