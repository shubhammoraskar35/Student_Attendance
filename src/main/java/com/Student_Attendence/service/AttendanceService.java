package com.Student_Attendence.service;

import com.Student_Attendence.module.dto.AttendanceDto;

import java.util.List;

public interface AttendanceService {

    AttendanceDto createAttendance(AttendanceDto attendanceDto);

    List<AttendanceDto> getAllAttendance();

    AttendanceDto getOneAttendance(Long id);

    AttendanceDto updateAttendance(AttendanceDto attendanceDto);

    String deleteAttendance(Long id);

    Long getTotalAttendance();

    List<AttendanceDto> getAttendanceByStudent(Long studentId);

    List<AttendanceDto> getAbsentStudent(String status);

    long getPresentCount();

    long getAbsentCount();

    List<AttendanceDto> saveAllAttendance(
            List<AttendanceDto> attendanceDtos
    );

}
