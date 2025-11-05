package org.example.hsf302_leducsu.repository;

import org.example.hsf302_leducsu.entity.Department;
import org.example.hsf302_leducsu.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {

}
