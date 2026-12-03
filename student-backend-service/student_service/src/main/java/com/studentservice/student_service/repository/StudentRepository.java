package com.studentservice.student_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentservice.student_service.entity.Students;

@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {

}
