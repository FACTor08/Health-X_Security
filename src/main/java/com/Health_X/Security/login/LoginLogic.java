package com.Health_X.Security.login;

import com.Health_X.Security.users.AuthRepo;
import com.Health_X.Security.users.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginLogic {
    private final AuthRepo repo;
    private final PasswordEncoder encode;

    public Users login(LoginRequest request){

        Users user = repo.findById(request.id())
                .orElseThrow(() -> new IllegalArgumentException("wrong id/password"));

        if (!encode.matches(request.password(), user.getPassword())){
            throw new BadCredentialsException("wrong id/password");
        }

        return user;
    }
}
