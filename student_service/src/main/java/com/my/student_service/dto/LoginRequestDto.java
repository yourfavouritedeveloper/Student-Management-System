package com.my.student_service.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {

    @NotEmpty(message = "Student ID should not be empty.")
    private String studentId;

    @NotEmpty(message = "Password should not be empty.")
    private String password;

}
