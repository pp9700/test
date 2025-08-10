package com.student.management.service;

import com.student.management.model.Student;
import java.util.List;

public interface StudentService {
    // 添加学生
    boolean addStudent(Student student);
    
    // 删除学生
    boolean deleteStudent(String studentId);
    
    // 更新学生信息
    boolean updateStudent(Student student);
    
    // 根据学号获取学生
    Student getStudentById(String studentId);
    
    // 获取所有学生
    List<Student> getAllStudents();
    
    // 根据条件搜索学生
    List<Student> searchStudents(Student criteria);
    
    // 按班级查询学生
    List<Student> getStudentsByClassName(String className);
    
    // 按院系查询学生
    List<Student> getStudentsByDepartment(String department);
} 