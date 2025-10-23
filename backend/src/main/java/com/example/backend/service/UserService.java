package com.example.backend.service;

import com.example.backend.dto.UserRegistrationDto;
import com.example.backend.dto.UserResponseDto;
import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 用户服务层
 * 处理用户相关的业务逻辑
 */
@Service
@RequiredArgsConstructor  // Lombok 自动生成构造函数注入
public class UserService {

    private final UserRepository userRepository;

    /**
     * 用户注册
     * @param dto 注册信息
     * @return 创建的用户信息
     */
    @Transactional
    public UserResponseDto registerUser(UserRegistrationDto dto) {
        // 1. 检查邮箱是否已存在
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists: " + dto.getEmail());
        }

        // 2. 创建新用户
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());  // TODO: 后续需要加密密码
        user.setPhone(dto.getPhone());
        user.setAddress(dto.getAddress());
        user.setIsActive(true);

        // 3. 保存到数据库
        User savedUser = userRepository.save(user);

        // 4. 转换成 DTO 返回
        return convertToDto(savedUser);
    }

    /**
     * 获取所有用户
     */
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * 根据 ID 获取用户
     */
    public UserResponseDto getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return convertToDto(user);
    }

    /**
     * 将 Entity 转换为 DTO
     */
    private UserResponseDto convertToDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setAddress(user.getAddress());
        dto.setIsActive(user.getIsActive());
        return dto;
    }
}
