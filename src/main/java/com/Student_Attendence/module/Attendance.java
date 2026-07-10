package com.Student_Attendence.module;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private String status;


    @ManyToOne
    @JoinColumn(name = "studentId")
    private Student student;
}
