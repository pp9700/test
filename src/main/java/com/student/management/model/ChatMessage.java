package com.student.management.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 聊天消息模型类
 */
public class ChatMessage implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String sender;       // 发送者
    private String receiver;     // 接收者 (如果是群发则为"ALL")
    private String content;      // 消息内容
    private String timeStamp;    // 时间戳
    private MessageType type;    // 消息类型
    
    // 消息类型枚举
    public enum MessageType {
        CONNECT,        // 连接消息
        DISCONNECT,     // 断开连接
        PUBLIC_MESSAGE, // 公共消息
        PRIVATE_MESSAGE,// 私人消息
        USER_LIST,      // 用户列表更新
        ERROR           // 错误消息
    }
    
    public ChatMessage() {
        this.timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    public ChatMessage(String sender, String content, MessageType type) {
        this();
        this.sender = sender;
        this.content = content;
        this.type = type;
        this.receiver = "ALL"; // 默认群发
    }
    
    public ChatMessage(String sender, String receiver, String content, MessageType type) {
        this(sender, content, type);
        this.receiver = receiver;
    }
    
    // Getter 和 Setter 方法
    public String getSender() {
        return sender;
    }
    
    public void setSender(String sender) {
        this.sender = sender;
    }
    
    public String getReceiver() {
        return receiver;
    }
    
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getTimeStamp() {
        return timeStamp;
    }
    
    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }
    
    public MessageType getType() {
        return type;
    }
    
    public void setType(MessageType type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %s", timeStamp, sender, content);
    }
} 