package com.example.students2.service;

import com.example.students2.dao.entiti.StudentEntity;
import com.example.students2.dao.repository.StudentRepository;
import com.example.students2.enums.Status;
import com.example.students2.exception.NotFoundException;
import com.example.students2.mapper.StudentMapper;
import com.example.students2.model.request.StudentRequest;
import com.example.students2.model.response.StudentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
    private final StudentRepository repository;
    private final RedisTemplate<String, String> redisTemplate;
    private final StudentMapper mapper;
    private final ObjectMapper objectMapper;

    @Override
    public void saveStudent(StudentRequest request) {
        log.info("ActionLog.saveStudent.start email: {}", request.getEmail());
        var student = mapper.toEntity(request);
        student.setStatus(Status.DRAFT);
         repository.save(student);
        redisTemplate.opsForValue().set("student:" + student.getId(), objectMapper.writeValueAsString(student), 60, TimeUnit.MINUTES);
        log.info("ActionLog.saveStudent.end email: {}", request.getEmail());
    }

    @Override
    public StudentResponse getStudentById(Long id) {
        String key = "student:" + id;
        String cachedJson = redisTemplate.opsForValue().get(key);

        if (cachedJson != null) {
            try {
                StudentEntity cachedStudent = objectMapper.readValue(cachedJson, StudentEntity.class);
                return mapper.toResponse(cachedStudent);
            } catch (Exception e) {
                throw new NotFoundException(e.getMessage());
            }
        }
        StudentEntity student = repository.findById(id).orElseThrow(() -> new NotFoundException("Student not found"));
        try {
            String studentJson = objectMapper.writeValueAsString(student);
            redisTemplate.opsForValue().set("student:" + student.getId(), studentJson, 60, TimeUnit.MINUTES);
        } catch (Exception e) {
            throw new NotFoundException(e.getMessage());

        }
        return mapper.toResponse(student);
    }

    @Override
    public void updateDraftToCreated() {
        log.info("ActionLog.updateDraftToCreated.start");
        List<StudentEntity> drafts = repository.findByStatus(Status.DRAFT);
        for (StudentEntity student : drafts) {
            student.setStatus(Status.CREATED);
            repository.save(student);
            String key = "student:" + student.getId();
            String studentJson = objectMapper.writeValueAsString(student);
            redisTemplate.opsForValue().set(key, studentJson, 60, TimeUnit.SECONDS);
        }
        log.info("ActionLog.updateDraftToCreated.end");
    }
}
