package com.student.management.ui;

import com.student.management.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class TeacherMainFrame extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;

    public TeacherMainFrame(User user) {
        this.currentUser = user;
        
        // 设置窗口
        setTitle("学生信息管理系统 - 教师");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // 初始化组件
        initComponents();
        
        // 设置窗口关闭事件
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logout();
            }
        });
    }
    
    private void initComponents() {
        // 创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        
        // 系统菜单
        JMenu systemMenu = new JMenu("系统");
        JMenuItem logoutItem = new JMenuItem("注销");
        JMenuItem exitItem = new JMenuItem("退出");
        systemMenu.add(logoutItem);
        systemMenu.addSeparator();
        systemMenu.add(exitItem);
        
        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        JMenuItem aboutItem = new JMenuItem("关于");
        helpMenu.add(aboutItem);
        
        // 添加聊天菜单
        JMenu chatMenu = new JMenu("聊天");
        JMenuItem openChatItem = new JMenuItem("打开聊天室");
        chatMenu.add(openChatItem);
        
        // 添加菜单到菜单栏
        menuBar.add(systemMenu);
        menuBar.add(chatMenu);
        menuBar.add(helpMenu);
        
        // 设置菜单栏
        setJMenuBar(menuBar);
        
        // 创建Tab页面
        tabbedPane = new JTabbedPane();
        
        // 创建各功能面板
        JPanel dashboardPanel = createDashboardPanel();
        JPanel studentPanel = new StudentViewPanel();
        JPanel coursePanel = new CourseViewPanel();
        JPanel scorePanel = new ScoreManagementPanel();
        
        // 添加面板到选项卡
        tabbedPane.addTab("首页", new ImageIcon(), dashboardPanel, "教师首页");
        tabbedPane.addTab("学生查询", new ImageIcon(), studentPanel, "查看学生信息");
        tabbedPane.addTab("课程管理", new ImageIcon(), coursePanel, "管理课程信息");
        tabbedPane.addTab("成绩管理", new ImageIcon(), scorePanel, "管理学生成绩");
        
        // 添加到窗口
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
        
        // 添加状态栏
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createLoweredBevelBorder());
        JLabel statusLabel = new JLabel("当前用户: " + currentUser.getUsername() + " | 角色: 教师 | 欢迎使用学生信息管理系统");
        statusPanel.add(statusLabel, BorderLayout.WEST);
        getContentPane().add(statusPanel, BorderLayout.SOUTH);
        
        // 添加事件监听
        logoutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
        
        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        // 添加聊天室打开事件
        openChatItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openChatRoom();
            }
        });
        
        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(TeacherMainFrame.this,
                        "学生信息管理系统 v1.0\n作者：葛丽雯\n版权所有 © 2025",
                        "关于",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    /**
     * 打开聊天室
     */
    private void openChatRoom() {
        SwingUtilities.invokeLater(() -> {
            ChatFrame chatFrame = new ChatFrame(currentUser.getUsername());
            chatFrame.setVisible(true);
        });
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // 顶部欢迎信息
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel welcomeLabel = new JLabel("欢迎使用学生信息管理系统，" + currentUser.getRealName() + "！");
        welcomeLabel.setFont(new Font("宋体", Font.BOLD, 24));
        welcomePanel.add(welcomeLabel);
        
        // 中间功能区
        JPanel centerPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 创建功能卡片
        centerPanel.add(createFunctionCard("查看学生", "查询班级学生信息", e -> tabbedPane.setSelectedIndex(1)));
        centerPanel.add(createFunctionCard("课程管理", "管理教学课程", e -> tabbedPane.setSelectedIndex(2)));
        centerPanel.add(createFunctionCard("成绩录入", "录入学生成绩", e -> tabbedPane.setSelectedIndex(3)));
        centerPanel.add(createFunctionCard("个人设置", "修改个人信息", e -> showPersonalSettings()));
        centerPanel.add(createFunctionCard("聊天室", "与学生和教师交流", e -> openChatRoom()));
        
        // 组合面板
        panel.add(welcomePanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFunctionCard(String title, String desc, ActionListener listener) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("宋体", Font.BOLD, 18));
        
        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(new Font("宋体", Font.PLAIN, 14));
        
        JButton button = new JButton("进入");
        button.addActionListener(listener);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(descLabel, BorderLayout.CENTER);
        panel.add(button, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void showPersonalSettings() {
        JOptionPane.showMessageDialog(this,
                "个人设置功能正在开发中...",
                "功能开发中",
                JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void logout() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "确定要注销吗？",
                "注销确认",
                JOptionPane.YES_NO_OPTION);
                
        if (option == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    // 内部类：学生查看面板
    class StudentViewPanel extends JPanel {
        public StudentViewPanel() {
            setLayout(new BorderLayout());
            // 这里实现学生查询的具体UI和功能
            
            JLabel label = new JLabel("学生查询功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
    
    // 内部类：课程查看面板
    class CourseViewPanel extends JPanel {
        public CourseViewPanel() {
            setLayout(new BorderLayout());
            // 这里实现课程管理的具体UI和功能
            
            JLabel label = new JLabel("课程管理功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
    
    // 内部类：成绩管理面板
    class ScoreManagementPanel extends JPanel {
        public ScoreManagementPanel() {
            setLayout(new BorderLayout());
            // 这里实现成绩管理的具体UI和功能
            
            JLabel label = new JLabel("成绩管理功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
} 