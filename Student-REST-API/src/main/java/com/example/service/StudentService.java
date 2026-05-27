package com.example.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Student;
import com.example.repository.Repository;
import com.example.validation.ResourceNotFoundException;

@Service
public class StudentService {

    @Autowired
    private Repository repository;

    // Create Student
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get Student By Id
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    // Delete Student
    public String deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));

        repository.delete(student);

        return "Student deleted successfully";
    }

    // Bonus API
    public List<Student> getStudentsByBranch(String branch) {
        return repository.findByBranch(branch);
    }
}