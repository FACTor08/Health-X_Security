package com.Health_X.Security.users;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
public class Users {
    @Id
    private String id;
    private String email;
    private String password;
   private Roles role;
}
