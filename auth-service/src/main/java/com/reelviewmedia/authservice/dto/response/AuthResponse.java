package com.reelviewmedia.authservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response returned by AuthService after login or token refresh
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;   // JWT access token
    private String refreshToken;  // JWT refresh token
    private String message;       // Optional message (e.g., "OTP verified", "Google login successful")
}
