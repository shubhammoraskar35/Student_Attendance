package com.Student_Attendence.repository;

import com.Student_Attendence.module.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
