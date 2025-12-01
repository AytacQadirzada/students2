package com.example.students2.scheduler;

import com.example.students2.service.StudentService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class StudentScheduler {

    private final StudentService service;

    public StudentScheduler(StudentService service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 10000)
    public void updateDraftStudents() {
        service.updateDraftToCreated();
        System.out.println("DRAFT -> CREATED");
    }
}