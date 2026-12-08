package com.Health_X.Security.doctor;

import com.Health_X.Security.users.Roles;
import com.Health_X.Security.users.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class AuthDoctorMapper {
    private final Random random = new Random();
    private final PasswordEncoder encoder;

    public String userId(){
        return "MDP-" + random.nextInt(100) + "-"+ random.nextInt(999);
        //  mdp -> medical practitioner
    }

    public Users doctorMapper(DoctorAuthRequest request){

        Users doctor = new Users();
        doctor.setId(userId());
        doctor.setEmail(request.email());
        doctor.setRole(Roles.Doctor);
        if(request.password() == null || request.password().length() < 8){
            throw new IllegalArgumentException("Password must be at least 8 characters");
        }
        if (!request.password().equals(request.confirmPassword())){
            throw new IllegalArgumentException("Passwords do not match");
        }
        doctor.setPassword(encoder.encode(request.password()));
        return doctor;
    }
    public DoctorAuthResponse response(Users user){
       return DoctorAuthResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}

