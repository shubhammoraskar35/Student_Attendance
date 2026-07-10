package com.Student_Attendence.service.impl;

import com.Student_Attendence.module.Login;
import com.Student_Attendence.module.dto.LoginDto;
import com.Student_Attendence.repository.LoginRepository;
import com.Student_Attendence.service.LoginService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginRepository loginRepository;

    @Override
    public LoginDto createLogin(LoginDto loginDto) {
        Login login=new Login();
        login.setId(loginDto.getId());
        login.setUsername(loginDto.getUsername());
        login.setPassword(loginDto.getPassword());
        loginRepository.save(login);

        return loginDto;
    }

    @Override
    public List<LoginDto> getAllLogin() {
        List<Login> all = loginRepository.findAll();

        return all.stream().map(login -> {
            LoginDto loginDto =new LoginDto();
            loginDto.setId(login.getId());
            loginDto.setUsername(login.getUsername());
            loginDto.setPassword(login.getPassword());
            return loginDto;
        }).toList();
    }

    @Override
    public LoginDto updateLogin(LoginDto loginDto) {
        Login login=loginRepository.findById(loginDto.getId()).orElseThrow(()->new RuntimeException("Login Record Not Found "));
        login.setId(loginDto.getId());
        login.setUsername(loginDto.getUsername());
        login.setPassword(loginDto.getPassword());
        loginRepository.save(login);
        return loginDto;
    }

    @Override
    public String deleteLogin(Long id) {
        Login login = loginRepository.findById(id).orElseThrow(() -> new RuntimeException("Login Record Not Found "));
        if (login != null){
            loginRepository.deleteById(id);
            return "Record Deleted Successfully";
        }
        return "Something Wents Wrong ";
    }
    @Override
    public LoginDto login(String username, String password) {

        Login login = loginRepository.findByUsernameAndPassword(username,password).orElseThrow(() -> new RuntimeException("Invalid Username Or Password"));
        LoginDto loginDto = new LoginDto();
        loginDto.setId(login.getId());
        loginDto.setUsername(login.getUsername());

        return loginDto;
    }


}