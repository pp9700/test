package com.student.management.service.impl;

import com.student.management.mapper.StudentMapper;
import com.student.management.model.Student;
import com.student.management.service.StudentService;
import com.student.management.utils.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    @Override
    public boolean addStudent(Student student) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            int result = mapper.insertStudent(student);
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
    public boolean deleteStudent(String studentId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            int result = mapper.deleteStudentById(studentId);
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
    public boolean updateStudent(Student student) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            int result = mapper.updateStudent(student);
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
    public Student getStudentById(String studentId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.getStudentById(studentId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Student> getAllStudents() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.getAllStudents();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Student> searchStudents(Student criteria) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.searchStudents(criteria);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Student> getStudentsByClassName(String className) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.getStudentsByClassName(className);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Student> getStudentsByDepartment(String department) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
            return mapper.getStudentsByDepartment(department);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }
} 