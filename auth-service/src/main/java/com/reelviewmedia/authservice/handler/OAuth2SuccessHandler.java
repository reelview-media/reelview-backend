package com.reelviewmedia.authservice.handler;


import com.reelviewmedia.authservice.enums.ProviderType;
import com.reelviewmedia.authservice.model.UserIdentity;
import com.reelviewmedia.authservice.model.UserProfile;
import com.reelviewmedia.authservice.repository.UserIdentityRepository;
import com.reelviewmedia.authservice.repository.UserProfileRepository;
import com.reelviewmedia.authservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final UserIdentityRepository userIdentityRepository;
    private final UserProfileRepository userProfileRepository;
    private final JwtUtil jwtUtil;
    private final String FRONTEND_REDIRECT = "http://localhost:3000/auth/success"; // or from properties

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException {
        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();
        String sub = oauth2User.getAttribute("sub");
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        String picture = oauth2User.getAttribute("picture");

        UserIdentity identity = userIdentityRepository.findByProviderTypeAndProviderUserId(ProviderType.GOOGLE, sub)
                .orElseGet(() -> {
                    UserProfile profile = new UserProfile();
                    profile.setName(name);
                    profile.setProfileImageUrl(picture);
                    profile = userProfileRepository.save(profile);

                    UserIdentity u = new UserIdentity();
                    u.setProviderType(ProviderType.GOOGLE);
                    u.setProviderUserId(sub);
                    u.setEmail(email);
                    u.setProfile(profile);
                    return userIdentityRepository.save(u);
                });

        identity.setLastLoginAt(LocalDateTime.now());
        userIdentityRepository.save(identity);

        String token = jwtUtil.generateToken(identity.getId().toString());

        // Redirect to frontend with token as query param (frontend should read and store)
        response.sendRedirect(FRONTEND_REDIRECT + "?token=" + token);
    }
}

