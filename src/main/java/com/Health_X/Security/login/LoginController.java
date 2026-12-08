package com.Health_X.Security.login;

import com.Health_X.Security.configuration.JwtConfig;
import com.Health_X.Security.users.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class LoginController {
    private final LoginLogic loginLogic;
    private final JwtConfig jwtConfig;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {

        Users user = loginLogic.login(loginRequest);

        return jwtConfig.issueJwt(user);
    }
}
