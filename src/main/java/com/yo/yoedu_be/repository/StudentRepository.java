package com.yo.yoedu_be.repository;

import com.yo.yoedu_be.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
