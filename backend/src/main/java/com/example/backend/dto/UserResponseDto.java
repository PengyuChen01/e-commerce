package com.example.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * 用户响应 DTO
 * 这个类用于返回给前端，不包含敏感信息（如密码）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private UUID id;
    private String email;
    private String phone;
    private String address;
    private Boolean isActive;
}
