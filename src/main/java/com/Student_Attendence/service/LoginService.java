package com.Student_Attendence.service;

import com.Student_Attendence.module.dto.LoginDto;

import java.util.List;

public interface LoginService {


    LoginDto createLogin(LoginDto loginDto);

    List<LoginDto> getAllLogin();

    LoginDto updateLogin( LoginDto loginDto);

    String deleteLogin(Long id);

    LoginDto login(String username, String password);
}
