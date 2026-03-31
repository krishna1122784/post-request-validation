package org.example.demo.controller;

import org.example.demo.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping
    public String createUser(@Valid @RequestBody UserDTO user) {
        // Using \n will move the next part of the string to a new line
        return "User Validated: " + user.getName() + "\nEmail: " + user.getEmail();
    }
}