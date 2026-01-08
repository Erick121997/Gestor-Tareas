package com.frank.Tareas.Controller;

import com.frank.Tareas.Model.User;
import com.frank.Tareas.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userService.registerUser(user, false);
        return ResponseEntity.ok(savedUser);
    }


    @PostMapping("/register-admin")
    public ResponseEntity<User> registerAdmin(@RequestBody User user) {
        User savedUser = userService.registerUser(user, true);
        return ResponseEntity.ok(savedUser);
    }
}