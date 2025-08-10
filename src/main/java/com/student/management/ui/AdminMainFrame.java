package com.student.management.ui;

import com.student.management.model.Course;
import com.student.management.model.Student;
import com.student.management.model.User;
import com.student.management.model.Score;
import com.student.management.service.CourseService;
import com.student.management.service.ScoreService;
import com.student.management.service.StudentService;
import com.student.management.service.UserService;
import com.student.management.service.impl.CourseServiceImpl;
import com.student.management.service.impl.ScoreServiceImpl;
import com.student.management.service.impl.StudentServiceImpl;
import com.student.management.service.impl.UserServiceImpl;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AdminMainFrame extends JFrame {
    private User currentUser;
    private JTabbedPane tabbedPane;
    
    // 各功能面板
    private StudentManagementPanel studentPanel;
    private CourseManagementPanel coursePanel;
    private ScoreManagementPanel scorePanel;
    private UserManagementPanel userPanel;
    private JPanel dashboardPanel;
    
    // 服务类
    private StudentService studentService;
    private CourseService courseService;
    private ScoreService scoreService;
    private UserService userService;

    public AdminMainFrame(User user) {
        this.currentUser = user;
        
        // 初始化服务类
        this.studentService = new StudentServiceImpl();
        this.courseService = new CourseServiceImpl();
        this.scoreService = new ScoreServiceImpl();
        this.userService = new UserServiceImpl();
        
        // 设置窗口
        setTitle("学生信息管理系统 - 管理员");
        setSize(1000, 700);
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
        dashboardPanel = createDashboardPanel();
        studentPanel = new StudentManagementPanel();
        coursePanel = new CourseManagementPanel();
        scorePanel = new ScoreManagementPanel();
        userPanel = new UserManagementPanel();
        
        // 添加面板到选项卡
        tabbedPane.addTab("控制台", new ImageIcon(), dashboardPanel, "系统概览");
        tabbedPane.addTab("学生管理", new ImageIcon(), studentPanel, "管理学生信息");
        tabbedPane.addTab("课程管理", new ImageIcon(), coursePanel, "管理课程信息");
        tabbedPane.addTab("成绩管理", new ImageIcon(), scorePanel, "管理学生成绩");
        tabbedPane.addTab("用户管理", new ImageIcon(), userPanel, "管理系统用户");
        
        // 添加到窗口
        getContentPane().add(tabbedPane, BorderLayout.CENTER);
        
        // 添加状态栏
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createLoweredBevelBorder());
        JLabel statusLabel = new JLabel("当前用户: " + currentUser.getUsername() + " | 角色: 管理员 | 欢迎使用学生信息管理系统");
        statusPanel.add(statusLabel, BorderLayout.WEST);
        
        // 添加时间标签
        JLabel timeLabel = new JLabel();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        timeLabel.setText(sdf.format(new Date()));
        statusPanel.add(timeLabel, BorderLayout.EAST);
        
        // 启动定时器更新时间
        Timer timer = new Timer(1000, e -> {
            timeLabel.setText(sdf.format(new Date()));
        });
        timer.start();
        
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
                JOptionPane.showMessageDialog(AdminMainFrame.this,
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
        panel.setBackground(new Color(240, 240, 255));
        
        // 顶部欢迎信息
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(new Color(240, 240, 255));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel welcomeLabel = new JLabel("欢迎使用学生信息管理系统，" + currentUser.getRealName() + "！");
        welcomeLabel.setFont(new Font("宋体", Font.BOLD, 24));
        welcomePanel.add(welcomeLabel);
        
        // 中间统计信息
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBackground(new Color(240, 240, 255));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 获取统计信息
        int studentCount = studentService.getAllStudents().size();
        int courseCount = courseService.getCourseCount();
        int scoreCount = scoreService.getScoreCount();
        int userCount = userService.getAllUsers().size();
        
        // 创建统计卡片
        statsPanel.add(createStatCard("学生总数", String.valueOf(studentCount), "学生"));
        statsPanel.add(createStatCard("课程总数", String.valueOf(courseCount), "课程"));
        statsPanel.add(createStatCard("成绩记录", String.valueOf(scoreCount), "条记录"));
        statsPanel.add(createStatCard("系统用户", String.valueOf(userCount), "用户"));
        
        // 底部快捷操作
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        actionPanel.setBackground(new Color(240, 240, 255));
        
        JButton addStudentBtn = new JButton("添加学生");
        JButton addCourseBtn = new JButton("添加课程");
        JButton addScoreBtn = new JButton("录入成绩");
        JButton addUserBtn = new JButton("添加用户");
        JButton openChatBtn = new JButton("聊天室");
        
        actionPanel.add(addStudentBtn);
        actionPanel.add(addCourseBtn);
        actionPanel.add(addScoreBtn);
        actionPanel.add(addUserBtn);
        actionPanel.add(openChatBtn);
        
        // 添加快捷按钮事件
        addStudentBtn.addActionListener(e -> {
            tabbedPane.setSelectedIndex(1); // 切换到学生管理
            studentPanel.showAddStudentDialog();
        });
        addCourseBtn.addActionListener(e -> tabbedPane.setSelectedIndex(2)); // 切换到课程管理
        addScoreBtn.addActionListener(e -> tabbedPane.setSelectedIndex(3)); // 切换到成绩管理
        addUserBtn.addActionListener(e -> tabbedPane.setSelectedIndex(4)); // 切换到用户管理
        openChatBtn.addActionListener(e -> openChatRoom()); // 打开聊天室
        
        // 组合面板
        panel.add(welcomePanel, BorderLayout.NORTH);
        panel.add(statsPanel, BorderLayout.CENTER);
        panel.add(actionPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, String unit) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("宋体", Font.PLAIN, 18));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("宋体", Font.BOLD, 36));
        valueLabel.setForeground(new Color(41, 128, 185));
        
        JLabel unitLabel = new JLabel(unit);
        unitLabel.setFont(new Font("宋体", Font.PLAIN, 14));
        
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(valueLabel);
        centerPanel.add(unitLabel);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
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
    
    // 内部类：学生管理面板
    class StudentManagementPanel extends JPanel {
        private JTable studentTable;
        private DefaultTableModel tableModel;
        private JTextField searchField;
        private JComboBox<String> searchTypeComboBox;
        private JButton searchButton;
        private JButton addButton;
        private JButton editButton;
        private JButton deleteButton;
        private JButton refreshButton;
        
        public StudentManagementPanel() {
            setLayout(new BorderLayout());
            
            // 创建顶部搜索面板
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            searchPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), 
                    "搜索", TitledBorder.LEFT, TitledBorder.TOP));
                    
            searchPanel.add(new JLabel("搜索类型: "));
            String[] searchTypes = {"学号", "姓名", "班级", "院系"};
            searchTypeComboBox = new JComboBox<>(searchTypes);
            searchPanel.add(searchTypeComboBox);
            
            searchPanel.add(new JLabel("关键词: "));
            searchField = new JTextField(20);
            searchPanel.add(searchField);
            
            searchButton = new JButton("搜索");
            searchPanel.add(searchButton);
            
            refreshButton = new JButton("刷新");
            searchPanel.add(refreshButton);
            
            // 创建表格
            String[] columnNames = {"ID", "学号", "姓名", "性别", "年龄", "班级", "院系", "电话", "邮箱"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // 使表格不可编辑
                }
            };
            studentTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(studentTable);
            
            // 设置表格列宽
            studentTable.getColumnModel().getColumn(0).setPreferredWidth(50);
            studentTable.getColumnModel().getColumn(1).setPreferredWidth(100);
            studentTable.getColumnModel().getColumn(2).setPreferredWidth(100);
            studentTable.getColumnModel().getColumn(3).setPreferredWidth(60);
            studentTable.getColumnModel().getColumn(4).setPreferredWidth(60);
            studentTable.getColumnModel().getColumn(5).setPreferredWidth(120);
            studentTable.getColumnModel().getColumn(6).setPreferredWidth(120);
            studentTable.getColumnModel().getColumn(7).setPreferredWidth(120);
            studentTable.getColumnModel().getColumn(8).setPreferredWidth(150);
            
            // 创建按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            addButton = new JButton("添加学生");
            editButton = new JButton("编辑学生");
            deleteButton = new JButton("删除学生");
            
            buttonPanel.add(addButton);
            buttonPanel.add(editButton);
            buttonPanel.add(deleteButton);
            
            // 组装面板
            add(searchPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);
            
            // 添加事件监听
            searchButton.addActionListener(e -> searchStudents());
            refreshButton.addActionListener(e -> refreshStudentTable());
            addButton.addActionListener(e -> showAddStudentDialog());
            editButton.addActionListener(e -> showEditStudentDialog());
            deleteButton.addActionListener(e -> deleteStudent());
            
            // 双击表格行编辑
            studentTable.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        showEditStudentDialog();
                    }
                }
            });
            
            // 初始化表格数据
            refreshStudentTable();
        }
        
        // 刷新表格数据
        private void refreshStudentTable() {
            tableModel.setRowCount(0); // 清空表格
            
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                Object[] rowData = {
                    student.getId(),
                    student.getStudentId(),
                    student.getName(),
                    student.getGender(),
                    student.getAge(),
                    student.getClassName(),
                    student.getDepartment(),
                    student.getPhone(),
                    student.getEmail()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 搜索学生
        private void searchStudents() {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) {
                refreshStudentTable();
                return;
            }
            
            int searchType = searchTypeComboBox.getSelectedIndex();
            Student criteria = new Student();
            
            switch (searchType) {
                case 0: // 学号
                    criteria.setStudentId(keyword);
                    break;
                case 1: // 姓名
                    criteria.setName(keyword);
                    break;
                case 2: // 班级
                    criteria.setClassName(keyword);
                    break;
                case 3: // 院系
                    criteria.setDepartment(keyword);
                    break;
            }
            
            tableModel.setRowCount(0); // 清空表格
            
            List<Student> students = studentService.searchStudents(criteria);
            for (Student student : students) {
                Object[] rowData = {
                    student.getId(),
                    student.getStudentId(),
                    student.getName(),
                    student.getGender(),
                    student.getAge(),
                    student.getClassName(),
                    student.getDepartment(),
                    student.getPhone(),
                    student.getEmail()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 显示添加学生对话框
        public void showAddStudentDialog() {
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "添加学生", true);
            dialog.setSize(400, 500);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(10, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("学号:"));
            JTextField studentIdField = new JTextField();
            formPanel.add(studentIdField);
            
            formPanel.add(new JLabel("姓名:"));
            JTextField nameField = new JTextField();
            formPanel.add(nameField);
            
            formPanel.add(new JLabel("性别:"));
            JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
            formPanel.add(genderComboBox);
            
            formPanel.add(new JLabel("年龄:"));
            JTextField ageField = new JTextField();
            formPanel.add(ageField);
            
            formPanel.add(new JLabel("班级:"));
            JTextField classNameField = new JTextField();
            formPanel.add(classNameField);
            
            formPanel.add(new JLabel("院系:"));
            JTextField departmentField = new JTextField();
            formPanel.add(departmentField);
            
            formPanel.add(new JLabel("电话:"));
            JTextField phoneField = new JTextField();
            formPanel.add(phoneField);
            
            formPanel.add(new JLabel("邮箱:"));
            JTextField emailField = new JTextField();
            formPanel.add(emailField);
            
            formPanel.add(new JLabel("地址:"));
            JTextField addressField = new JTextField();
            formPanel.add(addressField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String studentId = studentIdField.getText().trim();
                String name = nameField.getText().trim();
                String gender = (String) genderComboBox.getSelectedItem();
                String ageText = ageField.getText().trim();
                String className = classNameField.getText().trim();
                String department = departmentField.getText().trim();
                String phone = phoneField.getText().trim();
                String email = emailField.getText().trim();
                String address = addressField.getText().trim();
                
                // 数据验证
                if (studentId.isEmpty() || name.isEmpty() || gender.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "学号、姓名和性别为必填项!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int age = 0;
                try {
                    if (!ageText.isEmpty()) {
                        age = Integer.parseInt(ageText);
                        if (age <= 0) {
                            throw new NumberFormatException("年龄必须大于0");
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的年龄!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 创建学生对象
                Student student = new Student();
                student.setStudentId(studentId);
                student.setName(name);
                student.setGender(gender);
                if (!ageText.isEmpty()) {
                    student.setAge(age);
                }
                student.setClassName(className);
                student.setDepartment(department);
                student.setPhone(phone);
                student.setEmail(email);
                student.setAddress(address);
                student.setEntryDate(new Date());
                
                // 保存学生信息
                boolean success = studentService.addStudent(student);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "学生添加成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshStudentTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "学生添加失败，请检查数据是否重复!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 显示编辑学生对话框
        private void showEditStudentDialog() {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要编辑的学生!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String studentId = tableModel.getValueAt(selectedRow, 1).toString();
            Student student = studentService.getStudentById(studentId);
            
            if (student == null) {
                JOptionPane.showMessageDialog(this, "获取学生信息失败!", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "编辑学生", true);
            dialog.setSize(400, 500);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(10, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("学号:"));
            JTextField studentIdField = new JTextField(student.getStudentId());
            studentIdField.setEditable(false); // 学号不可编辑
            formPanel.add(studentIdField);
            
            formPanel.add(new JLabel("姓名:"));
            JTextField nameField = new JTextField(student.getName());
            formPanel.add(nameField);
            
            formPanel.add(new JLabel("性别:"));
            JComboBox<String> genderComboBox = new JComboBox<>(new String[]{"男", "女"});
            genderComboBox.setSelectedItem(student.getGender());
            formPanel.add(genderComboBox);
            
            formPanel.add(new JLabel("年龄:"));
            JTextField ageField = new JTextField(student.getAge() != null ? student.getAge().toString() : "");
            formPanel.add(ageField);
            
            formPanel.add(new JLabel("班级:"));
            JTextField classNameField = new JTextField(student.getClassName());
            formPanel.add(classNameField);
            
            formPanel.add(new JLabel("院系:"));
            JTextField departmentField = new JTextField(student.getDepartment());
            formPanel.add(departmentField);
            
            formPanel.add(new JLabel("电话:"));
            JTextField phoneField = new JTextField(student.getPhone());
            formPanel.add(phoneField);
            
            formPanel.add(new JLabel("邮箱:"));
            JTextField emailField = new JTextField(student.getEmail());
            formPanel.add(emailField);
            
            formPanel.add(new JLabel("地址:"));
            JTextField addressField = new JTextField(student.getAddress());
            formPanel.add(addressField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String name = nameField.getText().trim();
                String gender = (String) genderComboBox.getSelectedItem();
                String ageText = ageField.getText().trim();
                String className = classNameField.getText().trim();
                String department = departmentField.getText().trim();
                String phone = phoneField.getText().trim();
                String email = emailField.getText().trim();
                String address = addressField.getText().trim();
                
                // 数据验证
                if (name.isEmpty() || gender.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "姓名和性别为必填项!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int age = 0;
                try {
                    if (!ageText.isEmpty()) {
                        age = Integer.parseInt(ageText);
                        if (age <= 0) {
                            throw new NumberFormatException("年龄必须大于0");
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的年龄!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 更新学生对象
                student.setName(name);
                student.setGender(gender);
                if (!ageText.isEmpty()) {
                    student.setAge(age);
                } else {
                    student.setAge(null);
                }
                student.setClassName(className);
                student.setDepartment(department);
                student.setPhone(phone);
                student.setEmail(email);
                student.setAddress(address);
                
                // 保存学生信息
                boolean success = studentService.updateStudent(student);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "学生更新成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshStudentTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "学生更新失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 删除学生
        private void deleteStudent() {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要删除的学生!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String studentId = tableModel.getValueAt(selectedRow, 1).toString();
            String studentName = tableModel.getValueAt(selectedRow, 2).toString();
            
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "确定要删除学生 " + studentName + " (" + studentId + ") 吗？",
                    "删除确认",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
            if (option == JOptionPane.YES_OPTION) {
                boolean success = studentService.deleteStudent(studentId);
                
                if (success) {
                    JOptionPane.showMessageDialog(this, "学生删除成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    refreshStudentTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(this, "学生删除失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    // 内部类：课程管理面板
    class CourseManagementPanel extends JPanel {
        private JTable courseTable;
        private DefaultTableModel tableModel;
        private JTextField searchField;
        private JComboBox<String> searchTypeComboBox;
        private JButton searchButton;
        private JButton addButton;
        private JButton editButton;
        private JButton deleteButton;
        private JButton refreshButton;
        
        public CourseManagementPanel() {
            setLayout(new BorderLayout());
            
            // 创建顶部搜索面板
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            searchPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), 
                    "搜索", TitledBorder.LEFT, TitledBorder.TOP));
                    
            searchPanel.add(new JLabel("搜索类型: "));
            String[] searchTypes = {"课程编号", "课程名称", "授课教师"};
            searchTypeComboBox = new JComboBox<>(searchTypes);
            searchPanel.add(searchTypeComboBox);
            
            searchPanel.add(new JLabel("关键词: "));
            searchField = new JTextField(20);
            searchPanel.add(searchField);
            
            searchButton = new JButton("搜索");
            searchPanel.add(searchButton);
            
            refreshButton = new JButton("刷新");
            searchPanel.add(refreshButton);
            
            // 创建表格
            String[] columnNames = {"ID", "课程编号", "课程名称", "学分", "授课教师", "课程描述"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // 使表格不可编辑
                }
            };
            courseTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(courseTable);
            
            // 设置表格列宽
            courseTable.getColumnModel().getColumn(0).setPreferredWidth(50);
            courseTable.getColumnModel().getColumn(1).setPreferredWidth(100);
            courseTable.getColumnModel().getColumn(2).setPreferredWidth(200);
            courseTable.getColumnModel().getColumn(3).setPreferredWidth(60);
            courseTable.getColumnModel().getColumn(4).setPreferredWidth(100);
            courseTable.getColumnModel().getColumn(5).setPreferredWidth(300);
            
            // 创建按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            addButton = new JButton("添加课程");
            editButton = new JButton("编辑课程");
            deleteButton = new JButton("删除课程");
            
            buttonPanel.add(addButton);
            buttonPanel.add(editButton);
            buttonPanel.add(deleteButton);
            
            // 组装面板
            add(searchPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);
            
            // 添加事件监听
            searchButton.addActionListener(e -> searchCourses());
            refreshButton.addActionListener(e -> refreshCourseTable());
            addButton.addActionListener(e -> showAddCourseDialog());
            editButton.addActionListener(e -> showEditCourseDialog());
            deleteButton.addActionListener(e -> deleteCourse());
            
            // 双击表格行编辑
            courseTable.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        showEditCourseDialog();
                    }
                }
            });
            
            // 初始化表格数据
            refreshCourseTable();
        }
        
        // 刷新表格数据
        private void refreshCourseTable() {
            tableModel.setRowCount(0); // 清空表格
            
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                Object[] rowData = {
                    course.getId(),
                    course.getCourseId(),
                    course.getName(),
                    course.getCredit(),
                    course.getTeacher(),
                    course.getDescription()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 搜索课程
        private void searchCourses() {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) {
                refreshCourseTable();
                return;
            }
            
            int searchType = searchTypeComboBox.getSelectedIndex();
            Course criteria = new Course();
            
            switch (searchType) {
                case 0: // 课程编号
                    criteria.setCourseId(keyword);
                    break;
                case 1: // 课程名称
                    criteria.setName(keyword);
                    break;
                case 2: // 授课教师
                    criteria.setTeacher(keyword);
                    break;
            }
            
            tableModel.setRowCount(0); // 清空表格
            
            List<Course> courses = courseService.searchCourses(criteria);
            for (Course course : courses) {
                Object[] rowData = {
                    course.getId(),
                    course.getCourseId(),
                    course.getName(),
                    course.getCredit(),
                    course.getTeacher(),
                    course.getDescription()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 显示添加课程对话框
        private void showAddCourseDialog() {
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "添加课程", true);
            dialog.setSize(400, 400);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("课程编号:"));
            JTextField courseIdField = new JTextField();
            formPanel.add(courseIdField);
            
            formPanel.add(new JLabel("课程名称:"));
            JTextField nameField = new JTextField();
            formPanel.add(nameField);
            
            formPanel.add(new JLabel("学分:"));
            JTextField creditField = new JTextField();
            formPanel.add(creditField);
            
            formPanel.add(new JLabel("授课教师:"));
            JTextField teacherField = new JTextField();
            formPanel.add(teacherField);
            
            formPanel.add(new JLabel("课程描述:"));
            JTextArea descriptionArea = new JTextArea();
            JScrollPane descScrollPane = new JScrollPane(descriptionArea);
            formPanel.add(descScrollPane);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String courseId = courseIdField.getText().trim();
                String name = nameField.getText().trim();
                String creditText = creditField.getText().trim();
                String teacher = teacherField.getText().trim();
                String description = descriptionArea.getText().trim();
                
                // 数据验证
                if (courseId.isEmpty() || name.isEmpty() || creditText.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "课程编号、名称和学分为必填项!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                float credit = 0;
                try {
                    credit = Float.parseFloat(creditText);
                    if (credit <= 0) {
                        throw new NumberFormatException("学分必须大于0");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的学分!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 创建课程对象
                Course course = new Course();
                course.setCourseId(courseId);
                course.setName(name);
                course.setCredit(credit);
                course.setTeacher(teacher);
                course.setDescription(description);
                
                // 保存课程信息
                boolean success = courseService.addCourse(course);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "课程添加成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshCourseTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "课程添加失败，请检查数据是否重复!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 显示编辑课程对话框
        private void showEditCourseDialog() {
            int selectedRow = courseTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要编辑的课程!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String courseId = tableModel.getValueAt(selectedRow, 1).toString();
            Course course = courseService.getCourseById(courseId);
            
            if (course == null) {
                JOptionPane.showMessageDialog(this, "获取课程信息失败!", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "编辑课程", true);
            dialog.setSize(400, 400);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("课程编号:"));
            JTextField courseIdField = new JTextField(course.getCourseId());
            courseIdField.setEditable(false); // 课程编号不可编辑
            formPanel.add(courseIdField);
            
            formPanel.add(new JLabel("课程名称:"));
            JTextField nameField = new JTextField(course.getName());
            formPanel.add(nameField);
            
            formPanel.add(new JLabel("学分:"));
            JTextField creditField = new JTextField(course.getCredit() != null ? course.getCredit().toString() : "");
            formPanel.add(creditField);
            
            formPanel.add(new JLabel("授课教师:"));
            JTextField teacherField = new JTextField(course.getTeacher());
            formPanel.add(teacherField);
            
            formPanel.add(new JLabel("课程描述:"));
            JTextArea descriptionArea = new JTextArea(course.getDescription());
            JScrollPane descScrollPane = new JScrollPane(descriptionArea);
            formPanel.add(descScrollPane);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String name = nameField.getText().trim();
                String creditText = creditField.getText().trim();
                String teacher = teacherField.getText().trim();
                String description = descriptionArea.getText().trim();
                
                // 数据验证
                if (name.isEmpty() || creditText.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "课程名称和学分为必填项!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                float credit = 0;
                try {
                    credit = Float.parseFloat(creditText);
                    if (credit <= 0) {
                        throw new NumberFormatException("学分必须大于0");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的学分!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 更新课程对象
                course.setName(name);
                course.setCredit(credit);
                course.setTeacher(teacher);
                course.setDescription(description);
                
                // 保存课程信息
                boolean success = courseService.updateCourse(course);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "课程更新成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshCourseTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "课程更新失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 删除课程
        private void deleteCourse() {
            int selectedRow = courseTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要删除的课程!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String courseId = tableModel.getValueAt(selectedRow, 1).toString();
            String courseName = tableModel.getValueAt(selectedRow, 2).toString();
            
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "确定要删除课程 " + courseName + " (" + courseId + ") 吗？\n注意：这将同时删除与该课程相关的所有成绩记录!",
                    "删除确认",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
            if (option == JOptionPane.YES_OPTION) {
                boolean success = courseService.deleteCourse(courseId);
                
                if (success) {
                    JOptionPane.showMessageDialog(this, "课程删除成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    refreshCourseTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(this, "课程删除失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    // 内部类：成绩管理面板
    class ScoreManagementPanel extends JPanel {
        private JTable scoreTable;
        private DefaultTableModel tableModel;
        private JComboBox<String> filterTypeComboBox;
        private JComboBox<String> studentComboBox;
        private JComboBox<String> courseComboBox;
        private JButton filterButton;
        private JButton addButton;
        private JButton editButton;
        private JButton deleteButton;
        private JButton refreshButton;
        private JButton statsButton;
        
        public ScoreManagementPanel() {
            setLayout(new BorderLayout());
            
            // 创建顶部搜索面板
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            searchPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), 
                    "筛选", TitledBorder.LEFT, TitledBorder.TOP));
                    
            searchPanel.add(new JLabel("筛选方式: "));
            String[] filterTypes = {"全部成绩", "按学生", "按课程"};
            filterTypeComboBox = new JComboBox<>(filterTypes);
            searchPanel.add(filterTypeComboBox);
            
            searchPanel.add(new JLabel("学生: "));
            studentComboBox = new JComboBox<>();
            studentComboBox.setPreferredSize(new Dimension(150, 25));
            studentComboBox.setEnabled(false);
            searchPanel.add(studentComboBox);
            
            searchPanel.add(new JLabel("课程: "));
            courseComboBox = new JComboBox<>();
            courseComboBox.setPreferredSize(new Dimension(150, 25));
            courseComboBox.setEnabled(false);
            searchPanel.add(courseComboBox);
            
            filterButton = new JButton("筛选");
            searchPanel.add(filterButton);
            
            refreshButton = new JButton("刷新");
            searchPanel.add(refreshButton);
            
            statsButton = new JButton("统计分析");
            searchPanel.add(statsButton);
            
            // 创建表格
            String[] columnNames = {"ID", "学号", "学生姓名", "课程编号", "课程名称", "分数", "考试日期"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // 使表格不可编辑
                }
            };
            scoreTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(scoreTable);
            
            // 创建按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            addButton = new JButton("录入成绩");
            editButton = new JButton("修改成绩");
            deleteButton = new JButton("删除成绩");
            
            buttonPanel.add(addButton);
            buttonPanel.add(editButton);
            buttonPanel.add(deleteButton);
            
            // 组装面板
            add(searchPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);
            
            // 添加事件监听
            filterTypeComboBox.addActionListener(e -> {
                int selectedIndex = filterTypeComboBox.getSelectedIndex();
                studentComboBox.setEnabled(selectedIndex == 1);
                courseComboBox.setEnabled(selectedIndex == 2);
            });
            
            filterButton.addActionListener(e -> filterScores());
            refreshButton.addActionListener(e -> {
                refreshStudentAndCourseComboBoxes();
                refreshScoreTable();
            });
            statsButton.addActionListener(e -> showStatsDialog());
            
            addButton.addActionListener(e -> showAddScoreDialog());
            editButton.addActionListener(e -> showEditScoreDialog());
            deleteButton.addActionListener(e -> deleteScore());
            
            // 双击表格行编辑
            scoreTable.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        showEditScoreDialog();
                    }
                }
            });
            
            // 初始化下拉框数据
            refreshStudentAndCourseComboBoxes();
            
            // 初始化表格数据
            refreshScoreTable();
        }
        
        // 刷新学生和课程下拉框
        private void refreshStudentAndCourseComboBoxes() {
            // 清空下拉框
            studentComboBox.removeAllItems();
            courseComboBox.removeAllItems();
            
            // 添加学生数据
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                studentComboBox.addItem(student.getStudentId() + " - " + student.getName());
            }
            
            // 添加课程数据
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                courseComboBox.addItem(course.getCourseId() + " - " + course.getName());
            }
        }
        
        // 刷新表格数据
        private void refreshScoreTable() {
            tableModel.setRowCount(0); // 清空表格
            
            List<Score> scores = scoreService.getAllScoresWithDetails();
            for (Score score : scores) {
                Object[] rowData = {
                    score.getId(),
                    score.getStudentId(),
                    score.getStudentName(),
                    score.getCourseId(),
                    score.getCourseName(),
                    score.getScore(),
                    score.getExamDate()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 筛选成绩
        private void filterScores() {
            int filterType = filterTypeComboBox.getSelectedIndex();
            
            switch (filterType) {
                case 0: // 全部成绩
                    refreshScoreTable();
                    break;
                case 1: // 按学生筛选
                    if (studentComboBox.getSelectedIndex() != -1) {
                        String selectedItem = (String) studentComboBox.getSelectedItem();
                        String studentId = selectedItem.split(" - ")[0];
                        filterScoresByStudent(studentId);
                    }
                    break;
                case 2: // 按课程筛选
                    if (courseComboBox.getSelectedIndex() != -1) {
                        String selectedItem = (String) courseComboBox.getSelectedItem();
                        String courseId = selectedItem.split(" - ")[0];
                        filterScoresByCourse(courseId);
                    }
                    break;
            }
        }
        
        // 按学生筛选成绩
        private void filterScoresByStudent(String studentId) {
            tableModel.setRowCount(0); // 清空表格
            
            List<Score> scores = scoreService.getScoresByStudentId(studentId);
            for (Score score : scores) {
                // 获取课程名称
                Course course = courseService.getCourseById(score.getCourseId());
                String courseName = course != null ? course.getName() : "";
                
                // 获取学生名称
                Student student = studentService.getStudentById(score.getStudentId());
                String studentName = student != null ? student.getName() : "";
                
                Object[] rowData = {
                    score.getId(),
                    score.getStudentId(),
                    studentName,
                    score.getCourseId(),
                    courseName,
                    score.getScore(),
                    score.getExamDate()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 按课程筛选成绩
        private void filterScoresByCourse(String courseId) {
            tableModel.setRowCount(0); // 清空表格
            
            List<Score> scores = scoreService.getScoresByCourseId(courseId);
            for (Score score : scores) {
                // 获取课程名称
                Course course = courseService.getCourseById(score.getCourseId());
                String courseName = course != null ? course.getName() : "";
                
                // 获取学生名称
                Student student = studentService.getStudentById(score.getStudentId());
                String studentName = student != null ? student.getName() : "";
                
                Object[] rowData = {
                    score.getId(),
                    score.getStudentId(),
                    studentName,
                    score.getCourseId(),
                    courseName,
                    score.getScore(),
                    score.getExamDate()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 显示添加成绩对话框
        private void showAddScoreDialog() {
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "录入成绩", true);
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("学生:"));
            JComboBox<String> studentCombo = new JComboBox<>();
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                studentCombo.addItem(student.getStudentId() + " - " + student.getName());
            }
            formPanel.add(studentCombo);
            
            formPanel.add(new JLabel("课程:"));
            JComboBox<String> courseCombo = new JComboBox<>();
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                courseCombo.addItem(course.getCourseId() + " - " + course.getName());
            }
            formPanel.add(courseCombo);
            
            formPanel.add(new JLabel("分数:"));
            JTextField scoreField = new JTextField();
            formPanel.add(scoreField);
            
            formPanel.add(new JLabel("考试日期:"));
            JTextField examDateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            formPanel.add(examDateField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                try {
                    // 获取学生ID
                    String selectedStudent = (String) studentCombo.getSelectedItem();
                    if (selectedStudent == null) {
                        JOptionPane.showMessageDialog(dialog, "请选择学生!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    String studentId = selectedStudent.split(" - ")[0];
                    
                    // 获取课程ID
                    String selectedCourse = (String) courseCombo.getSelectedItem();
                    if (selectedCourse == null) {
                        JOptionPane.showMessageDialog(dialog, "请选择课程!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    String courseId = selectedCourse.split(" - ")[0];
                    
                    // 获取分数
                    String scoreText = scoreField.getText().trim();
                    if (scoreText.isEmpty()) {
                        JOptionPane.showMessageDialog(dialog, "请输入分数!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    float scoreValue = Float.parseFloat(scoreText);
                    if (scoreValue < 0 || scoreValue > 100) {
                        JOptionPane.showMessageDialog(dialog, "分数必须在0-100之间!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    // 获取考试日期
                    String examDateText = examDateField.getText().trim();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date examDate = sdf.parse(examDateText);
                    
                    // 检查是否已存在成绩
                    Score existingScore = scoreService.getScoreByStudentAndCourse(studentId, courseId);
                    if (existingScore != null) {
                        JOptionPane.showMessageDialog(dialog, "该学生的此课程成绩已存在，请使用编辑功能!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    // 创建成绩对象
                    Score score = new Score();
                    score.setStudentId(studentId);
                    score.setCourseId(courseId);
                    score.setScore(scoreValue);
                    score.setExamDate(examDate);
                    
                    // 保存成绩
                    boolean success = scoreService.addScore(score);
                    
                    if (success) {
                        JOptionPane.showMessageDialog(dialog, "成绩添加成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        refreshScoreTable(); // 刷新表格
                    } else {
                        JOptionPane.showMessageDialog(dialog, "成绩添加失败!", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的分数!", "错误", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "数据格式错误: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 显示编辑成绩对话框
        private void showEditScoreDialog() {
            int selectedRow = scoreTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要编辑的成绩!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int scoreId = (int) tableModel.getValueAt(selectedRow, 0);
            String studentId = (String) tableModel.getValueAt(selectedRow, 1);
            String courseId = (String) tableModel.getValueAt(selectedRow, 3);
            
            Score score = scoreService.getScoreById(scoreId);
            if (score == null) {
                JOptionPane.showMessageDialog(this, "获取成绩信息失败!", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "编辑成绩", true);
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            // 获取学生和课程名称
            Student student = studentService.getStudentById(studentId);
            Course course = courseService.getCourseById(courseId);
            String studentName = student != null ? student.getName() : "";
            String courseName = course != null ? course.getName() : "";
            
            formPanel.add(new JLabel("学生:"));
            JTextField studentField = new JTextField(studentId + " - " + studentName);
            studentField.setEditable(false);
            formPanel.add(studentField);
            
            formPanel.add(new JLabel("课程:"));
            JTextField courseField = new JTextField(courseId + " - " + courseName);
            courseField.setEditable(false);
            formPanel.add(courseField);
            
            formPanel.add(new JLabel("分数:"));
            JTextField scoreField = new JTextField(score.getScore() != null ? score.getScore().toString() : "");
            formPanel.add(scoreField);
            
            formPanel.add(new JLabel("考试日期:"));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String examDateStr = score.getExamDate() != null ? sdf.format(score.getExamDate()) : sdf.format(new Date());
            JTextField examDateField = new JTextField(examDateStr);
            formPanel.add(examDateField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                try {
                    // 获取分数
                    String scoreText = scoreField.getText().trim();
                    if (scoreText.isEmpty()) {
                        JOptionPane.showMessageDialog(dialog, "请输入分数!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    float scoreValue = Float.parseFloat(scoreText);
                    if (scoreValue < 0 || scoreValue > 100) {
                        JOptionPane.showMessageDialog(dialog, "分数必须在0-100之间!", "错误", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    // 获取考试日期
                    String examDateText = examDateField.getText().trim();
                    Date examDate = sdf.parse(examDateText);
                    
                    // 更新成绩对象
                    score.setScore(scoreValue);
                    score.setExamDate(examDate);
                    
                    // 保存成绩
                    boolean success = scoreService.updateScore(score);
                    
                    if (success) {
                        JOptionPane.showMessageDialog(dialog, "成绩更新成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                        dialog.dispose();
                        refreshScoreTable(); // 刷新表格
                    } else {
                        JOptionPane.showMessageDialog(dialog, "成绩更新失败!", "错误", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "请输入有效的分数!", "错误", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dialog, "数据格式错误: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 删除成绩
        private void deleteScore() {
            int selectedRow = scoreTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要删除的成绩!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            int scoreId = (int) tableModel.getValueAt(selectedRow, 0);
            String studentName = (String) tableModel.getValueAt(selectedRow, 2);
            String courseName = (String) tableModel.getValueAt(selectedRow, 4);
            
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "确定要删除学生 " + studentName + " 的 " + courseName + " 课程成绩吗？",
                    "删除确认",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
            if (option == JOptionPane.YES_OPTION) {
                boolean success = scoreService.deleteScore(scoreId);
                
                if (success) {
                    JOptionPane.showMessageDialog(this, "成绩删除成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    refreshScoreTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(this, "成绩删除失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        
        // 显示统计分析对话框
        private void showStatsDialog() {
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "成绩统计分析", true);
            dialog.setSize(600, 400);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建选项卡面板
            JTabbedPane tabbedPane = new JTabbedPane();
            
            // 学生成绩统计面板
            JPanel studentStatsPanel = new JPanel(new BorderLayout());
            
            // 课程成绩统计面板
            JPanel courseStatsPanel = new JPanel(new BorderLayout());
            
            // 添加学生成绩表格
            String[] studentStatsColumns = {"学号", "学生姓名", "平均分", "课程数"};
            DefaultTableModel studentStatsModel = new DefaultTableModel(studentStatsColumns, 0);
            JTable studentStatsTable = new JTable(studentStatsModel);
            JScrollPane studentStatsScrollPane = new JScrollPane(studentStatsTable);
            studentStatsPanel.add(studentStatsScrollPane, BorderLayout.CENTER);
            
            // 添加课程成绩表格
            String[] courseStatsColumns = {"课程编号", "课程名称", "平均分", "最高分", "最低分", "学生数"};
            DefaultTableModel courseStatsModel = new DefaultTableModel(courseStatsColumns, 0);
            JTable courseStatsTable = new JTable(courseStatsModel);
            JScrollPane courseStatsScrollPane = new JScrollPane(courseStatsTable);
            courseStatsPanel.add(courseStatsScrollPane, BorderLayout.CENTER);
            
            // 填充学生统计数据
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                Float avgScore = scoreService.getAverageScoreByStudentId(student.getStudentId());
                List<Score> studentScores = scoreService.getScoresByStudentId(student.getStudentId());
                int courseCount = studentScores.size();
                
                Object[] rowData = {
                    student.getStudentId(),
                    student.getName(),
                    avgScore != null ? String.format("%.2f", avgScore) : "N/A",
                    courseCount
                };
                studentStatsModel.addRow(rowData);
            }
            
            // 填充课程统计数据
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                Float avgScore = scoreService.getAverageScoreByCourseId(course.getCourseId());
                List<Score> courseScores = scoreService.getScoresByCourseId(course.getCourseId());
                
                // 计算最高分和最低分
                float maxScore = 0;
                float minScore = 100;
                for (Score score : courseScores) {
                    if (score.getScore() != null) {
                        if (score.getScore() > maxScore) {
                            maxScore = score.getScore();
                        }
                        if (score.getScore() < minScore) {
                            minScore = score.getScore();
                        }
                    }
                }
                
                Object[] rowData = {
                    course.getCourseId(),
                    course.getName(),
                    avgScore != null ? String.format("%.2f", avgScore) : "N/A",
                    courseScores.isEmpty() ? "N/A" : maxScore,
                    courseScores.isEmpty() ? "N/A" : minScore,
                    courseScores.size()
                };
                courseStatsModel.addRow(rowData);
            }
            
            // 添加选项卡
            tabbedPane.addTab("学生成绩统计", studentStatsPanel);
            tabbedPane.addTab("课程成绩统计", courseStatsPanel);
            
            // 添加按钮
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton closeButton = new JButton("关闭");
            closeButton.addActionListener(e -> dialog.dispose());
            buttonPanel.add(closeButton);
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(tabbedPane, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
    }
    
    // 内部类：用户管理面板
    class UserManagementPanel extends JPanel {
        private JTable userTable;
        private DefaultTableModel tableModel;
        private JComboBox<String> roleFilterComboBox;
        private JTextField searchField;
        private JButton searchButton;
        private JButton addButton;
        private JButton editButton;
        private JButton deleteButton;
        private JButton resetPasswordButton;
        private JButton refreshButton;
        
        public UserManagementPanel() {
            setLayout(new BorderLayout());
            
            // 创建顶部搜索面板
            JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            searchPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), 
                    "搜索/筛选", TitledBorder.LEFT, TitledBorder.TOP));
                    
            searchPanel.add(new JLabel("角色: "));
            String[] roles = {"全部", "管理员", "教师", "学生"};
            roleFilterComboBox = new JComboBox<>(roles);
            searchPanel.add(roleFilterComboBox);
            
            searchPanel.add(new JLabel("用户名: "));
            searchField = new JTextField(15);
            searchPanel.add(searchField);
            
            searchButton = new JButton("搜索");
            searchPanel.add(searchButton);
            
            refreshButton = new JButton("刷新");
            searchPanel.add(refreshButton);
            
            // 创建表格
            String[] columnNames = {"ID", "用户名", "角色", "真实姓名", "最后登录时间"};
            tableModel = new DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // 使表格不可编辑
                }
            };
            userTable = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(userTable);
            
            // 创建按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            addButton = new JButton("添加用户");
            editButton = new JButton("编辑用户");
            deleteButton = new JButton("删除用户");
            resetPasswordButton = new JButton("重置密码");
            
            buttonPanel.add(addButton);
            buttonPanel.add(editButton);
            buttonPanel.add(deleteButton);
            buttonPanel.add(resetPasswordButton);
            
            // 组装面板
            add(searchPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);
            
            // 添加事件监听
            searchButton.addActionListener(e -> searchUsers());
            refreshButton.addActionListener(e -> refreshUserTable());
            addButton.addActionListener(e -> showAddUserDialog());
            editButton.addActionListener(e -> showEditUserDialog());
            deleteButton.addActionListener(e -> deleteUser());
            resetPasswordButton.addActionListener(e -> resetUserPassword());
            
            // 双击表格行编辑
            userTable.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        showEditUserDialog();
                    }
                }
            });
            
            // 初始化表格数据
            refreshUserTable();
        }
        
        // 刷新表格数据
        private void refreshUserTable() {
            tableModel.setRowCount(0); // 清空表格
            
            List<User> users = userService.getAllUsers();
            for (User user : users) {
                Object[] rowData = {
                    user.getId(),
                    user.getUsername(),
                    getRoleName(user.getRole()),
                    user.getRealName(),
                    user.getLastLogin()
                };
                tableModel.addRow(rowData);
            }
        }
        
        // 获取角色显示名称
        private String getRoleName(String role) {
            switch (role) {
                case "admin":
                    return "管理员";
                case "teacher":
                    return "教师";
                case "student":
                    return "学生";
                default:
                    return role;
            }
        }
        
        // 获取角色代码
        private String getRoleCode(String roleName) {
            switch (roleName) {
                case "管理员":
                    return "admin";
                case "教师":
                    return "teacher";
                case "学生":
                    return "student";
                default:
                    return roleName;
            }
        }
        
        // 搜索用户
        private void searchUsers() {
            String username = searchField.getText().trim();
            String selectedRole = (String) roleFilterComboBox.getSelectedItem();
            
            tableModel.setRowCount(0); // 清空表格
            
            List<User> users = userService.getAllUsers();
            for (User user : users) {
                boolean matchUsername = username.isEmpty() || user.getUsername().contains(username);
                boolean matchRole = "全部".equals(selectedRole) || getRoleName(user.getRole()).equals(selectedRole);
                
                if (matchUsername && matchRole) {
                    Object[] rowData = {
                        user.getId(),
                        user.getUsername(),
                        getRoleName(user.getRole()),
                        user.getRealName(),
                        user.getLastLogin()
                    };
                    tableModel.addRow(rowData);
                }
            }
        }
        
        // 显示添加用户对话框
        private void showAddUserDialog() {
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "添加用户", true);
            dialog.setSize(350, 300);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("用户名:"));
            JTextField usernameField = new JTextField();
            formPanel.add(usernameField);
            
            formPanel.add(new JLabel("密码:"));
            JPasswordField passwordField = new JPasswordField();
            formPanel.add(passwordField);
            
            formPanel.add(new JLabel("确认密码:"));
            JPasswordField confirmPasswordField = new JPasswordField();
            formPanel.add(confirmPasswordField);
            
            formPanel.add(new JLabel("角色:"));
            JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"管理员", "教师", "学生"});
            formPanel.add(roleComboBox);
            
            formPanel.add(new JLabel("真实姓名:"));
            JTextField realNameField = new JTextField();
            formPanel.add(realNameField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());
                String confirmPassword = new String(confirmPasswordField.getPassword());
                String role = getRoleCode((String) roleComboBox.getSelectedItem());
                String realName = realNameField.getText().trim();
                
                // 数据验证
                if (username.isEmpty() || password.isEmpty() || realName.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "用户名、密码和真实姓名不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (!password.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(dialog, "两次输入的密码不一致!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 检查用户名是否存在
                User existingUser = userService.getUserByUsername(username);
                if (existingUser != null) {
                    JOptionPane.showMessageDialog(dialog, "用户名已存在!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 创建用户对象
                User user = new User();
                user.setUsername(username);
                user.setPassword(password);
                user.setRole(role);
                user.setRealName(realName);
                
                // 保存用户信息
                boolean success = userService.addUser(user);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "用户添加成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshUserTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "用户添加失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 显示编辑用户对话框
        private void showEditUserDialog() {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要编辑的用户!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String username = tableModel.getValueAt(selectedRow, 1).toString();
            User user = userService.getUserByUsername(username);
            
            if (user == null) {
                JOptionPane.showMessageDialog(this, "获取用户信息失败!", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "编辑用户", true);
            dialog.setSize(350, 250);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("用户名:"));
            JTextField usernameField = new JTextField(user.getUsername());
            usernameField.setEditable(false); // 用户名不可编辑
            formPanel.add(usernameField);
            
            formPanel.add(new JLabel("角色:"));
            JComboBox<String> roleComboBox = new JComboBox<>(new String[]{"管理员", "教师", "学生"});
            roleComboBox.setSelectedItem(getRoleName(user.getRole()));
            formPanel.add(roleComboBox);
            
            formPanel.add(new JLabel("真实姓名:"));
            JTextField realNameField = new JTextField(user.getRealName());
            formPanel.add(realNameField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取表单数据
                String role = getRoleCode((String) roleComboBox.getSelectedItem());
                String realName = realNameField.getText().trim();
                
                // 数据验证
                if (realName.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "真实姓名不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 更新用户对象
                user.setRole(role);
                user.setRealName(realName);
                
                // 保存用户信息
                boolean success = userService.updateUser(user);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "用户更新成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                    refreshUserTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(dialog, "用户更新失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
        
        // 删除用户
        private void deleteUser() {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要删除的用户!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String username = tableModel.getValueAt(selectedRow, 1).toString();
            String roleName = tableModel.getValueAt(selectedRow, 2).toString();
            String realName = tableModel.getValueAt(selectedRow, 3).toString();
            
            // 不允许删除当前用户
            if (username.equals(currentUser.getUsername())) {
                JOptionPane.showMessageDialog(this, "不能删除当前登录的用户!", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "确定要删除用户 " + realName + " (" + username + ", " + roleName + ") 吗？",
                    "删除确认",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                    
            if (option == JOptionPane.YES_OPTION) {
                boolean success = userService.deleteUser(username);
                
                if (success) {
                    JOptionPane.showMessageDialog(this, "用户删除成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    refreshUserTable(); // 刷新表格
                } else {
                    JOptionPane.showMessageDialog(this, "用户删除失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        
        // 重置用户密码
        private void resetUserPassword() {
            int selectedRow = userTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "请选择要重置密码的用户!", "警告", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String username = tableModel.getValueAt(selectedRow, 1).toString();
            String realName = tableModel.getValueAt(selectedRow, 3).toString();
            
            // 创建对话框
            JDialog dialog = new JDialog(AdminMainFrame.this, "重置密码", true);
            dialog.setSize(300, 200);
            dialog.setLocationRelativeTo(AdminMainFrame.this);
            
            // 创建表单面板
            JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            formPanel.add(new JLabel("用户:"));
            JTextField userField = new JTextField(username + " (" + realName + ")");
            userField.setEditable(false);
            formPanel.add(userField);
            
            formPanel.add(new JLabel("新密码:"));
            JPasswordField passwordField = new JPasswordField();
            formPanel.add(passwordField);
            
            formPanel.add(new JLabel("确认密码:"));
            JPasswordField confirmPasswordField = new JPasswordField();
            formPanel.add(confirmPasswordField);
            
            // 按钮面板
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton saveButton = new JButton("保存");
            JButton cancelButton = new JButton("取消");
            buttonPanel.add(saveButton);
            buttonPanel.add(cancelButton);
            
            // 添加事件监听
            saveButton.addActionListener(e -> {
                // 获取密码数据
                String password = new String(passwordField.getPassword());
                String confirmPassword = new String(confirmPasswordField.getPassword());
                
                // 数据验证
                if (password.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "密码不能为空!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (!password.equals(confirmPassword)) {
                    JOptionPane.showMessageDialog(dialog, "两次输入的密码不一致!", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 管理员直接修改密码，无需旧密码
                boolean success = userService.changePassword(username, null, password);
                
                if (success) {
                    JOptionPane.showMessageDialog(dialog, "密码重置成功!", "成功", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "密码重置失败!", "错误", JOptionPane.ERROR_MESSAGE);
                }
            });
            
            cancelButton.addActionListener(e -> dialog.dispose());
            
            // 组装对话框
            dialog.setLayout(new BorderLayout());
            dialog.add(formPanel, BorderLayout.CENTER);
            dialog.add(buttonPanel, BorderLayout.SOUTH);
            
            // 显示对话框
            dialog.setVisible(true);
        }
    }
} 