package com.davi.dev.projeto.spring.controller;

import com.davi.dev.projeto.spring.model.User;
import com.davi.dev.projeto.spring.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;
    public UserController(UserService service){
        this.service=service;
    }
    @GetMapping
    public List<User> findAll() {
        return service.findAll();
    }
    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);
    }
}
