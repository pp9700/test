package com.student.management.service;

import com.student.management.model.Course;
import java.util.List;

public interface CourseService {
    // 添加课程
    boolean addCourse(Course course);
    
    // 删除课程
    boolean deleteCourse(String courseId);
    
    // 更新课程信息
    boolean updateCourse(Course course);
    
    // 根据课程编号获取课程
    Course getCourseById(String courseId);
    
    // 获取所有课程
    List<Course> getAllCourses();
    
    // 根据条件搜索课程
    List<Course> searchCourses(Course criteria);
    
    // 按教师查询课程
    List<Course> getCoursesByTeacher(String teacher);
    
    // 获取课程总数
    int getCourseCount();
} 