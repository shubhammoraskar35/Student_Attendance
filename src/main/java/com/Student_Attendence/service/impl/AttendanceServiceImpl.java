package com.Student_Attendence.service.impl;
import com.Student_Attendence.module.Attendance;
import com.Student_Attendence.module.dto.AttendanceDto;
import com.Student_Attendence.module.dto.StudentDto;
import com.Student_Attendence.repository.AttendanceRepository;
import com.Student_Attendence.repository.StudentRepository;
import com.Student_Attendence.service.AttendanceService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;
    private StudentRepository studentRepository;



    @Override
    public List<AttendanceDto> saveAllAttendance(
            List<AttendanceDto> attendanceDtos
    ) {

        List<Attendance> attendanceList =
                attendanceDtos.stream().map(dto -> {

                    Attendance attendance =
                            new Attendance();

                    attendance.setDate(dto.getDate());

                    attendance.setStatus(dto.getStatus());

                    attendance.setStudent(
                            studentRepository
                                    .findById(
                                            dto.getStudentDto().getId()
                                    )
                                    .orElseThrow(() ->
                                            new RuntimeException(
                                                    "Student Not Found"
                                            ))
                    );

                    return attendance;

                }).toList();

        attendanceRepository.saveAll(attendanceList);

        return attendanceDtos;
    }
    @Override
    public AttendanceDto createAttendance(AttendanceDto attendanceDto) {

        Attendance attendance=new Attendance();
        attendance.setDate(attendanceDto.getDate());
        attendance.setStatus(attendanceDto.getStatus());
        attendance.setStudent(studentRepository.findById(attendanceDto.getStudentDto().getId()).orElseThrow(()->new RuntimeException("Student Not Found")));
        attendanceRepository.save(attendance);
        return attendanceDto;
    }

    @Override
    public List<AttendanceDto> getAllAttendance() {
        List<Attendance> all = attendanceRepository.findAll();
        return all.stream().map(attendance->{
            AttendanceDto attendanceDto=new AttendanceDto();
            attendanceDto.setId(attendance.getId());
            attendanceDto.setDate(attendance.getDate());
            attendanceDto.setStatus(attendance.getStatus());
            if (attendance.getStudent() != null){
                StudentDto studentDto=new StudentDto();
                studentDto.setId(attendance.getStudent().getId());
                studentDto.setName(attendance.getStudent().getName());
                studentDto.setEmail(attendance.getStudent().getEmail());
                studentDto.setRollNo(attendance.getStudent().getRollNo());
                studentDto.setYear(attendance.getStudent().getYear());
                studentDto.setTread(attendance.getStudent().getTread());
                studentDto.setMobileNo(attendance.getStudent().getMobileNo());
                attendanceDto.setStudentDto(studentDto);
            }
            return attendanceDto;
        }).toList();
    }

    @Override
    public AttendanceDto getOneAttendance(Long id) {
         Attendance attendance=attendanceRepository.findById(id).orElseThrow(()->new RuntimeException("Attendance Not Found "));
        AttendanceDto attendanceDto=new AttendanceDto();
        attendanceDto.setId(attendance.getId());
        attendanceDto.setDate(attendance.getDate());
        attendanceDto.setStatus(attendance.getStatus());
        if (attendance.getStudent() != null){
            StudentDto studentDto=new StudentDto();
            studentDto.setId(attendance.getStudent().getId());
            studentDto.setName(attendance.getStudent().getName());
            studentDto.setEmail(attendance.getStudent().getEmail());
            studentDto.setRollNo(attendance.getStudent().getRollNo());
            studentDto.setYear(attendance.getStudent().getYear());
            studentDto.setTread(attendance.getStudent().getTread());
            studentDto.setMobileNo(attendance.getStudent().getMobileNo());
            attendanceDto.setStudentDto(studentDto);
        }
        return attendanceDto;
    }

    @Override
    public AttendanceDto updateAttendance(AttendanceDto attendanceDto) {
        Attendance attendance=attendanceRepository.findById(attendanceDto.getId()).orElseThrow(()-> new RuntimeException("Attendance Not Foubd "));
        attendance.setId(attendanceDto.getId());
        attendance.setDate(attendanceDto.getDate());
        attendance.setStatus(attendanceDto.getStatus());
        attendance.setStudent(studentRepository.findById(attendanceDto.getStudentDto().getId()).orElseThrow(()->new RuntimeException("Student Not Found ")));
        attendanceRepository.save(attendance);
        return attendanceDto;
    }

    @Override
    public String deleteAttendance(Long id) {
        Optional<Attendance> byId = attendanceRepository.findById(id);
        if (byId != null){
            attendanceRepository.deleteById(id);
        }
        return "Something Wents Wrong ";
    }

    @Override
    public Long getTotalAttendance() {
      return attendanceRepository.count();
    }

    @Override
    public List<AttendanceDto> getAttendanceByStudent(Long studentId) {
        List<Attendance> byStudentName = attendanceRepository.findByStudentId(studentId);
        return byStudentName.stream().map(attendance -> {
            AttendanceDto attendanceDto=new AttendanceDto();
            attendanceDto.setId(attendance.getId());
            attendanceDto.setDate(attendance.getDate());
            attendanceDto.setStatus(attendance.getStatus());
            return attendanceDto;
        }).toList();
    }

    @Override
    public List<AttendanceDto> getAbsentStudent(String status) {
        List<Attendance> byStatus = attendanceRepository.findByStatus(status);
        return byStatus.stream().map(attendance -> {
            AttendanceDto attendanceDto=new AttendanceDto();
            attendanceDto.setId(attendance.getId());
            attendanceDto.setStatus(attendance.getStatus());
            attendanceDto.setDate(attendance.getDate());
            if (attendance.getStudent() != null){
                StudentDto studentDto=new StudentDto();
                studentDto.setName(attendance.getStudent().getName());
                attendanceDto.setStudentDto(studentDto);
            }
            return attendanceDto;
        }).toList();
    }

    @Override
    public long getPresentCount() {
        return attendanceRepository.countByDateAndStatus(LocalDate.now(),"Present");
    }

    @Override
    public long getAbsentCount() {
        return attendanceRepository.countByDateAndStatus(LocalDate.now(),"Absent");
    }


}