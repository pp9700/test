package com.student.management.chat;

import com.student.management.model.ChatMessage;
import com.student.management.model.ChatMessage.MessageType;

import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 聊天客户端类
 */
public class ChatClient {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 9999;
    
    private String host;
    private int port;
    private String username;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private boolean connected;
    private List<ChatMessageListener> messageListeners;
    private List<ConnectionListener> connectionListeners;
    private List<String> onlineUsers;
    
    public ChatClient() {
        this(DEFAULT_HOST, DEFAULT_PORT);
    }
    
    public ChatClient(String host, int port) {
        this.host = host;
        this.port = port;
        this.messageListeners = new ArrayList<>();
        this.connectionListeners = new ArrayList<>();
        this.onlineUsers = new ArrayList<>();
        this.connected = false;
    }
    
    /**
     * 连接到聊天服务器
     */
    public boolean connect(String username) {
        if (connected) return true;
        
        this.username = username;
        
        try {
            socket = new Socket(host, port);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
            
            // 发送连接消息
            ChatMessage connectMsg = new ChatMessage(username, "加入聊天", MessageType.CONNECT);
            out.writeObject(connectMsg);
            out.flush();
            
            connected = true;
            
            // 启动消息接收线程
            new Thread(this::receiveMessages).start();
            
            // 通知连接监听器
            for (ConnectionListener listener : connectionListeners) {
                listener.onConnected();
            }
            
            return true;
        } catch (IOException e) {
            System.err.println("连接服务器失败: " + e.getMessage());
            for (ConnectionListener listener : connectionListeners) {
                listener.onConnectionFailed(e.getMessage());
            }
            return false;
        }
    }
    
    /**
     * 断开与聊天服务器的连接
     */
    public void disconnect() {
        if (!connected) return;
        
        try {
            connected = false;
            
            // 发送断开连接消息
            if (out != null) {
                ChatMessage disconnectMsg = new ChatMessage(username, "离开聊天", MessageType.DISCONNECT);
                out.writeObject(disconnectMsg);
                out.flush();
            }
            
            // 关闭流和Socket
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
            
            // 通知连接监听器
            for (ConnectionListener listener : connectionListeners) {
                listener.onDisconnected();
            }
        } catch (IOException e) {
            System.err.println("断开连接异常: " + e.getMessage());
        }
    }
    
    /**
     * 发送公共消息
     */
    public void sendPublicMessage(String content) {
        if (!connected) return;
        
        try {
            ChatMessage message = new ChatMessage(username, content, MessageType.PUBLIC_MESSAGE);
            out.writeObject(message);
            out.flush();
        } catch (IOException e) {
            System.err.println("发送公共消息异常: " + e.getMessage());
            handleConnectionError(e);
        }
    }
    
    /**
     * 发送私人消息
     */
    public void sendPrivateMessage(String receiver, String content) {
        if (!connected) return;
        
        try {
            ChatMessage message = new ChatMessage(username, receiver, content, MessageType.PRIVATE_MESSAGE);
            out.writeObject(message);
            out.flush();
        } catch (IOException e) {
            System.err.println("发送私人消息异常: " + e.getMessage());
            handleConnectionError(e);
        }
    }
    
    /**
     * 接收消息线程
     */
    private void receiveMessages() {
        try {
            while (connected) {
                ChatMessage message = (ChatMessage) in.readObject();
                
                // 根据消息类型处理
                switch (message.getType()) {
                    case USER_LIST:
                        // 更新在线用户列表
                        handleUserListMessage(message);
                        break;
                    case ERROR:
                        // 处理错误消息
                        for (ChatMessageListener listener : messageListeners) {
                            listener.onErrorReceived(message);
                        }
                        break;
                    case PUBLIC_MESSAGE:
                    case PRIVATE_MESSAGE:
                        // 处理聊天消息
                        for (ChatMessageListener listener : messageListeners) {
                            listener.onMessageReceived(message);
                        }
                        break;
                    default:
                        break;
                }
            }
        } catch (EOFException | SocketException e) {
            // 连接关闭
            if (connected) {
                handleConnectionError(new IOException("连接已关闭"));
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("接收消息异常: " + e.getMessage());
            handleConnectionError(e);
        }
    }
    
    /**
     * 处理用户列表更新消息
     */
    private void handleUserListMessage(ChatMessage message) {
        String userListStr = message.getContent();
        String[] users = userListStr.split(",");
        
        onlineUsers.clear();
        onlineUsers.addAll(Arrays.asList(users));
        
        // 通知用户列表更新
        for (ChatMessageListener listener : messageListeners) {
            listener.onUserListUpdated(onlineUsers);
        }
    }
    
    /**
     * 处理连接错误
     */
    private void handleConnectionError(Exception e) {
        if (!connected) return;
        
        connected = false;
        
        // 通知连接监听器
        for (ConnectionListener listener : connectionListeners) {
            listener.onConnectionError(e.getMessage());
        }
        
        // 尝试关闭资源
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException ex) {
            System.err.println("关闭资源异常: " + ex.getMessage());
        }
    }
    
    /**
     * 添加消息监听器
     */
    public void addMessageListener(ChatMessageListener listener) {
        if (!messageListeners.contains(listener)) {
            messageListeners.add(listener);
        }
    }
    
    /**
     * 移除消息监听器
     */
    public void removeMessageListener(ChatMessageListener listener) {
        messageListeners.remove(listener);
    }
    
    /**
     * 添加连接监听器
     */
    public void addConnectionListener(ConnectionListener listener) {
        if (!connectionListeners.contains(listener)) {
            connectionListeners.add(listener);
        }
    }
    
    /**
     * 移除连接监听器
     */
    public void removeConnectionListener(ConnectionListener listener) {
        connectionListeners.remove(listener);
    }
    
    /**
     * 获取当前在线用户列表
     */
    public List<String> getOnlineUsers() {
        return new ArrayList<>(onlineUsers);
    }
    
    /**
     * 是否已连接
     */
    public boolean isConnected() {
        return connected;
    }
    
    /**
     * 获取用户名
     */
    public String getUsername() {
        return username;
    }
    
    /**
     * 聊天消息监听器接口
     */
    public interface ChatMessageListener {
        void onMessageReceived(ChatMessage message);
        void onErrorReceived(ChatMessage message);
        void onUserListUpdated(List<String> users);
    }
    
    /**
     * 连接状态监听器接口
     */
    public interface ConnectionListener {
        void onConnected();
        void onDisconnected();
        void onConnectionError(String errorMessage);
        void onConnectionFailed(String errorMessage);
    }
} 