package com.example.publicuserservice.dto;

import com.example.publicuserservice.entity.Role;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class CreateUserRespDto {
    private UUID id;
    private String username;
    private Role role;
    private String email;
    private Double salary;
    private LocalDate joiningDate;
}
