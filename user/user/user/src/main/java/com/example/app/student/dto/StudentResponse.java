package com.example.app.student.dto;

import com.example.app.student.model.UserRole;
import lombok.Data;

@Data
public class StudentResponse{
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;

    private UserRole role;
    private AddressDTO address;
}
