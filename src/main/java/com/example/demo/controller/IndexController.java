package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    // 首页映射
    @GetMapping("/index")
    public String index() {
        return "index"; // 返回 templates/index.html
    }

    // 根路径也跳转到首页
    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }
}