package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import java.util.List;

public interface StudentService {
    boolean addStudent(Student student);
    boolean deleteStudentById(Integer id);
    boolean updateStudent(Student student);
    Student getStudentById(Integer id);
    List<Student> getAllStudents();
    List<Student> searchStudentsByName(String name);
}
