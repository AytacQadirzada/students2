package com.example.students2.dao.repository;

import com.example.students2.dao.entiti.StudentEntity;
import com.example.students2.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    Optional<StudentEntity> findById(Long id);
    List<StudentEntity> findByStatus(Status status);}
