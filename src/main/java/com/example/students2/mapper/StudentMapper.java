package com.example.students2.mapper;

import com.example.students2.dao.entiti.StudentEntity;
import com.example.students2.model.request.StudentRequest;
import com.example.students2.model.response.StudentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE )
public interface StudentMapper {
    StudentEntity toEntity(StudentRequest studentRequest);
    StudentResponse toResponse(StudentEntity studentEntity);
}
