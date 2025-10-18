package com.reelviewmedia.authservice.model;

import com.reelviewmedia.authservice.enums.ProviderType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_identity")
@Data
public class UserIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private ProviderType providerType;
    private String providerUserId; // Google sub or phone
    private String email;
    private String phoneNumber;
    @ManyToOne
    @JoinColumn(name="profile_id")
    private UserProfile profile;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime lastLoginAt = LocalDateTime.now();
    private Boolean isActive = true;
}

