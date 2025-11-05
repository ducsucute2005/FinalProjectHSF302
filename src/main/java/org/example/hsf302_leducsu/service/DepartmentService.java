package org.example.hsf302_leducsu.service;

import org.example.hsf302_leducsu.entity.Department;
import org.example.hsf302_leducsu.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    public Department findById(Integer id) {
        return departmentRepository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Transactional
    public Department save(Department d) {
        return departmentRepository.save(d);
    }
}
