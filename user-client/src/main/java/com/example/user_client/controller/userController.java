package com.example.user_client.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class userController {

    @GetMapping("/{userId}")
    public String getUserInfo(@PathVariable("userId") String userId) {
        return "Name: HAU or GHOST = " + userId;
    }
}