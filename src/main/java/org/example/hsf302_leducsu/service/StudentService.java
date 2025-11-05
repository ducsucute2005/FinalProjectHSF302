package org.example.hsf302_leducsu.service;

import org.example.hsf302_leducsu.entity.Student;
import org.example.hsf302_leducsu.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Transactional
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    public Page<Student> getAllStudents(Pageable pageable){
        return studentRepository.findAll(pageable);
    }

    @Transactional
    public Student updateStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> top5ByGpa() {
        return studentRepository.findTop5ByOrderByGpaDesc();
    }

    @Transactional
    public void deleteStudent(Student s) {
        studentRepository.delete(s);
    }

    public Optional<Student> findById(Integer id) {
        return studentRepository.findById(id);
    }

    public List<Student> findByCreatedBy(String username) {
        return studentRepository.findByCreatedBy(username);
    }
}
