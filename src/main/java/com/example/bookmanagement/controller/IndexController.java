package com.example.bookmanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 */
@Controller
public class IndexController {

    /**
     * 首页重定向到图书列表
     */
    @GetMapping("/")
    public String index() {
        return "redirect:/book/list";
    }
}

