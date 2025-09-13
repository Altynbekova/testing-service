package com.altynbekova.top.practice.testingservice.controller;

import com.altynbekova.top.practice.testingservice.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails principal, Model model){
        model.addAttribute("principal", principal);
//        model.addAttribute("userDetails", (UserDetails)principal);
        return "user/profile";
    }}
