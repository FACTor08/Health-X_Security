package com.Health_X.Security.users;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepo extends JpaRepository<Users, String> {
}
