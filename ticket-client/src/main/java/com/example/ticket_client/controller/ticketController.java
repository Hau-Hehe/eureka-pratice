package com.example.ticket_client.controller;

import com.example.ticket_client.service.userServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ticket")
public class ticketController {

    @Autowired
    private userServiceInterface userServiceInterface;

    @GetMapping("/{ticketId}/user/{userId}")
    public String getTicketInfo(
            @PathVariable("ticketId") String ticketId,
            @PathVariable("userId") String userId
            ) {
        String userInfo = userServiceInterface.getUserById(userId);
        return "TICKET: WITH ID = " + ticketId + " " + userInfo;
    }
}