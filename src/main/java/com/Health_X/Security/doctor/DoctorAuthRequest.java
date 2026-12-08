package com.Health_X.Security.doctor;

import lombok.Builder;

@Builder
public record DoctorAuthRequest(
         String email,
         String password,
        String confirmPassword
) {
}
