package com.example.session18_bai4.controller;

import com.example.session18_bai4.entity.Role;
import com.example.session18_bai4.entity.User;
import com.example.session18_bai4.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PutMapping("/{id}/role")
    public User updateRole(
            @PathVariable Long id,
            @RequestParam Role role) {

        return userService.updateRole(id, role);
    }

    @GetMapping("/me")
    public User me() {
        return userService.getCurrentUser();
    }
}