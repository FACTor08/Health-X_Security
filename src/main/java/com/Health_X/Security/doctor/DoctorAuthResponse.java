package com.Health_X.Security.doctor;

import lombok.Builder;

@Builder
public record DoctorAuthResponse(String id,
                                 String email,
                                 String role) {}
