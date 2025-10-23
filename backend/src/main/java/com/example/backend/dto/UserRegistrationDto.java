package com.example.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户注册请求 DTO
 * 这个类用于接收前端发来的注册数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRegistrationDto {

    private String email;
    private String password;
    private String phone;
    private String address;
}
