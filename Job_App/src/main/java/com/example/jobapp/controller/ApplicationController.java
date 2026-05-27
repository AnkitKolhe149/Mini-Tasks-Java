package com.example.jobapp.controller;

import com.example.jobapp.dto.ApplicationRequest;
import com.example.jobapp.entity.Application;
import com.example.jobapp.entity.Job;
import com.example.jobapp.repository.ApplicationRepository;
import com.example.jobapp.repository.JobRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @PostMapping("/apply")
    public ResponseEntity<?> applyJob(@RequestBody ApplicationRequest request) {

        Optional<Job> jobOptional =
                jobRepository.findById(request.getJobId());

        if (jobOptional.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Job not found");
        }

        // Prevent duplicate application
        boolean alreadyApplied =
                applicationRepository.existsByStudentIdAndJob_Id(
                        request.getStudentId(),
                        request.getJobId());

        if (alreadyApplied) {
            return ResponseEntity.badRequest()
                    .body("Already applied for this job");
        }

        Application application = new Application();

        application.setStudentId(request.getStudentId());
        application.setApplicationDate(LocalDate.now());
        application.setStatus("APPLIED");
        application.setJob(jobOptional.get());

        return ResponseEntity.ok(
                applicationRepository.save(application));
    }

    @GetMapping
    public ResponseEntity<List<Application>> getApplications() {
        return ResponseEntity.ok(applicationRepository.findAll());
    }
}