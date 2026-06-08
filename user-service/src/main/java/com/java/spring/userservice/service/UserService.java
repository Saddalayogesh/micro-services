package com.java.spring.userservice.service;

import com.java.spring.userservice.dto.request.SignupRequestDto;
import com.java.spring.userservice.dto.response.UserResponseDto;
import com.java.spring.userservice.dto.request.UserRequestDto;
import com.java.spring.userservice.dto.response.UserStatusRequestDto;
import com.java.spring.userservice.entity.User;
import com.java.spring.userservice.exceptions.UserExistsException;
import com.java.spring.userservice.exceptions.UserNotFoundException;

import java.util.List;

public interface UserService {
    UserResponseDto save(SignupRequestDto userRequestDto) throws UserExistsException;
    User findByEmail(String email) throws UserNotFoundException;
    UserResponseDto update(UserRequestDto userRequestDto) throws UserNotFoundException;
    List<UserResponseDto> findAll();
    UserResponseDto findById(int id) throws UserNotFoundException;
    void delete(int id) throws UserNotFoundException;
    boolean updateStatus(int id, UserStatusRequestDto userStatusRequestDto) throws UserNotFoundException;
    boolean existsByEmail(String email);
}