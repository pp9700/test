package com.student.management.chat;

import com.student.management.model.ChatMessage;
import com.student.management.model.ChatMessage.MessageType;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 聊天服务器类
 */
public class ChatServer {
    private static final int DEFAULT_PORT = 9999;
    private int port;
    private ServerSocket serverSocket;
    private boolean running;
    private Map<String, ClientHandler> clients;
    
    public ChatServer() {
        this(DEFAULT_PORT);
    }
    
    public ChatServer(int port) {
        this.port = port;
        this.clients = new ConcurrentHashMap<>();
    }
    
    /**
     * 启动服务器
     */
    public void start() {
        try {
            serverSocket = new ServerSocket(port);
            running = true;
            System.out.println("聊天服务器已启动，监听端口: " + port);
            
            // 启动服务器监听线程
            new Thread(() -> {
                while (running) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("新客户端连接: " + clientSocket.getInetAddress());
                        
                        // 为每个客户端创建一个处理线程
                        ClientHandler handler = new ClientHandler(clientSocket);
                        handler.start();
                    } catch (IOException e) {
                        if (running) {
                            System.err.println("客户端连接异常: " + e.getMessage());
                        }
                    }
                }
            }).start();
            
        } catch (IOException e) {
            System.err.println("服务器启动失败: " + e.getMessage());
        }
    }
    
    /**
     * 停止服务器
     */
    public void stop() {
        running = false;
        try {
            // 关闭所有客户端连接
            for (ClientHandler handler : clients.values()) {
                handler.close();
            }
            clients.clear();
            
            // 关闭服务器Socket
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            System.out.println("聊天服务器已停止");
        } catch (IOException e) {
            System.err.println("服务器关闭异常: " + e.getMessage());
        }
    }
    
    /**
     * 广播消息给所有客户端
     */
    private void broadcast(ChatMessage message) {
        for (ClientHandler handler : clients.values()) {
            handler.sendMessage(message);
        }
    }
    
    /**
     * 发送私人消息
     */
    private void sendPrivateMessage(ChatMessage message) {
        ClientHandler receiver = clients.get(message.getReceiver());
        if (receiver != null) {
            receiver.sendMessage(message);
            
            // 如果发送者不是接收者，也给发送者回显一份
            if (!message.getSender().equals(message.getReceiver())) {
                ClientHandler sender = clients.get(message.getSender());
                if (sender != null) {
                    sender.sendMessage(message);
                }
            }
        } else {
            // 用户不在线，发送错误消息给发送者
            ClientHandler sender = clients.get(message.getSender());
            if (sender != null) {
                ChatMessage errorMsg = new ChatMessage("服务器", message.getSender(), 
                        "用户 " + message.getReceiver() + " 不在线", MessageType.ERROR);
                sender.sendMessage(errorMsg);
            }
        }
    }
    
    /**
     * 发送用户列表更新消息
     */
    private void sendUserList() {
        StringBuilder userList = new StringBuilder();
        for (String username : clients.keySet()) {
            userList.append(username).append(",");
        }
        
        if (userList.length() > 0) {
            userList.deleteCharAt(userList.length() - 1); // 删除最后的逗号
        }
        
        ChatMessage message = new ChatMessage("服务器", userList.toString(), MessageType.USER_LIST);
        broadcast(message);
    }
    
    /**
     * 客户端处理器内部类
     */
    private class ClientHandler extends Thread {
        private Socket socket;
        private ObjectInputStream in;
        private ObjectOutputStream out;
        private String username;
        private boolean connected;
        
        public ClientHandler(Socket socket) {
            this.socket = socket;
            this.connected = true;
            
            try {
                // 注意：先创建输出流，再创建输入流，避免阻塞
                out = new ObjectOutputStream(socket.getOutputStream());
                in = new ObjectInputStream(socket.getInputStream());
            } catch (IOException e) {
                System.err.println("处理客户端流创建异常: " + e.getMessage());
                connected = false;
            }
        }
        
        @Override
        public void run() {
            try {
                // 等待客户端发送连接消息
                ChatMessage connectMessage = (ChatMessage) in.readObject();
                if (connectMessage.getType() == MessageType.CONNECT) {
                    username = connectMessage.getSender();
                    
                    // 检查用户名是否已存在
                    if (clients.containsKey(username)) {
                        ChatMessage errorMsg = new ChatMessage("服务器", username, 
                                "用户名已存在，请选择其他用户名", MessageType.ERROR);
                        sendMessage(errorMsg);
                        close();
                        return;
                    }
                    
                    // 添加到客户端列表
                    clients.put(username, this);
                    
                    // 广播用户加入消息
                    ChatMessage joinMsg = new ChatMessage("服务器", 
                            "用户 " + username + " 已加入聊天", MessageType.PUBLIC_MESSAGE);
                    broadcast(joinMsg);
                    
                    // 发送当前在线用户列表
                    sendUserList();
                    
                    // 处理客户端消息
                    while (connected) {
                        try {
                            ChatMessage message = (ChatMessage) in.readObject();
                            
                            switch (message.getType()) {
                                case PUBLIC_MESSAGE:
                                    broadcast(message);
                                    break;
                                case PRIVATE_MESSAGE:
                                    sendPrivateMessage(message);
                                    break;
                                case DISCONNECT:
                                    close();
                                    break;
                                default:
                                    break;
                            }
                        } catch (EOFException | SocketException e) {
                            // 客户端已断开连接
                            close();
                            break;
                        }
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("处理客户端消息异常: " + e.getMessage());
            } finally {
                close();
            }
        }
        
        /**
         * 发送消息给客户端
         */
        public void sendMessage(ChatMessage message) {
            try {
                if (connected && out != null) {
                    out.writeObject(message);
                    out.flush();
                }
            } catch (IOException e) {
                System.err.println("发送消息给客户端异常: " + e.getMessage());
                close();
            }
        }
        
        /**
         * 关闭客户端连接
         */
        public void close() {
            if (!connected) return;
            
            connected = false;
            
            try {
                if (username != null) {
                    // 从客户端列表中移除
                    clients.remove(username);
                    
                    // 广播用户离开消息
                    ChatMessage leaveMsg = new ChatMessage("服务器", 
                            "用户 " + username + " 已离开聊天", MessageType.PUBLIC_MESSAGE);
                    broadcast(leaveMsg);
                    
                    // 更新用户列表
                    sendUserList();
                }
                
                // 关闭流和Socket
                if (in != null) in.close();
                if (out != null) out.close();
                if (socket != null && !socket.isClosed()) socket.close();
                
            } catch (IOException e) {
                System.err.println("关闭客户端连接异常: " + e.getMessage());
            }
        }
    }
    
    /**
     * 启动聊天服务器的入口方法
     */
    public static void main(String[] args) {
        ChatServer server = new ChatServer();
        server.start();
    }
} 