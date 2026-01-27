package com.my.student_service.dto;

import com.my.student_service.dto.enumeration.AccountStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {


    private String studentId;

    @NotEmpty
    private String name;

    @NotEmpty
    private String surname;

    @Email
    private String email;

    @NotEmpty
    private String phone;

    private String address;

    private LocalDate birthday;

    private LocalDate registrationDate;

    private AccountStatus accountStatus;



}
