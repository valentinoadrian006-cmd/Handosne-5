package com.example.spring_mvc_lab.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello","Hello adrian Valentino from model Attribute");
        return "about";
    }
}
