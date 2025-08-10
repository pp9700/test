package com.student.management;

import com.student.management.chat.ChatServerManager;
import com.student.management.ui.LoginFrame;

import javax.swing.*;
import java.awt.*;

/**
 * 学生信息管理系统主类
 */
public class StudentManagementApp {
    
    public static void main(String[] args) {
        // 设置Swing的外观风格为系统默认
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 自定义字体，改善中文显示
        initGlobalFont(new Font("微软雅黑", Font.PLAIN, 12));
        
        // 启动聊天服务器
        startChatServer();
        
        // 启动应用程序
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // 显示登录窗口
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            }
        });
    }
    
    /**
     * 启动聊天服务器
     */
    private static void startChatServer() {
        try {
            // 启动聊天服务器
            ChatServerManager.getInstance().startServer();
            System.out.println("聊天服务器已启动");
            
            // 设置JVM关闭钩子，确保服务器在应用退出时关闭
            ChatServerManager.setupShutdownHook();
        } catch (Exception e) {
            System.err.println("启动聊天服务器失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 设置全局字体
     * @param font 字体
     */
    private static void initGlobalFont(Font font) {
        FontUIResource fontRes = new FontUIResource(font);
        for (Object key : UIManager.getDefaults().keySet()) {
            Object value = UIManager.get(key);
            if (value instanceof FontUIResource) {
                UIManager.put(key, fontRes);
            }
        }
    }
}

/**
 * 自定义字体UI资源
 */
class FontUIResource extends Font {
    public FontUIResource(Font font) {
        super(font);
    }
} 