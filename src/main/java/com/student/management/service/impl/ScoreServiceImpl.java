package com.student.management.service.impl;

import com.student.management.mapper.ScoreMapper;
import com.student.management.model.Score;
import com.student.management.service.ScoreService;
import com.student.management.utils.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class ScoreServiceImpl implements ScoreService {

    @Override
    public boolean addScore(Score score) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            int result = mapper.insertScore(score);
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
    public boolean deleteScore(int id) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            int result = mapper.deleteScoreById(id);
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
    public boolean deleteScoreByStudentAndCourse(String studentId, String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            int result = mapper.deleteScoreByStudentAndCourse(studentId, courseId);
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
    public boolean updateScore(Score score) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            int result = mapper.updateScore(score);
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
    public Score getScoreById(int id) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getScoreById(id);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Score> getAllScores() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getAllScores();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Score> getScoresByStudentId(String studentId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getScoresByStudentId(studentId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Score> getScoresByCourseId(String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getScoresByCourseId(courseId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public Score getScoreByStudentAndCourse(String studentId, String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getScoreByStudentAndCourse(studentId, courseId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public Float getAverageScoreByStudentId(String studentId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getAverageScoreByStudentId(studentId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public Float getAverageScoreByCourseId(String courseId) {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getAverageScoreByCourseId(courseId);
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public List<Score> getAllScoresWithDetails() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getAllScoresWithDetails();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }

    @Override
    public int getScoreCount() {
        SqlSession sqlSession = MyBatisUtil.getSqlSession();
        try {
            ScoreMapper mapper = sqlSession.getMapper(ScoreMapper.class);
            return mapper.getScoreCount();
        } finally {
            MyBatisUtil.closeSqlSession(sqlSession);
        }
    }
} 