package com.example.session18_bai4.service;

import com.example.session18_bai4.entity.Role;
import com.example.session18_bai4.entity.User;

public interface UserService {

    User updateRole(Long id, Role role);

    User getCurrentUser();
}