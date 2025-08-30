package com.theBinaryCafe.theBinaryCafeShop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/binarycafe")
class BinaryCafeShopController {
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to The Binary Cafe Shop!";
    }
}