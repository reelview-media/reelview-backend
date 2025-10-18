package com.reelviewmedia.authservice.service;

public interface TwilioService {
    void sendOtp(String phoneNumber);
    boolean verifyOtp(String phoneNumber, String code);
}
