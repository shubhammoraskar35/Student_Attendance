package com.Student_Attendence.controller;

import com.Student_Attendence.module.dto.StudentDto;
import com.Student_Attendence.module.dto.StudentNameDto;
import com.Student_Attendence.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/create-student")
    public ResponseEntity<?> createStudent(@RequestBody StudentDto studentDto){
        StudentDto student = studentService.createStudent(studentDto);
        if (student != null){
            return ResponseEntity.status(HttpStatus.CREATED).body("Student Created ");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Student Not Created ");
    }

    @GetMapping("/get-all-student")
    public ResponseEntity<?> getAllStudents(){
        List<StudentDto> allStudents = studentService.getAllStudents();
        if (allStudents != null){
            return ResponseEntity.status(HttpStatus.OK).body(allStudents);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @GetMapping("/get-one-student/{id}")
    public ResponseEntity<?> getOneStudent(@PathVariable Long id){
        StudentDto oneStudent = studentService.getOneStudent(id);
        if (oneStudent != null){
            return ResponseEntity.status(HttpStatus.OK).body(oneStudent);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @PutMapping("/update-student")
    public ResponseEntity<?> updateStudent(@RequestBody StudentDto studentDto){
        StudentDto studentDto1 = studentService.updateStudent(studentDto);
        if (studentDto1 != null){
            return ResponseEntity.status(HttpStatus.CREATED).body("Student Updated ");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Student Not Update ");
    }

    @GetMapping("/get-total-student")
    public ResponseEntity<?> getTotalStudent(){
        Long totalStudent = studentService.getTotalStudent();
        if (totalStudent != null){
            return ResponseEntity.status(HttpStatus.OK).body(totalStudent);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }


    @DeleteMapping("/delete-student/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id){
        String s = studentService.deleteStudent(id);
        if (s != null){
            return ResponseEntity.status(HttpStatus.OK).body("Student Deleted Succesfully ");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student Not  Deleted  ");
    }

    @GetMapping("/get-student-names")
    public ResponseEntity<?> getStudentNames(){
        List<StudentNameDto> studentNames = studentService.getStudentNames();
        if (studentNames != null){
            return ResponseEntity.status(HttpStatus.OK).body(studentNames);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Wents Wrong ");
    }
}