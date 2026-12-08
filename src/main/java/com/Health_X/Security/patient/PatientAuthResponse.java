package com.Health_X.Security.patient;

import lombok.Builder;

@Builder
public record PatientAuthResponse (
        String id,
        String email,
        String role
) {
}
