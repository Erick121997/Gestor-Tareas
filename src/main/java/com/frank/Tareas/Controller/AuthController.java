package com.frank.Tareas.Controller;

import com.frank.Tareas.Model.Task;
import com.frank.Tareas.Model.User;
import com.frank.Tareas.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    
    @GetMapping("/")
    public String index() {
        return "login"; 
    }

    
    @GetMapping("/login")
    public String login() {
        return "login"; 
    }

    
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register"; 
    }

    
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) boolean admin) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        userService.registerUser(user, admin);

      
        return "redirect:/login?registered";
    }

}
