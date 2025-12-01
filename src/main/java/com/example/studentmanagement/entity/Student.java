package com.example.studentmanagement.entity;

import java.time.LocalDateTime;

public class Student {
    private Integer id;
    private String name;
    private Integer age;
    private String gender;
    private String studentNo;
    private LocalDateTime createTime;

    // 所有字段的 getter/setter（必须完整）
    //存在替换方法，但是之前没有调整通过
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}
