package com.Student_Attendence.repository;

import com.Student_Attendence.module.Login;
import com.Student_Attendence.module.dto.LoginDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<Login,Long> {

    Optional<Login> findByUsernameAndPassword(String username,String password);

}
