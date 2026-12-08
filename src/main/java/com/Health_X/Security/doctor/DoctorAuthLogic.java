package com.Health_X.Security.doctor;

import com.Health_X.Security.users.AuthRepo;
import com.Health_X.Security.users.Users;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorAuthLogic {
    private final AuthRepo repo;
    private final AuthDoctorMapper mapper;

    public Users signUp(DoctorAuthRequest auth) {
        log.info("Signing up {}", auth.email());
        Users user = mapper.doctorMapper(auth);
        Users savedUser = repo.save(user);
        log.info("saved {} with id: {}", savedUser.getEmail(), savedUser.getId());
        return savedUser;
    }

    public String getId(String userId) {
        Users user = repo.findById(userId).orElseThrow(() ->
                new EntityNotFoundException("UserId not recognized"));

        return user.getId();
    }

    public DoctorAuthResponse getFullId(String userId) {
        Users user = repo.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("UserId not recognized"));

        return mapper.response(user);
    }
}
