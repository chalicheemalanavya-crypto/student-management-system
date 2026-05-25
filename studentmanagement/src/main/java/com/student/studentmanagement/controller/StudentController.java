package com.student.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Home page
    @GetMapping("/")
    public String home(Model model) {

        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);

        return "index";
    }

    // Open Add Student Form
    @GetMapping("/add")
    public String addStudentForm(Model model) {

        Student student = new Student();
        model.addAttribute("student", student);

        return "add-student";
    }

    // Save Student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {

        studentService.saveStudent(student);

        return "redirect:/";
    }

    // Delete Student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "redirect:/";
    }

    // Edit Student
    @GetMapping("/edit/{id}")
    public String editStudentForm(@PathVariable Long id, Model model) {

        Student student = studentService.getStudentById(id);

        model.addAttribute("student", student);

        return "edit-student";
    }
}