package com.Student_Attendence.service;

import com.Student_Attendence.module.dto.StudentDto;
import com.Student_Attendence.module.dto.StudentNameDto;

import java.util.List;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);

    List<StudentDto> getAllStudents();

    StudentDto getOneStudent(Long id);

    StudentDto updateStudent(StudentDto studentDto);

    String deleteStudent(Long id);

    Long getTotalStudent();

    List<StudentNameDto> getStudentNames();

}
