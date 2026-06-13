package com.challenge.gateway.service.impl;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.challenge.gateway.client.ProcessorFeignClient;
import com.challenge.gateway.dto.request.LoginRequest;
import com.challenge.gateway.dto.response.LoginResponse;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private ProcessorFeignClient processorFeignClient;

    @InjectMocks
    private AuthServiceImpl service;

    @Test
    void login_shouldReturnValidLoginResponse() {

        LoginRequest request =
                new LoginRequest("admin", "admin123");

        LoginResponse expectedResponse =
                new LoginResponse(true, "Login correcto");

        when(processorFeignClient.validateUser(request))
                .thenReturn(expectedResponse);

        LoginResponse response =
                service.login(request);

        assertNotNull(response);
        assertTrue(response.valid());
        assertEquals("Login correcto", response.message());

        verify(processorFeignClient).validateUser(request);
    }
}