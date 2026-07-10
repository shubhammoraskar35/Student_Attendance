package com.Student_Attendence.module.dto;

import lombok.Data;

@Data
public class AllInfoDto {
    private String name;
    private String email;
    private String mobileNo;
    private String tread;
    private String year;
    private Long rollNo;
    private AttendanceDto attendanceDto;
}
