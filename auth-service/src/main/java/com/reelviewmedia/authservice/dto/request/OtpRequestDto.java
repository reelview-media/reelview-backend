package com.reelviewmedia.authservice.dto.request;

import lombok.Data;

@Data
public class OtpRequestDto {
    private String phoneNumber;
    private String otpCode;
}
