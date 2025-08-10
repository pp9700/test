package com.student.management.model;

import lombok.Data;
import java.util.Date;

@Data
public class Score {
    private Integer id;
    private String studentId;
    private String courseId;
    private Float score;
    private Date examDate;
    
    // 扩展字段 - 不在数据库表中
    private String studentName;
    private String courseName;
} 