package com.example.campusoa.service.impl;

import com.example.campusoa.dto.LoginDTO;
import com.example.campusoa.dto.UserDTO;
import com.example.campusoa.entity.User;
import com.example.campusoa.repository.UserRepository;
import com.example.campusoa.service.UserService;
import com.example.campusoa.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Map<String, Object> login(LoginDTO loginDTO) {
        Map<String, Object> result = new HashMap<>();

        Optional<User> userOptional = userRepository.findByUsername(loginDTO.getUsername());

        if (userOptional.isEmpty()) {
            result.put("code", 400);
            result.put("msg", "账号不存在");
            return result;
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            result.put("code", 400);
            result.put("msg", "密码错误");
            return result;
        }

        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());

        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("name", user.getName());
        data.put("role", user.getRole());
        data.put("token", token);

        result.put("code", 200);
        result.put("msg", "登录成功");
        result.put("data", data);

        return result;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User createUser(UserDTO userDTO) {
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            throw new IllegalArgumentException("账号已存在");
        }

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setName(userDTO.getName());
        user.setRole(userDTO.getRole() != null ? userDTO.getRole() : "学生");
        user.setPhone(userDTO.getPhone());
        user.setEmail(userDTO.getEmail());
        user.setDepartment(userDTO.getDepartment());

        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, UserDTO userDTO) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("用户不存在");
        }

        User user = userOptional.get();
        user.setUsername(userDTO.getUsername());
        user.setName(userDTO.getName());
        user.setRole(userDTO.getRole());
        user.setPhone(userDTO.getPhone());
        user.setEmail(userDTO.getEmail());
        user.setDepartment(userDTO.getDepartment());

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("用户不存在");
        }
        userRepository.deleteById(id);
    }

    @Override
    public Map<String, Object> changePassword(Long id, String oldPassword, String newPassword) {
        Map<String, Object> result = new HashMap<>();

        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            result.put("code", 400);
            result.put("msg", "用户不存在");
            return result;
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            result.put("code", 400);
            result.put("msg", "原密码错误");
            return result;
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        result.put("code", 200);
        result.put("msg", "密码修改成功");

        return result;
    }
}
