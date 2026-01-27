package com.my.student_service.mapper;

import com.my.student_service.dao.entity.StudentEntity;
import com.my.student_service.dto.StudentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDto toStudentDto(StudentEntity studentEntity);

    StudentEntity toStudentEntity(StudentDto studentDto);
}
