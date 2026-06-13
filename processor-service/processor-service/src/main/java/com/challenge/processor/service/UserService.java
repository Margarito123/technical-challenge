package com.challenge.processor.service;


import com.challenge.processor.dto.request.LoginRequest;
import com.challenge.processor.dto.response.LoginResponse;

public interface UserService {

    LoginResponse validate(LoginRequest request);
}