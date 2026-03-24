package com.ch.serviceImpl;

import com.ch.config.ModelMapperConfig;
import com.ch.dto.CommonDto;
import com.ch.dto.StudentDto;
import com.ch.entity.StudentEntity;
import com.ch.repository.StudentRepository;
import com.ch.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    ModelMapperConfig mapperConfig;

    @Override
    public CommonDto<StudentDto> createStudents(StudentDto studentDto) {
        logger.info("Enter into StudentServiceImpl createStudents() method");

        CommonDto<StudentDto> commonDto = new CommonDto<>();
        try {
            StudentEntity studentEntity = new StudentEntity();
            studentEntity.setName(studentDto.getName());
            studentEntity.setAge(studentDto.getAge());
            studentEntity.setNumber(studentDto.getNumber());
            studentEntity.setGender(studentDto.getGender());
            studentEntity.setEmail(studentDto.getEmail());
            studentEntity.setAddress(studentDto.getAddress());

            studentRepository.save(studentEntity);
            commonDto.setMessage("Successfully saved!");
            logger.info("Exit into StudentServiceImpl createStudents() method");

        } catch (Exception e) {
            commonDto.setMessage(e.getMessage());
            logger.error("While saving data there is error in StudentServiceImpl createStudents() method");
        }
        return commonDto;
    }

    @Override
    public CommonDto<StudentDto> getAllStudents() {
        logger.info("Enter into StudentServiceImpl getAllStudents() method");
        CommonDto<StudentDto> commonDto = new CommonDto<>();
        try {
            List<StudentDto> studentDtoList = studentRepository.findAll().stream().
                    map(studentEntity -> mapperConfig.modelMapper().map(studentEntity, StudentDto.class))
                    .toList();
            commonDto.setMessage("Successfully get the data");
            commonDto.setDataList(studentDtoList);
            logger.info("Exit into StudentServiceImpl getAllStudents() method");
        } catch (Exception e) {
            commonDto.setMessage(e.getMessage());
            logger.error("While saving data there is error in StudentServiceImpl getAllStudents() method");
        }
        return commonDto;
    }
}
