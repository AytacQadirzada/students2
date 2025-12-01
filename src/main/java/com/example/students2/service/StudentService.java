package com.example.students2.service;

import com.example.students2.model.request.StudentRequest;
import com.example.students2.model.response.StudentResponse;

public interface StudentService {
    void saveStudent(StudentRequest studentRequest);
    StudentResponse getStudentById(Long id);
    void updateDraftToCreated();
}
