package com.frank.Tareas.Controller;

import com.frank.Tareas.Model.Task;
import com.frank.Tareas.Service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    /**
     * Crear una nueva tarea para un usuario
     */
    @PostMapping("/user/{userId}")
    public ResponseEntity<Task> createTask(
            @PathVariable Long userId,
            @RequestBody Task task
    ) {
        Task savedTask = taskService.saveTask(task, userId);
        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }

    /**
     * Obtener todas las tareas de un usuario
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(taskService.getTasksByUser(userId));
    }

    /**
     * Marcar una tarea como completada
     */
    @PutMapping("/{taskId}/complete")
    public ResponseEntity<Task> completeTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.completeTask(taskId));
    }

    /**
     * Eliminar una tarea
     */
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }
}
