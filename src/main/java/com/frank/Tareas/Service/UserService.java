package com.frank.Tareas.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.frank.Tareas.Model.User;
import com.frank.Tareas.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user, boolean isAdmin) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

     
        if (isAdmin) {
            user.setRole("ADMIN");
        } else {
            user.setRole("USER");
        }

        return userRepository.save(user);
    }
}