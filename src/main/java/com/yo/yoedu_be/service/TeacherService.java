package com.yo.yoedu_be.service;

import com.yo.yoedu_be.domain.entity.Teacher;
import com.yo.yoedu_be.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    public List<Teacher> findAll(){
        return teacherRepository.findAll();
    }
}
