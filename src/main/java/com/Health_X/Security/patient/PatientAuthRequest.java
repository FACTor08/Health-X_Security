package com.Health_X.Security.patient;

import lombok.Builder;

@Builder
public record PatientAuthRequest(
        String email,
        String password,
        String confirmPassword
) {
}
