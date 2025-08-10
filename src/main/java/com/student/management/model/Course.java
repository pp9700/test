package com.student.management.model;

import lombok.Data;

@Data
public class Course {
    private Integer id;
    private String courseId;
    private String name;
    private Float credit;
    private String teacher;
    private String description;
} 