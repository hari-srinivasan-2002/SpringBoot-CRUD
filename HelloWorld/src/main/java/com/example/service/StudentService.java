package com.example.service;

import com.example.model.Student;
import com.example.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    // 🔒 Encapsulation (good practice)
    private final List<Student> std = new ArrayList<>();

    // 🔹 Constructor (initial data)
    public StudentService() {
        std.add(new Student(1, "Hari", "AI"));
        std.add(new Student(2, "Ram", "ML"));
        std.add(new Student(3, "Kodi", "IOT"));
    }

    // 🔹 Get all students
    public List<Student> getAllStudents() {
        return std;
    }

    // 🔹 Get student by ID
    public Student getStudentByRno(int rno) {
        for (Student s : std) {
            if (s.getRno() == rno) {
                return s;
            }
        }
        throw new StudentNotFoundException("Student not found with id: " + rno);
    }

    // 🔹 Add new student
    public Student addStudent(Student student) {
        std.add(student);
        return student;
    }

    // 🔹 Update student
    public Student updateStudent(int rno, Student updatedStudent) {
        for (Student s : std) {
            if (s.getRno() == rno) {
                s.setName(updatedStudent.getName());
                s.setTechnology(updatedStudent.getTechnology());
                return s;
            }
        }
        throw new StudentNotFoundException("Student not found with id: " + rno);
    }

    // 🔹 Delete student
    public String deleteStudent(int rno) {
        for (Student s : std) {
            if (s.getRno() == rno) {
                std.remove(s);
                return "Student deleted successfully";
            }
        }
        throw new StudentNotFoundException("Cannot delete. Student not found with id: " + rno);
    }
}