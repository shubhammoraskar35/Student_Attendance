package com.Student_Attendence.module;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String mobileNo;
    private String tread;
    private String year;
    private Long rollNo;

    @JsonManagedReference

    @OneToMany(mappedBy = "student", cascade =CascadeType.ALL)
    private List<Attendance> attendances;
}
