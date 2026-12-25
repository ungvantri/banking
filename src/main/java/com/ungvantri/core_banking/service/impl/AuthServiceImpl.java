package com.ungvantri.core_banking.service.impl;

import com.ungvantri.core_banking.dto.response.UserProfileResponse;
import com.ungvantri.core_banking.enums.UserRole;
import com.ungvantri.core_banking.service.AuthService;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public UserProfileResponse getMyAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Jwt jwt = (Jwt) auth.getPrincipal();
        String id = jwt.getSubject();
        String username = jwt.getClaimAsString("preferred_username");
        String fullName = jwt.getClaimAsString("name");
        String email = jwt.getClaimAsString("email");
        List<UserRole> roles = auth.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .map(role -> UserRole.valueOf(role))
                .toList();
        return UserProfileResponse.builder()
                .id(id)
                .username(username)
                .fullName(fullName)
                .email(email)
                .roles(roles)
                .build();
    }
}
