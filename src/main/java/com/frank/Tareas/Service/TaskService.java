package com.frank.Tareas.Service;

import com.frank.Tareas.Model.Task;
import com.frank.Tareas.Model.User;
import com.frank.Tareas.Repository.TaskRepository;
import com.frank.Tareas.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;


    public Task saveTask(Task task, Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

      
        if (!"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("Solo un ADMIN puede crear tareas");
        }

        task.setOwner(user);
        return taskRepository.save(task);
    }

    
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByOwnerId(userId);
    }


    public Task completeTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        task.setCompleted(true);
        return taskRepository.save(task);
    }


    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}