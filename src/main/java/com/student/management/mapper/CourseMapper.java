package com.student.management.mapper;

import com.student.management.model.Course;
import java.util.List;

public interface CourseMapper {
    // 添加课程
    int insertCourse(Course course);
    
    // 根据课程编号删除课程
    int deleteCourseById(String courseId);
    
    // 更新课程信息
    int updateCourse(Course course);
    
    // 根据课程编号查询课程
    Course getCourseById(String courseId);
    
    // 查询所有课程
    List<Course> getAllCourses();
    
    // 根据条件查询课程
    List<Course> searchCourses(Course course);
    
    // 根据教师名查询课程
    List<Course> getCoursesByTeacher(String teacher);
    
    // 获取课程总数
    int getCourseCount();
} 