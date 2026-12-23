package com.ungvantri.core_banking.dto.response;

import java.time.LocalDateTime;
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
public class AuditLogResponse {
    private Long id;
    private String actorId;
    private String action;
    private String resourceType;
    private String resourceId;
    private String ipAddress;
    private LocalDateTime createdAt;
}
