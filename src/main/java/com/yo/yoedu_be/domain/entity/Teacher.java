package com.yo.yoedu_be.domain.entity;

import com.yo.yoedu_be.domain.enums.TeacherRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "teacher_code")
    private String teacherCode;
    @Column(name = "full_name")
    private String fullName;
    private String phone;
    private String email;
    @Column(name = "teacher_role")
    @Enumerated(EnumType.STRING)
    private TeacherRole teacherRole;
    @Column(name = "cccd_image_url")
    private String cccdImageUrl;
    @Column(name = "is_active")
    private Boolean active;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
