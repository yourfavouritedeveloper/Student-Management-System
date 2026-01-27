package com.my.student_service.service;

import com.my.student_service.dao.entity.StudentEntity;
import com.my.student_service.dao.repository.StudentRepository;
import com.my.student_service.dto.StudentDto;
import com.my.student_service.exception.StudentNotFoundException;
import com.my.student_service.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;


    @Transactional
    public StudentDto findById(Long id) {
        StudentEntity studentEntity = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        return studentMapper.toStudentDto(studentEntity);
    }

    @Transactional
    public StudentDto findByStudentId(String studentId) {
        StudentEntity studentEntity = studentRepository.findByStudentId(studentId)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        return studentMapper.toStudentDto(studentEntity);
    }

    @Transactional
    public List<StudentDto> findAll() {
        List<StudentEntity> studentEntities = studentRepository.findAll();

        return studentEntities.stream()
                .map(studentMapper::toStudentDto)
                .collect(Collectors.toList());
    }


    public StudentDto create(StudentDto studentDto) {
        StudentEntity studentEntity = studentMapper.toStudentEntity(studentDto);
        studentEntity.setStudentId(UUID.randomUUID().toString());
        studentRepository.save(studentEntity);
        return studentMapper.toStudentDto(studentEntity);
    }

    public StudentDto update(Long id, StudentDto studentDto) {
        StudentEntity studentEntity = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        studentEntity.setStudentId(studentDto.getStudentId());
        studentEntity.setName(studentDto.getName());
        studentEntity.setSurname(studentDto.getSurname());
        studentEntity.setEmail(studentDto.getEmail());
        studentEntity.setPhone(studentDto.getPhone());
        studentEntity.setAddress(studentDto.getAddress());
        studentEntity.setBirthday(studentDto.getBirthday());
        studentEntity.setAccountStatus(studentDto.getAccountStatus());
        studentRepository.save(studentEntity);

        return studentMapper.toStudentDto(studentEntity);
    }

    public String delete(Long id) {
        studentRepository.deleteById(id);
        return "Student deleted";
    }



}
