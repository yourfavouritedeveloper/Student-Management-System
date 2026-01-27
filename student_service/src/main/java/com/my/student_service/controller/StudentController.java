package com.my.student_service.controller;

import com.my.student_service.dto.StudentDto;
import com.my.student_service.service.StudentService;
// import io.swagger.v3.oas.annotations.Operation;
//  io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
// @Tag(name = "Student", description = "APIs for student creation, read, update, and deletion")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/id/{id}")
    // @Operation(method = "Get Student by ID",description = "Finding student by using Long id")
    @ResponseStatus(HttpStatus.FOUND)
    public StudentDto getStudentById(@PathVariable Long id) {
        return studentService.findById(id);
    }

    @GetMapping("/student/{studentId}")
    // @Operation(method = "Get Student by Student ID",description = "Finding student by using String id")
    @ResponseStatus(HttpStatus.FOUND)
    public StudentDto getStudentByStudentId(@PathVariable String studentId) {
        return studentService.findByStudentId(studentId);
    }

    @GetMapping("/all")
    // @Operation(method = "Get All Students",description = "Finding all students")
    @ResponseStatus(HttpStatus.FOUND)
    public List<StudentDto> getAllStudents() {
        return studentService.findAll();
    }

    @PostMapping("/create")
    // @Operation(method = "Create a Student",description = "Creates a student")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDto createStudent(@RequestBody StudentDto studentDto) {
        return studentService.create(studentDto);
    }

    @PutMapping("/update/{id}")
    // @Operation(method = "Update a Student",description = "Updates Student info")
    @ResponseStatus(HttpStatus.OK)
    public StudentDto updateStudent(@PathVariable Long id, @RequestBody StudentDto studentDto) {
        return studentService.update(id, studentDto);
    }

    @DeleteMapping("/delete/{id}")
    // @Operation(method = "Delete a Student",description = "Deletes Student info")
    @ResponseStatus(HttpStatus.OK)
    public String deleteStudent(@PathVariable Long id) {
        return studentService.delete(id);
    }


}
