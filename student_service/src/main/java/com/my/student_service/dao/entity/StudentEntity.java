package com.my.student_service.dao.entity;

import com.my.student_service.dto.enumeration.AccountStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "students")
public class StudentEntity extends BaseEntity {

    @Column(name = "student_id",unique = true,nullable = false)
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
