package com.Health_X.Security.patient;

import com.Health_X.Security.users.Roles;
import com.Health_X.Security.users.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class PatientAuthMapper {
    private final PasswordEncoder encoder;
    private final Random random = new Random();

    private String patientId() {
        return "USR-" + random.nextLong(1001, 10000);
    }

    public Users patientSignUp(PatientAuthRequest request) {
        Users user = new Users();
        user.setId(patientId());
        user.setEmail(request.email());
        user.setRole(Roles.Patient);
        if(request.password() == null || request.password().length() <= 7){
            throw new IllegalArgumentException("Password must be at least 8 characters");
        }
        if(!request.password().equals(request.confirmPassword())){
            throw new IllegalArgumentException("Passwords do not match");
    }
        user.setPassword(encoder.encode(request.password()));
        return user;
}
        public PatientAuthResponse patientResponse(Users user){
         return PatientAuthResponse.builder()
                  .id(user.getId())
                  .email(user.getEmail())
                  .role(user.getRole().name())
                  .build();

    }
}
