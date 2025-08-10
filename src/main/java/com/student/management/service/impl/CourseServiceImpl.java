package com.student.management.service.impl;

import com.student.management.mapper.CourseMapper;
import com.student.management.model.Course;
import com.student.management.service.CourseService;
import com.student.management.utils.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class CourseServiceImpl implements CourseService {

    @Override
    public boolean addCourse(Course course) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            int result = mapper.insertCourse(course);
            sqlSession.commit();
            return result > 0;
        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
            return false;
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public boolean deleteCourse(String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            int result = mapper.deleteCourseById(courseId);
            sqlSession.commit();
            return result > 0;
        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
            return false;
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public boolean updateCourse(Course course) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            int result = mapper.updateCourse(course);
            sqlSession.commit();
            return result > 0;
        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
            return false;
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public Course getCourseById(String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            return mapper.getCourseById(courseId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Course> getAllCourses() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            return mapper.getAllCourses();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Course> searchCourses(Course criteria) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            return mapper.searchCourses(criteria);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Course> getCoursesByTeacher(String teacher) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            return mapper.getCoursesByTeacher(teacher);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public int getCourseCount() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            CourseMapper mapper = sqlSession.getMapper(CourseMapper.class);
            return mapper.getCourseCount();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }
} 