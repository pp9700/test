package com.student.management.chat;

/**
 * 聊天服务器管理类
 * 单例模式，用于管理聊天服务器的启动和停止
 */
public class ChatServerManager {
    private static ChatServerManager instance;
    private ChatServer chatServer;
    private boolean isServerRunning;
    
    private ChatServerManager() {
        chatServer = new ChatServer();
        isServerRunning = false;
    }
    
    /**
     * 获取ChatServerManager实例
     */
    public static synchronized ChatServerManager getInstance() {
        if (instance == null) {
            instance = new ChatServerManager();
        }
        return instance;
    }
    
    /**
     * 启动聊天服务器
     */
    public synchronized void startServer() {
        if (!isServerRunning) {
            chatServer.start();
            isServerRunning = true;
        }
    }
    
    /**
     * 停止聊天服务器
     */
    public synchronized void stopServer() {
        if (isServerRunning) {
            chatServer.stop();
            isServerRunning = false;
        }
    }
    
    /**
     * 检查服务器是否正在运行
     */
    public boolean isServerRunning() {
        return isServerRunning;
    }
    
    /**
     * 在JVM关闭时确保服务器关闭
     */
    public static void setupShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (instance != null) {
                instance.stopServer();
                System.out.println("聊天服务器已在JVM关闭前停止");
            }
        }));
    }
} 