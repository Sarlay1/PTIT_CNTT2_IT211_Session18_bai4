package com.example.session18_bai4.service;

import com.example.session18_bai4.entity.Role;
import com.example.session18_bai4.entity.User;
import com.example.session18_bai4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User updateRole(Long id, Role role) {

        User user = userRepository
                .findById(id)
                .orElseThrow();

        user.setRole(role);

        return userRepository.save(user);
    }

    @Override
    public User getCurrentUser() {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository
                .findByUsername(username)
                .orElseThrow();
    }
}