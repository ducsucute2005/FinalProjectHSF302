package org.example.hsf302_leducsu.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.hsf302_leducsu.entity.Student;
import org.example.hsf302_leducsu.entity.UserAccount;
import org.example.hsf302_leducsu.service.DepartmentService;
import org.example.hsf302_leducsu.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private DepartmentService departmentService;

    // List students (with pagination)
    @GetMapping
    public String listStudents(Model model,
                               @RequestParam(defaultValue = "0") int page,
                               HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1 && user.getRole() != 2) {
            return "redirect:/login?error=NoPermission";
        }

        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").ascending());
        Page<Student> studentPage = studentService.getAllStudents(pageable);

        model.addAttribute("studentsPage", studentPage);
        model.addAttribute("student", new Student());
        model.addAttribute("departments", departmentService.getAll());
        model.addAttribute("username", user.getUsername());
        return "student";
    }

    // Add new student
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute Student student,
                             BindingResult result,
                             HttpSession session,
                             Model model) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 2) {
            return "redirect:/login?error=NoPermission";
        }

        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAll());
            Pageable pageable = PageRequest.of(0, 5, Sort.by("id").ascending());
            model.addAttribute("studentsPage", studentService.getAllStudents(pageable));
            return "student";
        }

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setCreatedBy(user.getUsername());
        studentService.addStudent(student);
        return "redirect:/students?success=Added";
    }

    // Edit student form (pre-fill)
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Integer id, Model model, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 2) {
            return "redirect:/students?error=NoPermission";
        }

        Optional<Student> opt = studentService.findById(id);
        if (opt.isEmpty()) return "redirect:/students?error=NotFound";

        model.addAttribute("student", opt.get());
        model.addAttribute("departments", departmentService.getAll());

        Pageable pageable = PageRequest.of(0, 5, Sort.by("id").ascending());
        model.addAttribute("studentsPage", studentService.getAllStudents(pageable));
        return "student";
    }

    // Update student
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable Integer id,
                                @Valid @ModelAttribute Student student,
                                BindingResult result,
                                HttpSession session,
                                Model model) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 2) {
            return "redirect:/students?error=NoPermission";
        }

        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAll());
            Pageable pageable = PageRequest.of(0, 5, Sort.by("id").ascending());
            model.addAttribute("studentsPage", studentService.getAllStudents(pageable));
            return "student";
        }

        Optional<Student> opt = studentService.findById(id);
        if (opt.isEmpty()) return "redirect:/students?error=NotFound";

        Student existing = opt.get();
        existing.setStudentId(student.getStudentId());
        existing.setName(student.getName());
        existing.setGpa(student.getGpa());
        existing.setDepartment(student.getDepartment());
        existing.setUpdatedAt(LocalDateTime.now());

        studentService.updateStudent(existing);
        return "redirect:/students?success=Updated";
    }

    // Delete student
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 2) {
            return "redirect:/students?error=NoPermission";
        }

        Optional<Student> opt = studentService.findById(id);
        if (opt.isEmpty()) return "redirect:/students?error=NotFound";

        studentService.deleteStudent(opt.get());
        return "redirect:/students?success=Deleted";
    }
}
