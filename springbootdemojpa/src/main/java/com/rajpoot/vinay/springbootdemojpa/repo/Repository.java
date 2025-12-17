package com.rajpoot.vinay.springbootdemojpa.repo;

import com.rajpoot.vinay.springbootdemojpa.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Student,Integer> {
}
