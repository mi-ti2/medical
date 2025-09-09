package com.example.controller;

import com.example.domian.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @PostMapping()
    public User save(@RequestBody User user){
        System.out.println(user);
        return user ;
    }

    @GetMapping("/{username}/{password}")
    public User getUser(@PathVariable String username,@PathVariable String password){
        return new User(username,password);
    }





}
