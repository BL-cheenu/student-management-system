package com.ch.controller;

import com.ch.dto.CommonDto;
import com.ch.dto.StudentDto;
import com.ch.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>> createStudents(@RequestBody StudentDto studentDto) {
        CommonDto<StudentDto> commonDto = studentService.createStudents(studentDto);
        return new ResponseEntity<>(commonDto, HttpStatus.CREATED);
    }

    @GetMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>> getAllStudents() {
        CommonDto<StudentDto> commonDto = studentService.getAllStudents();
        return new ResponseEntity<>(commonDto, HttpStatus.OK);
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<CommonDto<StudentDto>> updateStudents(@PathVariable Long id, @RequestBody StudentDto studentDto){
        CommonDto<StudentDto> commonDto = studentService.updateStudents(id, studentDto);
        return new ResponseEntity<>(commonDto, HttpStatus.OK);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<CommonDto<StudentDto>> deleteStudents(@PathVariable Long id){
        CommonDto<StudentDto> commonDto = studentService.deleteStudents(id);
        return new ResponseEntity<>(commonDto, HttpStatus.OK);
    }
}
