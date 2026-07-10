package com.Student_Attendence.service.impl;

import com.Student_Attendence.module.Student;
import com.Student_Attendence.module.dto.StudentDto;
import com.Student_Attendence.module.dto.StudentNameDto;
import com.Student_Attendence.repository.StudentRepository;
import com.Student_Attendence.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student=new Student();
        student.setId(studentDto.getId());
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setMobileNo(studentDto.getMobileNo());
        student.setTread(studentDto.getTread());
        student.setYear(studentDto.getYear());
        student.setRollNo(studentDto.getRollNo());
        studentRepository.save(student);
        return studentDto;
    }


    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> all = studentRepository.findAll();
        return all.stream().map(student -> {
            StudentDto studentDto=new StudentDto();
            studentDto.setId(student.getId());
            studentDto.setName(student.getName());
            studentDto.setRollNo(student.getRollNo());
            studentDto.setEmail(student.getEmail());
            studentDto.setMobileNo(student.getMobileNo());
            studentDto.setTread(student.getTread());
            studentDto.setYear(student.getYear());
            return studentDto;
        }).toList();
    }

    @Override
    public StudentDto getOneStudent(Long id) {
        Student student= studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student Not Found "));
        StudentDto studentDto=new StudentDto();
        studentDto.setId(student.getId());
        studentDto.setName(student.getName());
        studentDto.setRollNo(student.getRollNo());
        studentDto.setEmail(student.getEmail());
        studentDto.setMobileNo(student.getMobileNo());
        studentDto.setTread(student.getTread());
        studentDto.setYear(student.getYear());
        return studentDto;
    }


    @Override
    public StudentDto updateStudent(StudentDto studentDto) {
        Student student=studentRepository.findById(studentDto.getId()).orElseThrow(()->new RuntimeException("Student Not Found "));
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setMobileNo(studentDto.getMobileNo());
        student.setTread(studentDto.getTread());
        student.setYear(studentDto.getYear());
        student.setRollNo(studentDto.getRollNo());
        studentRepository.save(student);
        return studentDto;
    }


    @Override
    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found "));
        if (student != null){
            studentRepository.deleteById(id);
        }
        return "Something Wents Wrong ";
    }

    @Override
    public Long getTotalStudent() {
        return studentRepository.count();
    }

    @Override
    public List<StudentNameDto> getStudentNames() {
        List<Student> all = studentRepository.findAll();
        return all.stream().map(student -> {
            StudentNameDto studentNameDto=new StudentNameDto();
            studentNameDto.setName(student.getName());
            return studentNameDto;
        }).toList();
    }
}
