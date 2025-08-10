package com.student.management.ui;

import com.student.management.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class StudentMainFrame extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;

    public StudentMainFrame(User user) {
        this.currentUser = user;
        
        // 设置窗口
        setTitle("学生信息管理系统 - 学生");
        setSize(800, 550);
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
        JPanel infoPanel = new PersonalInfoPanel();
        JPanel coursePanel = new CourseSelectionPanel();
        JPanel scorePanel = new ScoreQueryPanel();
        
        // 添加面板到选项卡
        tabbedPane.addTab("首页", new ImageIcon(), dashboardPanel, "学生首页");
        tabbedPane.addTab("个人信息", new ImageIcon(), infoPanel, "查看个人基本信息");
        tabbedPane.addTab("课程查询", new ImageIcon(), coursePanel, "查询选课信息");
        tabbedPane.addTab("成绩查询", new ImageIcon(), scorePanel, "查询考试成绩");
        
        // 添加到窗口
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
        
        // 添加状态栏
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createLoweredBevelBorder());
        JLabel statusLabel = new JLabel("当前用户: " + currentUser.getUsername() + " | 角色: 学生 | 欢迎使用学生信息管理系统");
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
                JOptionPane.showMessageDialog(StudentMainFrame.this,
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
        centerPanel.add(createFunctionCard("个人信息", "查看和修改个人信息", e -> tabbedPane.setSelectedIndex(1)));
        centerPanel.add(createFunctionCard("课程查询", "查询已选课程信息", e -> tabbedPane.setSelectedIndex(2)));
        centerPanel.add(createFunctionCard("成绩查询", "查询考试成绩", e -> tabbedPane.setSelectedIndex(3)));
        centerPanel.add(createFunctionCard("修改密码", "修改登录密码", e -> showChangePasswordDialog()));
        centerPanel.add(createFunctionCard("聊天室", "与教师和同学交流", e -> openChatRoom()));
        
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
    
    private void showChangePasswordDialog() {
        JOptionPane.showMessageDialog(this,
                "修改密码功能正在开发中...",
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
    
    // 内部类：个人信息面板
    class PersonalInfoPanel extends JPanel {
        public PersonalInfoPanel() {
            setLayout(new BorderLayout());
            // 这里实现个人信息查询的具体UI和功能
            
            JLabel label = new JLabel("个人信息功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
    
    // 内部类：课程查询面板
    class CourseSelectionPanel extends JPanel {
        public CourseSelectionPanel() {
            setLayout(new BorderLayout());
            // 这里实现课程查询的具体UI和功能
            
            JLabel label = new JLabel("课程查询功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
    
    // 内部类：成绩查询面板
    class ScoreQueryPanel extends JPanel {
        public ScoreQueryPanel() {
            setLayout(new BorderLayout());
            // 这里实现成绩查询的具体UI和功能
            
            JLabel label = new JLabel("成绩查询功能正在开发中...", JLabel.CENTER);
            label.setFont(new Font("宋体", Font.PLAIN, 18));
            add(label, BorderLayout.CENTER);
        }
    }
} 