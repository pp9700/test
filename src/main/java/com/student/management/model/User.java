package com.student.management.model;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String role;
    private String realName;
    private Date lastLogin;
} 