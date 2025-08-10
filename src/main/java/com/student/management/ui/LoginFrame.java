package com.student.management.ui;

import com.student.management.model.User;
import com.student.management.service.UserService;
import com.student.management.service.impl.UserServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;
    private JComboBox<String> roleComboBox;
    
    private UserService userService;

    public LoginFrame() {
        // 初始化Service
        this.userService = new UserServiceImpl();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 设置窗口标题和大小
        setTitle("学生信息管理系统 - 登录");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // 居中显示
        setResizable(false); // 固定大小

        // 创建面板
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // 标题标签
        JLabel titleLabel = new JLabel("学生信息管理系统");
        titleLabel.setFont(new Font("宋体", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(titleLabel, gbc);

        // 用户名标签和文本框
        JLabel usernameLabel = new JLabel("用户名:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(usernameLabel, gbc);

        usernameField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(usernameField, gbc);

        // 密码标签和文本框
        JLabel passwordLabel = new JLabel("密码:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(20);
        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(passwordField, gbc);

        // 角色选择
        JLabel roleLabel = new JLabel("角色:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(roleLabel, gbc);

        String[] roles = {"管理员", "教师", "学生"};
        roleComboBox = new JComboBox<>(roles);
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(roleComboBox, gbc);

        // 登录和退出按钮
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        loginButton = new JButton("登录");
        loginButton.setPreferredSize(new Dimension(100, 30));
        exitButton = new JButton("退出");
        exitButton.setPreferredSize(new Dimension(100, 30));

        buttonPanel.add(loginButton);
        buttonPanel.add(exitButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        // 版权信息
        JLabel copyrightLabel = new JLabel("版权所有 © 2025 学生信息管理系统", JLabel.CENTER);
        copyrightLabel.setFont(new Font("宋体", Font.PLAIN, 12));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(copyrightLabel, gbc);

        // 添加登录按钮事件
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
        
        // 添加密码框回车事件
        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        // 添加退出按钮事件
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // 设置面板到窗口
        setContentPane(panel);
        
        // 设置背景色
        panel.setBackground(new Color(240, 240, 255));
        buttonPanel.setBackground(new Color(240, 240, 255));
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String selectedRole = "";
        
        // 获取选择的角色
        switch(roleComboBox.getSelectedIndex()) {
            case 0:
                selectedRole = "admin";
                break;
            case 1:
                selectedRole = "teacher";
                break;
            case 2:
                selectedRole = "student";
                break;
        }
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "用户名和密码不能为空!", "登录失败", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // 使用Service进行登录
            User loggedInUser = userService.login(username, password);
            
            if (loggedInUser != null && loggedInUser.getRole().equals(selectedRole)) {
                // 更新最后登录时间
                userService.updateLastLoginTime(username);
                
                // 登录成功，打开主窗口
                JOptionPane.showMessageDialog(this, "登录成功!", "欢迎", JOptionPane.INFORMATION_MESSAGE);
                
                // 根据角色打开不同的界面
                switch(selectedRole) {
                    case "admin":
                        openAdminMainFrame(loggedInUser);
                        break;
                    case "teacher":
                        openTeacherMainFrame(loggedInUser);
                        break;
                    case "student":
                        openStudentMainFrame(loggedInUser);
                        break;
                }
                
                // 关闭登录窗口
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "用户名、密码或角色错误!", "登录失败", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "登录过程中发生错误: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openAdminMainFrame(User user) {
        SwingUtilities.invokeLater(() -> {
            AdminMainFrame adminFrame = new AdminMainFrame(user);
            adminFrame.setVisible(true);
        });
    }
    
    private void openTeacherMainFrame(User user) {
        SwingUtilities.invokeLater(() -> {
            TeacherMainFrame teacherFrame = new TeacherMainFrame(user);
            teacherFrame.setVisible(true);
        });
    }
    
    private void openStudentMainFrame(User user) {
        SwingUtilities.invokeLater(() -> {
            StudentMainFrame studentFrame = new StudentMainFrame(user);
            studentFrame.setVisible(true);
        });
    }
} 