package com.example.repository;

import java.util.List;
import com.example.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Student, Long> {

    List<Student> findByBranch(String branch);
}