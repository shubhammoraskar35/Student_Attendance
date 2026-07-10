package com.Student_Attendence.controller;

import com.Student_Attendence.module.dto.LoginDto;
import com.Student_Attendence.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RequestMapping("/login")
@RestController
//@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/create-login")
    public ResponseEntity<?> createLogin(@RequestBody LoginDto loginDto){
        LoginDto login = loginService.createLogin(loginDto);
        if (login != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Login Saved Succeefully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Login  Failed");

    }


    @GetMapping("/get-all-login")
    public ResponseEntity<?> getAllLogin(){
        List<LoginDto> allLogin = loginService.getAllLogin();
        if (allLogin != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(allLogin);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wets Wrong ");

    }


    @PutMapping("/update-login")
    public ResponseEntity<?> updateLogin(@RequestBody LoginDto loginDto){
        LoginDto loginDto1 = loginService.updateLogin(loginDto);
        if (loginDto1 != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Updated Succeefully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wets Wrong ");

    }


    @PutMapping("/delete-login/{id}")
    public ResponseEntity<?> deleteLogin(@PathVariable Long id){
        String s = loginService.deleteLogin(id);
        if (s != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Deleted Succeefully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Somethimg Wets Wrong ");

    }

    @PostMapping("/login")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginDto loginDto){
        LoginDto login = loginService.login(loginDto.getUsername(), loginDto.getPassword());
        if (login != null){
            return ResponseEntity.status(HttpStatus.OK).body(login);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Login Failed");
    }

}
