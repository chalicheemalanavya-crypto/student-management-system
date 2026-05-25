package com.student.studentmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.studentmanagement.model.Student;
import com.student.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Display all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Save student
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).get();
    }
}