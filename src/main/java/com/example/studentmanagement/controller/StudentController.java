package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. 新增学生
    @PostMapping("/add")
    public String addStudent(@RequestBody Student student) {
        student.setCreateTime(LocalDateTime.now());
        boolean success = studentService.addStudent(student);
        return success ? "新增学生成功！" : "新增学生失败！";
    }

    // 2. 根据 ID 删除学生
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        boolean success = studentService.deleteStudentById(id);
        return success ? "删除学生成功！" : "删除学生失败（ID不存在）！";
    }

    // 3. 更新学生信息
    @PutMapping("/update")
    public String updateStudent(@RequestBody Student student) {
        boolean success = studentService.updateStudent(student);
        return success ? "更新学生成功！" : "更新学生失败（ID不存在）！";
    }

    // 4. 根据 ID 查询学生
    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    // 5. 查询所有学生
    @GetMapping("/list")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // 6. 模糊查询学生（适配 Service 方法名）
    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String name) {
        return studentService.searchStudentsByName(name);
    }
}