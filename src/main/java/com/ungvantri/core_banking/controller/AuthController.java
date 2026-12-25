package com.ungvantri.core_banking.controller;

import com.ungvantri.core_banking.dto.response.ApiResponse;
import com.ungvantri.core_banking.dto.response.UserProfileResponse;
import com.ungvantri.core_banking.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class AuthController {
    @Autowired
    private AuthService authService;

    @GetMapping("/auth/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> getMyAuth() {
        UserProfileResponse userProfileResponse = authService.getMyAuth();
        ApiResponse<UserProfileResponse> result = ApiResponse.<UserProfileResponse>builder()
                .success(true)
                .message("Lấy thông tin cá nhân thành công!")
                .data(userProfileResponse)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}
