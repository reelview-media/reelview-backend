package com.reelviewmedia.authservice.dto.request;

import lombok.Data;

@Data
public class RefreshRequest {
    private String refreshToken;
}
