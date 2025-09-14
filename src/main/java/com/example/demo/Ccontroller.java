package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class Ccontroller {
    @GetMapping("/get")
    public String doGet() {
        return "hey, guys  whats going on ";
    }

    @PostMapping("/post")
    public String doPost() {
        return "hey, guys  whats going on ";
    }
    
    
}
