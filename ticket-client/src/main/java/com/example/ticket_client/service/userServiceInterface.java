package com.example.ticket_client.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-client")
public interface userServiceInterface {
    @GetMapping("/api/user/{userId}")
    String getUserById(@PathVariable("userId") String userId);
}
