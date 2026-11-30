package com.packtpub.restapp;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class HomeController {

    @GetMapping
    public Map<Integer, String> getAllUsers() {
        Map<Integer, String> users = new LinkedHashMap<>();

        users.put(101, "David");
        users.put(102, "John");
        users.put(103, "Kevin");

        return users;
    }
}
