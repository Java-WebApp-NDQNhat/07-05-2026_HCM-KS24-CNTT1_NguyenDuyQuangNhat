package com.re._7052026_hcmks24cntt1_nguyenduyquangnhat.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({"", "/"})
    public String getHome() {
        return "home";
    }
}
