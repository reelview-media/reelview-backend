package com.reelviewmedia.authservice.service;

import com.reelviewmedia.authservice.dto.request.OtpRequestDto;
import com.reelviewmedia.authservice.dto.request.RefreshRequest;
import com.reelviewmedia.authservice.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse requestOtp(OtpRequestDto request);
    AuthResponse verifyOtp(OtpRequestDto request);
    AuthResponse refreshToken(RefreshRequest request);
}
