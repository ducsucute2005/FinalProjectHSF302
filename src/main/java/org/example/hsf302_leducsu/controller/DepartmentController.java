package org.example.hsf302_leducsu.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.hsf302_leducsu.entity.Department;
import org.example.hsf302_leducsu.entity.UserAccount;
import org.example.hsf302_leducsu.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // List all departments + form add
    @GetMapping
    public String listDepartments(Model model, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1) {
            return "redirect:/students?error=NoPermission";
        }
        model.addAttribute("departments", departmentService.getAll());
        model.addAttribute("department", new Department()); // form empty
        return "department";
    }

    // Add department
    @PostMapping("/add")
    public String addDepartment(@Valid @ModelAttribute Department department,
                                BindingResult result, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1) return "redirect:/login?error=NoPermission";

        if (result.hasErrors()) return "department";

        departmentService.save(department);
        return "redirect:/departments?success=Added";
    }

    // Edit department (form pre-fill)
    @GetMapping("/edit/{id}")
    public String editDepartment(@PathVariable int id, Model model, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1) return "redirect:/login?error=NoPermission";

        Department dept = departmentService.findById(id);
        if (dept == null) return "redirect:/departments?error=NotFound";

        model.addAttribute("department", dept);
        model.addAttribute("departments", departmentService.getAll());
        return "department";
    }

    // Update department
    @PostMapping("/edit/{id}")
    public String updateDepartment(@PathVariable int id,
                                   @Valid @ModelAttribute Department department,
                                   BindingResult result,
                                   HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1) return "redirect:/login?error=NoPermission";

        if (result.hasErrors()) return "department";

        Department existing = departmentService.findById(id);
        if (existing == null) return "redirect:/departments?error=NotFound";

        existing.setDepartmentName(department.getDepartmentName());
        departmentService.save(existing);
        return "redirect:/departments?success=Updated";
    }

    // Delete department
    @PostMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id, HttpSession session) {
        UserAccount user = (UserAccount) session.getAttribute("user");
        if (user == null || user.getRole() != 1) return "redirect:/login?error=NoPermission";

        Department dept = departmentService.findById(id);
        if (dept == null) return "redirect:/departments?error=NotFound";

        departmentService.deleteById(id);
        return "redirect:/departments?success=Deleted";
    }
}