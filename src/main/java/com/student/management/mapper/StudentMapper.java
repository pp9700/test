package com.student.management.mapper;

import com.student.management.model.Student;
import java.util.List;

public interface StudentMapper {
    // 插入学生信息
    int insertStudent(Student student);
    
    // 根据学号删除学生
    int deleteStudentById(String studentId);
    
    // 更新学生信息
    int updateStudent(Student student);
    
    // 根据学号查询学生
    Student getStudentById(String studentId);
    
    // 查询所有学生
    List<Student> getAllStudents();
    
    // 根据条件查询学生
    List<Student> searchStudents(Student student);
    
    // 根据班级查询学生
    List<Student> getStudentsByClassName(String className);
    
    // 根据院系查询学生
    List<Student> getStudentsByDepartment(String department);
} 