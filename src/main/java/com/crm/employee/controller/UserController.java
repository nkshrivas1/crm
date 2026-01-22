package com.crm.employee.controller;

import com.crm.employee.model.User;
import com.crm.employee.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class UserController {
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    @GetMapping
    public String userSecurity(){
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<body>\n" +
                "\n" +
                "<h1>My First Heading</h1>\n" +
                "<p>My first paragraph.</p>\n" +
                "\n" +
                "</body>\n" +
                "</html>";
    }
    @GetMapping("public/about")
    public String about(){
        return "About public page";
    }
    @GetMapping("admin")
    public ResponseEntity<String> login(){
        System.out.println("login done");

        return ResponseEntity.ok( "login successfully");
    }
    @PostMapping("admin/register")
    public User createUser(@RequestBody User user){
        return customUserDetailsService.createUser(user);
    }
}
