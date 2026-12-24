package com.ungvantri.core_banking.dto.response;

import com.ungvantri.core_banking.enums.UserRole;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
    private String id;
    private String username;
    private String fullName;
    private String email;
    private List<UserRole> roles;
}
