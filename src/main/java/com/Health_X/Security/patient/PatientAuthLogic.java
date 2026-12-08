package com.Health_X.Security.patient;

import com.Health_X.Security.users.AuthRepo;
import com.Health_X.Security.users.Users;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class PatientAuthLogic {
    private final AuthRepo authRepo;
    private final PatientAuthMapper mapper;

    public Users patientAuthSignup(PatientAuthRequest patientAuthRequest) {
        log.info("signing up {}", patientAuthRequest.email());
        Users user = mapper.patientSignUp(patientAuthRequest);
        Users savedUser = authRepo.save(user);
        log.info("saved {} with id: {}", savedUser.getEmail(), savedUser.getId());
        return savedUser;
    }

    public String getId(String id) {
        Users user = authRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("UserId not recognized"));
        return user.getId();
    }

    public PatientAuthResponse getFullId(String id) {
        Users user = authRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("UserId not recognized"));
        return mapper.patientResponse(user);

    }
}
