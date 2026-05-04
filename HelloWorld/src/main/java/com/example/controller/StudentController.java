package com.example.controller;

import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getStudent() {
        return service.getAllStudents();
    }

    @GetMapping("/{rno}")
    public Student getStudentByrno(@PathVariable int rno) {
        return service.getStudentByRno(rno);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.addStudent(student);
    }

    @PutMapping("/{rno}")
    public Student updateStudent(@PathVariable int rno, @RequestBody Student student) {
        return service.updateStudent(rno, student);
    }

    @DeleteMapping("/{rno}")
    public String deleteStudent(@PathVariable int rno) {
        return service.deleteStudent(rno);
    }
}