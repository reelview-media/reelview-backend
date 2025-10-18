package com.reelviewmedia.authservice.service.impl;

import com.reelviewmedia.authservice.dto.request.OtpRequestDto;
import com.reelviewmedia.authservice.dto.request.RefreshRequest;
import com.reelviewmedia.authservice.dto.response.AuthResponse;
import com.reelviewmedia.authservice.enums.ProviderType;
import com.reelviewmedia.authservice.model.RefreshToken;
import com.reelviewmedia.authservice.model.UserIdentity;
import com.reelviewmedia.authservice.model.UserProfile;
import com.reelviewmedia.authservice.repository.RefreshTokenRepository;
import com.reelviewmedia.authservice.repository.UserIdentityRepository;
import com.reelviewmedia.authservice.repository.UserProfileRepository;
import com.reelviewmedia.authservice.service.AuthService;
import com.reelviewmedia.authservice.service.TwilioService;
import com.reelviewmedia.authservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserIdentityRepository userIdentityRepository;
    @Autowired
    private UserProfileRepository userProfileRepository;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private TwilioService twilioService;


    @Override
    public AuthResponse requestOtp(OtpRequestDto request) {
        twilioService.sendOtp(request.getPhoneNumber());
        return new AuthResponse(null, null, "OTP sent to " + request.getPhoneNumber());
    }

    // ------------------- VERIFY OTP -------------------
    @Override
    public AuthResponse verifyOtp(OtpRequestDto request) {
        boolean valid = twilioService.verifyOtp(request.getPhoneNumber(), request.getOtpCode());
        if (!valid) throw new RuntimeException("Invalid OTP");

        Optional<UserIdentity> existing = userIdentityRepository
                .findByProviderTypeAndProviderUserId(ProviderType.OTP, request.getPhoneNumber());

        UserProfile profile;
        UserIdentity identity;

        if (existing.isPresent()) {
            identity = existing.get();
            profile = identity.getProfile();
            identity.setLastLoginAt(LocalDateTime.now());
            userIdentityRepository.save(identity);
        } else {
            profile = new UserProfile();
            profile.setName("User-" + request.getPhoneNumber());
            profile = userProfileRepository.save(profile);

            identity = new UserIdentity();
            identity.setProviderType(ProviderType.OTP);
            identity.setProviderUserId(request.getPhoneNumber());
            identity.setPhoneNumber(request.getPhoneNumber());
            identity.setProfile(profile);
            identity = userIdentityRepository.save(identity);
        }

        String accessToken = jwtUtil.generateToken(identity.getId().toString());
        String refreshToken = jwtUtil.generateRefreshToken(identity.getId().toString());

        saveRefreshToken(refreshToken, identity.getId().toString());

        return new AuthResponse(accessToken, refreshToken, "OTP verified successfully");
    }

    // ------------------- REFRESH TOKEN -------------------
    @Override
    public AuthResponse refreshToken(RefreshRequest request) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        String newAccessToken = jwtUtil.generateToken(refreshToken.getUserId());
        return new AuthResponse(newAccessToken, refreshToken.getToken(), "Token refreshed");
    }

    // ------------------- HELPER -------------------
    private void saveRefreshToken(String token, String userId) {
        RefreshToken rt = new RefreshToken();
        rt.setToken(token);
        rt.setUserId(userId);
        rt.setExpiryDate(LocalDateTime.now().plusDays(30));
        refreshTokenRepository.save(rt);
    }
}
