package org.example.hsf302_leducsu.repository;

import org.example.hsf302_leducsu.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    Page<Student> findAll(Pageable pageable);
    List<Student> findTop5ByOrderByGpaDesc();
    List<Student> findByCreatedBy(String username);
}
