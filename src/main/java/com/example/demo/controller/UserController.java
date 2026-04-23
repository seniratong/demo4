package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    // 构造器注入（不用@Autowired）
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 用户登录接口
    @GetMapping("/login")
    public Result<User> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        User user = userService.login(username, password);
        if (user != null) {
            // 匹配Result新增的双参数方法
            return Result.success("登录成功", user);
        }
        // 匹配Result新增的code+msg双参数失败方法
        return Result.error(401, "用户名或密码错误");
    }

}