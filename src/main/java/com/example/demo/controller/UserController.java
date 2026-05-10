package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // 登录页面
    @GetMapping("/login")
    public String loginPage(
            @RequestParam(required = false) String error,
            Model model) {

        if (error != null) {
            model.addAttribute("errorMsg", "用户名或密码错误");
        }
        return "login";
    }

    // 注册页面
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    // 注册处理
    @PostMapping("/register")
    public String register(
            User user,
            @RequestParam String confirmPassword,
            Model model) {

        // 1. 验证密码是否一致
        if (!user.getPassword().equals(confirmPassword)) {
            model.addAttribute("errorMsg", "两次输入的密码不一致");
            model.addAttribute("username", user.getUsername());
            return "register";
        }

        // 2. 验证用户名是否已存在
        if (userService.findByUsername(user.getUsername()) != null) {
            model.addAttribute("errorMsg", "用户名已存在");
            model.addAttribute("username", user.getUsername());
            return "register";
        }

        // 3. 保存用户
        userService.save(user);
        return "redirect:/login";
    }

    // 登录成功后的首页
    @GetMapping("/dashboard")
    public String dashboard() {
        return "index";
    }
}