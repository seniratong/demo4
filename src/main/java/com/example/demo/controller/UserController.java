package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public Result login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        User user = userService.login(username, password);
        if (user != null) {
            return Result.success("登录成功", user);
        }
        return Result.error(401, "用户名或密码错误");
    }
}