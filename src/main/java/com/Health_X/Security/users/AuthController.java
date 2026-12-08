package com.Health_X.Security.users;

import com.Health_X.Security.configuration.JwtConfig;
import com.Health_X.Security.doctor.DoctorAuthLogic;
import com.Health_X.Security.doctor.DoctorAuthRequest;
import com.Health_X.Security.doctor.DoctorAuthResponse;
import com.Health_X.Security.patient.PatientAuthLogic;
import com.Health_X.Security.patient.PatientAuthRequest;
import com.Health_X.Security.patient.PatientAuthResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@Slf4j
public class AuthController {
    private final DoctorAuthLogic logic;
    private final PatientAuthLogic patientLogic;
    private final JwtConfig jwtConfig;

    @PostMapping("/doc/sign_up")
    public String docSignIn(@RequestBody DoctorAuthRequest requestAuthDTO){
        log.info("SignIn request from: {}", requestAuthDTO.email());
        Users key = logic.signUp(requestAuthDTO);
        return jwtConfig.issueJwt(key);
    }
    @PostMapping("/sign_up")
    public String patSignIn(@RequestBody PatientAuthRequest requestAuthDTO){
        log.info("SignIn request from new Patient: {}", requestAuthDTO.email());
        Users key = patientLogic.patientAuthSignup(requestAuthDTO);
        return jwtConfig.issueJwt(key);
    }
    @GetMapping("/docId")
    public ResponseEntity<String> getDoctorId(Authentication auth){
        String user = logic.getId(auth.getName());
        return ResponseEntity.ok(user);
    }
    @GetMapping("/patientId")
    public ResponseEntity<String> getPatientId(Authentication auth){
        String user = patientLogic.getId(auth.getName());
        return ResponseEntity.ok(user);
    }
    @GetMapping("/full/patientId")
    public ResponseEntity<PatientAuthResponse> getFullPatientId(Authentication auth){
        String user = auth.getName();
         PatientAuthResponse par =  patientLogic.getFullId(user);
        return ResponseEntity.ok(par);
    }

    @PreAuthorize("hasRole('Doctor')")
    @GetMapping("/full/docId")
    public ResponseEntity<DoctorAuthResponse> getFullDocId(Authentication auth){
        String user = auth.getName();
        DoctorAuthResponse par =  logic.getFullId(user);
        return ResponseEntity.ok(par);
    }
}

