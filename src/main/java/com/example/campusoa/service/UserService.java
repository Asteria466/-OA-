package com.example.campusoa.service;

import com.example.campusoa.dto.LoginDTO;
import com.example.campusoa.dto.UserDTO;
import com.example.campusoa.entity.User;

import java.util.List;
import java.util.Map;

public interface UserService {
    Map<String, Object> login(LoginDTO loginDTO);
    List<User> getAllUsers();
    User getUserById(Long id);
    User createUser(UserDTO userDTO);
    User updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
    Map<String, Object> changePassword(Long id, String oldPassword, String newPassword);
}
