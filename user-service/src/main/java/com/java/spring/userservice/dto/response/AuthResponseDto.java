package com.java.spring.userservice.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponseDto {
    String accessToken;

    String refreshToken;

    UserResponseDto user;
}