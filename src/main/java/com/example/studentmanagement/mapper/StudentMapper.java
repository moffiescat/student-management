package com.example.studentmanagement.mapper;

import com.example.studentmanagement.entity.Student;
import org.apache.ibatis.annotations.*;
import java.util.List;

// MyBatis 原生 @Mapper 注解（必须有）
@Mapper
public interface StudentMapper {
    // 1. 新增学生
    @Insert("INSERT INTO student (name, age, gender, student_no, create_time) " +
            "VALUES (#{name}, #{age}, #{gender}, #{studentNo}, #{createTime})")
    int addStudent(Student student);

    // 2. 根据 ID 删除学生
    @Delete("DELETE FROM student WHERE id = #{id}")
    int deleteStudentById(Integer id);

    // 3. 更新学生信息
    @Update("<script>" +
            "UPDATE student " +
            "<set>" +
            "   <if test='name != null'>name = #{name},</if>" +
            "   <if test='age != null'>age = #{age},</if>" +
            "   <if test='gender != null'>gender = #{gender},</if>" +
            "   <if test='studentNo != null'>student_no = #{studentNo}</if>" +
            "</set>" +
            "WHERE id = #{id}" +
            "</script>")
    int updateStudent(Student student);

    // 4. 根据 ID 查询学生
    @Select("SELECT id, name, age, gender, student_no AS studentNo, create_time AS createTime " +
            "FROM student WHERE id = #{id}")
    Student getStudentById(Integer id);

    // 5. 查询所有学生
    @Select("SELECT id, name, age, gender, student_no AS studentNo, create_time AS createTime FROM student")
    List<Student> getAllStudents();

    // 6. 模糊查询学生（根据姓名）
    @Select("SELECT id, name, age, gender, student_no AS studentNo, create_time AS createTime " +
            "FROM student WHERE name LIKE CONCAT('%', #{name}, '%')")
    List<Student> searchStudentsByName(String name);
}
