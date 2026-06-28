package com.yo.yoedu_be.controller;

import com.yo.yoedu_be.domain.entity.Teacher;
import com.yo.yoedu_be.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;
    @GetMapping
    public List<Teacher> getTeacher(){
        return teacherService.findAll();
    }
}
