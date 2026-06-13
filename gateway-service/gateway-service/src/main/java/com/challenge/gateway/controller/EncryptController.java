package com.challenge.gateway.controller;


import org.springframework.web.bind.annotation.*;

import com.challenge.gateway.util.AesUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/aes")
@RequiredArgsConstructor
public class EncryptController {

    private final AesUtil aesUtil;

    @GetMapping("/encrypt")
    public String encrypt(
            @RequestParam String text) {

        return aesUtil.encrypt(text);
    }
}