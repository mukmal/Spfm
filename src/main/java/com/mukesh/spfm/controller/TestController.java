package com.mukesh.spfm.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/admin-test")
    public String adminTest() {
        return "Only ADMIN can see this!";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/admin/test")
    public String adminOnly() {
        return "Admin Access Granted";
    }

    @GetMapping("/api/test")
    public String test() {
        return "You are authenticated!";
    }

}