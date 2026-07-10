package com.Student_Attendence.controller;

import com.Student_Attendence.module.dto.AttendanceDto;
import com.Student_Attendence.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/create-attendance")
    public ResponseEntity<?> createStudent(@RequestBody AttendanceDto attendanceDto){
        AttendanceDto attendance = attendanceService.createAttendance(attendanceDto);
        if (attendance != null){
            return ResponseEntity.status(HttpStatus.CREATED).body("Attendance Created");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @GetMapping("/get-all-attendance")
    public ResponseEntity<?> getAllAttendance(){
        List<AttendanceDto> allAttendance = attendanceService.getAllAttendance();
        if (allAttendance != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(allAttendance);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @GetMapping("/get-one-attendance/{id}")
    public ResponseEntity<?> getOneAttendance(@PathVariable Long id){
        AttendanceDto oneAttendance = attendanceService.getOneAttendance(id);
        if (oneAttendance != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(oneAttendance);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }


    @GetMapping("/get-total-attendance")
    public ResponseEntity<?> getTotalAttendance(){
        Long totalAttendance = attendanceService.getTotalAttendance();
        if (totalAttendance != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(totalAttendance);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @PutMapping("/update-attendance")
    public ResponseEntity<?> updateAttendance(@RequestBody AttendanceDto attendanceDto){
        AttendanceDto attendanceDto1 = attendanceService.updateAttendance(attendanceDto);
        if (attendanceDto1 != null){
            return ResponseEntity.status(HttpStatus.OK).body("Attendance Updated Successfully ");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somenthing Wents Wrong");
    }

    @DeleteMapping("/delete-attendance/{id}")
    public ResponseEntity<?> deleteAttendance(@PathVariable Long id){
        String s = attendanceService.deleteAttendance(id);
        if (s != null){
            return ResponseEntity.status(HttpStatus.OK).body("Attendance Deleted Successfully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong ");
    }

    @GetMapping("/get-attendance-by-student-name/{studentId}")
    public ResponseEntity<?> getAttendanceByStudentName(@PathVariable Long studentId){
        List<AttendanceDto> attendanceByStudent = attendanceService.getAttendanceByStudent(studentId);
        if (attendanceByStudent != null){
            return ResponseEntity.status(HttpStatus.OK).body(attendanceByStudent);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Wents Wrong");
    }


    @GetMapping("/get-student-by-status/{status}")
    public ResponseEntity<?> getStudentByStatus(@PathVariable String status){
        List<AttendanceDto> absentStudent = attendanceService.getAbsentStudent(status);
        if (absentStudent != null){
            return ResponseEntity.status(HttpStatus.OK).body(absentStudent);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Wents Wrong ");
    }


    @GetMapping("/get-present-attendance")
    public ResponseEntity<?> getPresentStudentCount(){
        Long presentCount = attendanceService.getPresentCount();
        if (presentCount != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(presentCount);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }

    @GetMapping("/get-absent-attendance")
    public ResponseEntity<?> getAbsentStudentCount(){
        Long absentCount = attendanceService.getAbsentCount();
        if (absentCount != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(absentCount);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wents Wrong");
    }



    @PostMapping("/save-all-attendance")
    public ResponseEntity<?> saveAllAttendance(
            @RequestBody List<AttendanceDto> attendanceDtos
    ){

        attendanceService.saveAllAttendance(
                attendanceDtos
        );

        return ResponseEntity.ok(
                "Attendance Saved Successfully"
        );
    }
}
