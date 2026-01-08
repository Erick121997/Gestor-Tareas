package com.frank.Tareas.Controller;

import com.frank.Tareas.Model.Task;
import com.frank.Tareas.Model.User;
import com.frank.Tareas.Repository.UserRepository;
import com.frank.Tareas.Service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class TaskViewController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    
    @GetMapping("/tasks")
    public String showTasks(Authentication authentication, Model model) {

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("tasks", taskService.getTasksByUser(user.getId()));

        model.addAttribute("isAdmin", "ADMIN".equals(user.getRole()));

        model.addAttribute("task", new Task());

        return "tasks"; 
    }

 
    @PostMapping("/tasks")
    public String createTaskFromForm(
            @ModelAttribute Task task,
            Authentication authentication
    ) {
        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

     
        taskService.saveTask(task, user.getId());

        return "redirect:/tasks";
    }
}
