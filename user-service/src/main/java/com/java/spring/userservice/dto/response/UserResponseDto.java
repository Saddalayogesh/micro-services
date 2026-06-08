package com.java.spring.userservice.dto.response;

import com.java.spring.userservice.enums.Role;
import com.java.spring.userservice.enums.Status;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDto {
    private int id;
    private String name;
    private String email;
    private Role role;
    private Status status;
}