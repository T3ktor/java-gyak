package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/uzenetek")
    public String uzenetekPlaceholder() {
        return "uzenetek";
    }

    @GetMapping("/crud")
    public String crudPlaceholder() {
        return "crud";
    }
}
