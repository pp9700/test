package com.student.management.utils;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;

public class MyBatisUtil {
    private static SqlSessionFactory sqlSessionFactory;
    
    static {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("初始化MyBatis失败", e);
        }
    }
    
    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
    
    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession();
    }
    
    public static void closeSqlSession(SqlSession sqlSession) {
        if (sqlSession != null) {
            sqlSession.close();
        }
    }
    
    public static void commitAndClose(SqlSession sqlSession) {
        if (sqlSession != null) {
            try {
                sqlSession.commit();
            } finally {
                sqlSession.close();
            }
        }
    }
    
    public static void rollbackAndClose(SqlSession sqlSession) {
        if (sqlSession != null) {
            try {
                sqlSession.rollback();
            } finally {
                sqlSession.close();
            }
        }
    }
} 