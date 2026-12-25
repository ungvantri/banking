package com.ungvantri.core_banking.service;

import com.ungvantri.core_banking.dto.response.UserProfileResponse;

public interface AuthService {
    UserProfileResponse getMyAuth();
}
