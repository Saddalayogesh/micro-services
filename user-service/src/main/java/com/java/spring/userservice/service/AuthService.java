package com.java.spring.userservice.service;


import com.java.spring.userservice.dto.response.AuthResponseDto;
import com.java.spring.userservice.dto.request.LoginRequestDto;
import com.java.spring.userservice.dto.request.SignupRequestDto;
import com.java.spring.userservice.dto.response.UserResponseDto;
import com.java.spring.userservice.exceptions.InvalidCredentialsException;
import com.java.spring.userservice.exceptions.UserExistsException;
import com.java.spring.userservice.exceptions.UserNotFoundException;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException;
    UserResponseDto signup(SignupRequestDto signupRequestDto) throws UserExistsException;
}