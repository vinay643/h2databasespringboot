package com.rajpoot.vinay.springbootdemojpa.repo;

import com.rajpoot.vinay.springbootdemojpa.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
    User findByPass(String pass);
}
