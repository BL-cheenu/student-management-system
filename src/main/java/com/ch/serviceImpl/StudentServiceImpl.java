package com.ch.serviceImpl;

import com.ch.dto.CommonDto;
import com.ch.dto.StudentDto;
import com.ch.service.StudentService;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {


    @Override
    public CommonDto<StudentDto> createStudents(StudentDto studentDto) {
        return null;
    }
}
