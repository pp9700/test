package com.student.management.service;

import com.student.management.model.User;
import java.util.List;

public interface UserService {
    // 用户登录
    User login(String username, String password);
    
    // 添加用户
    boolean addUser(User user);
    
    // 更新用户
    boolean updateUser(User user);
    
    // 删除用户
    boolean deleteUser(String username);
    
    // 根据用户名查询
    User getUserByUsername(String username);
    
    // 获取所有用户
    List<User> getAllUsers();
    
    // 修改密码
    boolean changePassword(String username, String oldPassword, String newPassword);
    
    // 更新最后登录时间
    boolean updateLastLoginTime(String username);
} 