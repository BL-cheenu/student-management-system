package com.ch.service;

import com.ch.dto.CommonDto;
import com.ch.dto.StudentDto;

public interface StudentService {
    CommonDto<StudentDto> createStudents(StudentDto studentDto);

    CommonDto<StudentDto> getAllStudents();

    CommonDto<StudentDto> updateStudents(Long id, StudentDto studentDto);

    CommonDto<StudentDto> deleteStudents(Long id);
}
