package com.reelviewmedia.authservice.controller;

import com.reelviewmedia.authservice.dto.request.OtpRequestDto;
import com.reelviewmedia.authservice.dto.request.RefreshRequest;
import com.reelviewmedia.authservice.dto.response.AuthResponse;
import com.reelviewmedia.authservice.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/otp/request")
    public AuthResponse requestOtp(@RequestBody OtpRequestDto request) {
        return authService.requestOtp(request);
    }

    @PostMapping("/otp/verify")
    public AuthResponse verifyOtp(@RequestBody OtpRequestDto request) {
        return authService.verifyOtp(request);
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(@RequestBody RefreshRequest request) {
        return authService.refreshToken(request);
    }
}

