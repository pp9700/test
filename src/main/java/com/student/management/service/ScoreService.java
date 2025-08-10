package com.student.management.service;

import com.student.management.model.Score;
import java.util.List;

public interface ScoreService {
    // 添加成绩
    boolean addScore(Score score);
    
    // 删除成绩
    boolean deleteScore(int id);
    
    // 根据学生和课程删除成绩
    boolean deleteScoreByStudentAndCourse(String studentId, String courseId);
    
    // 更新成绩
    boolean updateScore(Score score);
    
    // 根据ID获取成绩
    Score getScoreById(int id);
    
    // 获取所有成绩
    List<Score> getAllScores();
    
    // 获取学生的所有成绩
    List<Score> getScoresByStudentId(String studentId);
    
    // 获取课程的所有成绩
    List<Score> getScoresByCourseId(String courseId);
    
    // 根据学生和课程获取成绩
    Score getScoreByStudentAndCourse(String studentId, String courseId);
    
    // 获取学生的平均成绩
    Float getAverageScoreByStudentId(String studentId);
    
    // 获取课程的平均成绩
    Float getAverageScoreByCourseId(String courseId);
    
    // 获取所有成绩（包含学生和课程信息）
    List<Score> getAllScoresWithDetails();
    
    // 获取成绩总数
    int getScoreCount();
} 