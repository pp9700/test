package com.student.management.mapper;

import com.student.management.model.Score;
import java.util.List;

public interface ScoreMapper {
    // 插入成绩
    int insertScore(Score score);
    
    // 根据ID删除成绩
    int deleteScoreById(int id);
    
    // 根据学生ID和课程ID删除成绩
    int deleteScoreByStudentAndCourse(String studentId, String courseId);
    
    // 更新成绩
    int updateScore(Score score);
    
    // 根据ID查询成绩
    Score getScoreById(int id);
    
    // 查询所有成绩
    List<Score> getAllScores();
    
    // 根据学生ID查询成绩
    List<Score> getScoresByStudentId(String studentId);
    
    // 根据课程ID查询成绩
    List<Score> getScoresByCourseId(String courseId);
    
    // 根据学生ID和课程ID查询成绩
    Score getScoreByStudentAndCourse(String studentId, String courseId);
    
    // 获取学生的平均成绩
    Float getAverageScoreByStudentId(String studentId);
    
    // 获取课程的平均成绩
    Float getAverageScoreByCourseId(String courseId);
    
    // 获取所有成绩（连表查询，包含学生名称和课程名称）
    List<Score> getAllScoresWithDetails();
    
    // 获取成绩总数
    int getScoreCount();
} 