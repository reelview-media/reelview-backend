package com.reelviewmedia.authservice.service.impl;


import com.reelviewmedia.authservice.service.TwilioService;
import com.twilio.Twilio;
import com.twilio.rest.verify.v2.service.Verification;
import com.twilio.rest.verify.v2.service.VerificationCheck;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TwilioServiceImpl implements TwilioService {

    @Value("${twilio.account_sid}")
    private String accountSid;

    @Value("${twilio.auth_token}")
    private String authToken;

    @Value("${twilio.verify_service_sid}")
    private String verifyServiceSid;

    private static final String COUNTRY_CODE= "+91";

    @PostConstruct
    public void init() {
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void sendOtp(String phoneNumber) {
        Verification verification = Verification.creator(
                verifyServiceSid,              // Twilio Verify Service SID
                COUNTRY_CODE + phoneNumber,    // Phone number with country code, e.g., +911234567890
                "sms"                         // Channel: sms or call
        ).create();

        log.info("OTP sent for : {} , status: {}", phoneNumber, verification.getStatus());
    }

    @Override
    public boolean verifyOtp(String phoneNumber, String code) {
        VerificationCheck verificationCheck = VerificationCheck.creator(
                        verifyServiceSid,
                        code)                  // The OTP code user entered
                .setTo(COUNTRY_CODE + phoneNumber)
                .create();

        log.info("OTP verify status: {} for phoneNumber: {} ",verificationCheck.getStatus(), phoneNumber);
        return "approved".equalsIgnoreCase(verificationCheck.getStatus());
    }
}
