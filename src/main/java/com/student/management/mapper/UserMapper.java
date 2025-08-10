package com.student.management.mapper;

import com.student.management.model.User;
import java.util.List;

public interface UserMapper {
    // 用户登录验证
    User login(User user);
    
    // 添加用户
    int insertUser(User user);
    
    // 更新用户信息
    int updateUser(User user);
    
    // 删除用户
    int deleteUser(String username);
    
    // 根据用户名查询用户
    User getUserByUsername(String username);
    
    // 查询所有用户
    List<User> getAllUsers();
    
    // 更新最后登录时间
    int updateLastLogin(String username);
    
    // 更改密码
    int changePassword(String username, String newPassword);
}