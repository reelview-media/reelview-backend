package com.reelviewmedia.authservice.repository;

import com.reelviewmedia.authservice.enums.ProviderType;
import com.reelviewmedia.authservice.model.UserIdentity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    Optional<UserIdentity> findByProviderTypeAndProviderUserId(ProviderType providerType, String providerUserId);
}
