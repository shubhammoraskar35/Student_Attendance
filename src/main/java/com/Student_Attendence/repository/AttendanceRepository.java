package com.Student_Attendence.repository;

import com.Student_Attendence.module.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {

    List<Attendance> findByStudentId(Long studentId);

    List<Attendance> findByStatus(String status);

    long countByDateAndStatus(LocalDate localDate, String status);
}
