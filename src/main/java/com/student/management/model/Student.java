package com.student.management.model;

import lombok.Data;
import java.util.Date;

@Data
public class Student {
    private Integer id;
    private String studentId;
    private String name;
    private String gender;
    private Integer age;
    private String className;
    private String department;
    private String phone;
    private String email;
    private String address;
    private Date entryDate;
    private Date createdAt;
    private Date updatedAt;
} 