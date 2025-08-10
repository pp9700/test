package com.student.management.ui;

import com.student.management.chat.ChatClient;
import com.student.management.model.ChatMessage;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * 聊天界面类
 */
public class ChatFrame extends JFrame implements ChatClient.ChatMessageListener, ChatClient.ConnectionListener {
    private ChatClient chatClient;
    private String username;
    
    private JTextPane chatTextPane;
    private JTextArea messageArea;
    private JButton sendButton;
    private JList<String> userList;
    private DefaultListModel<String> userListModel;
    private JComboBox<String> receiverCombo;
    private JLabel statusLabel;
    private JButton connectButton;
    private JButton disconnectButton;
    private StyledDocument doc;
    
    // 文字样式
    private Style serverStyle;
    private Style userStyle;
    private Style selfStyle;
    private Style errorStyle;
    private Style privateStyle;
    
    /**
     * 创建聊天界面
     */
    public ChatFrame(String username) {
        this.username = username;
        this.chatClient = new ChatClient();
        chatClient.addMessageListener(this);
        chatClient.addConnectionListener(this);
        
        initUI();
        setTitle("学生信息管理系统 - 聊天室");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // 窗口关闭事件
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (chatClient.isConnected()) {
                    chatClient.disconnect();
                }
            }
        });
    }
    
    /**
     * 初始化界面
     */
    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // 创建聊天记录面板
        chatTextPane = new JTextPane();
        chatTextPane.setEditable(false);
        doc = chatTextPane.getStyledDocument();
        
        // 创建样式
        createStyles();
        
        JScrollPane chatScrollPane = new JScrollPane(chatTextPane);
        chatScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // 创建消息输入区域
        messageArea = new JTextArea(3, 20);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        JScrollPane messageScrollPane = new JScrollPane(messageArea);
        
        // 发送消息的按钮
        sendButton = new JButton("发送");
        sendButton.setEnabled(false);
        
        // 添加Enter发送消息功能
        messageArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && !e.isShiftDown()) {
                    e.consume(); // 阻止默认的换行行为
                    sendMessage();
                }
            }
        });
        
        // 发送按钮事件
        sendButton.addActionListener(e -> sendMessage());
        
        // 创建底部面板
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(messageScrollPane, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        
        // 创建用户列表面板
        userListModel = new DefaultListModel<>();
        userList = new JList<>(userListModel);
        JScrollPane userScrollPane = new JScrollPane(userList);
        userScrollPane.setPreferredSize(new Dimension(150, 0));
        
        TitledBorder usersBorder = BorderFactory.createTitledBorder("在线用户");
        userScrollPane.setBorder(usersBorder);
        
        // 创建右侧面板
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.add(userScrollPane, BorderLayout.CENTER);
        
        // 创建消息发送目标选择
        JPanel receiverPanel = new JPanel(new BorderLayout());
        receiverPanel.setBorder(new EmptyBorder(5, 0, 0, 0));
        
        JLabel receiverLabel = new JLabel("发送给:");
        receiverCombo = new JComboBox<>(new String[]{"所有人"});
        receiverPanel.add(receiverLabel, BorderLayout.WEST);
        receiverPanel.add(receiverCombo, BorderLayout.CENTER);
        
        rightPanel.add(receiverPanel, BorderLayout.SOUTH);
        
        // 创建连接状态面板
        JPanel statusPanel = new JPanel(new BorderLayout(5, 5));
        statusLabel = new JLabel("未连接", JLabel.LEFT);
        connectButton = new JButton("连接");
        disconnectButton = new JButton("断开");
        disconnectButton.setEnabled(false);
        
        JPanel connectionButtons = new JPanel(new GridLayout(1, 2, 5, 0));
        connectionButtons.add(connectButton);
        connectionButtons.add(disconnectButton);
        
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        statusPanel.add(connectionButtons, BorderLayout.EAST);
        
        // 连接按钮事件
        connectButton.addActionListener(e -> {
            if (chatClient.connect(username)) {
                statusLabel.setText("正在连接...");
                connectButton.setEnabled(false);
            }
        });
        
        // 断开连接按钮事件
        disconnectButton.addActionListener(e -> {
            chatClient.disconnect();
            disconnectButton.setEnabled(false);
            statusLabel.setText("正在断开连接...");
        });
        
        // 用户列表点击事件 - 设置私聊对象
        userList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    String selectedUser = userList.getSelectedValue();
                    if (selectedUser != null && !selectedUser.equals(username)) {
                        receiverCombo.setSelectedItem(selectedUser);
                    }
                }
            }
        });
        
        // 添加到主面板
        mainPanel.add(chatScrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        mainPanel.add(statusPanel, BorderLayout.NORTH);
        
        add(mainPanel);
    }
    
    /**
     * 创建文本样式
     */
    private void createStyles() {
        serverStyle = chatTextPane.addStyle("Server", null);
        StyleConstants.setForeground(serverStyle, Color.BLUE);
        StyleConstants.setBold(serverStyle, true);
        
        userStyle = chatTextPane.addStyle("User", null);
        StyleConstants.setForeground(userStyle, Color.BLACK);
        StyleConstants.setBold(userStyle, true);
        
        selfStyle = chatTextPane.addStyle("Self", null);
        StyleConstants.setForeground(selfStyle, new Color(0, 128, 0)); // 深绿色
        StyleConstants.setBold(selfStyle, true);
        
        errorStyle = chatTextPane.addStyle("Error", null);
        StyleConstants.setForeground(errorStyle, Color.RED);
        StyleConstants.setBold(errorStyle, true);
        
        privateStyle = chatTextPane.addStyle("Private", null);
        StyleConstants.setForeground(privateStyle, new Color(128, 0, 128)); // 紫色
        StyleConstants.setBold(privateStyle, true);
    }
    
    /**
     * 发送消息
     */
    private void sendMessage() {
        if (!chatClient.isConnected() || messageArea.getText().trim().isEmpty()) {
            return;
        }
        
        String message = messageArea.getText().trim();
        String receiver = receiverCombo.getSelectedItem().toString();
        
        if (receiver.equals("所有人")) {
            chatClient.sendPublicMessage(message);
        } else {
            chatClient.sendPrivateMessage(receiver, message);
        }
        
        messageArea.setText("");
        messageArea.requestFocus();
    }
    
    /**
     * 将消息添加到聊天区域
     */
    private void appendMessage(String prefix, String message, Style style) {
        try {
            doc.insertString(doc.getLength(), prefix + message + "\n", style);
            chatTextPane.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 更新用户列表下拉框
     */
    private void updateReceiverCombo(List<String> users) {
        String selectedItem = receiverCombo.getSelectedItem() != null ? 
                receiverCombo.getSelectedItem().toString() : "所有人";
        
        receiverCombo.removeAllItems();
        receiverCombo.addItem("所有人");
        
        for (String user : users) {
            if (!user.equals(username)) { // 不添加自己
                receiverCombo.addItem(user);
            }
        }
        
        // 尝试恢复之前选择的用户
        for (int i = 0; i < receiverCombo.getItemCount(); i++) {
            if (receiverCombo.getItemAt(i).equals(selectedItem)) {
                receiverCombo.setSelectedIndex(i);
                break;
            }
        }
    }
    
    // ChatMessageListener 接口实现
    @Override
    public void onMessageReceived(ChatMessage message) {
        SwingUtilities.invokeLater(() -> {
            String sender = message.getSender();
            String content = message.getContent();
            String prefix = "";
            Style style = null;
            
            switch (message.getType()) {
                case PUBLIC_MESSAGE:
                    if (sender.equals("服务器")) {
                        prefix = "[系统消息] ";
                        style = serverStyle;
                    } else if (sender.equals(username)) {
                        prefix = "[我] ";
                        style = selfStyle;
                    } else {
                        prefix = "[" + sender + "] ";
                        style = userStyle;
                    }
                    break;
                    
                case PRIVATE_MESSAGE:
                    if (sender.equals(username)) {
                        prefix = "[私聊->'" + message.getReceiver() + "'] ";
                    } else {
                        prefix = "[私聊来自'" + sender + "'] ";
                    }
                    style = privateStyle;
                    break;
                    
                default:
                    break;
            }
            
            appendMessage(prefix, content, style);
        });
    }
    
    @Override
    public void onErrorReceived(ChatMessage message) {
        SwingUtilities.invokeLater(() -> {
            appendMessage("[错误] ", message.getContent(), errorStyle);
        });
    }
    
    @Override
    public void onUserListUpdated(List<String> users) {
        SwingUtilities.invokeLater(() -> {
            // 更新用户列表模型
            userListModel.clear();
            for (String user : users) {
                userListModel.addElement(user);
            }
            
            // 更新接收者下拉框
            updateReceiverCombo(users);
        });
    }
    
    // ConnectionListener 接口实现
    @Override
    public void onConnected() {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText("已连接");
            connectButton.setEnabled(false);
            disconnectButton.setEnabled(true);
            sendButton.setEnabled(true);
            messageArea.setEnabled(true);
            receiverCombo.setEnabled(true);
            appendMessage("[系统消息] ", "已连接到聊天服务器", serverStyle);
        });
    }
    
    @Override
    public void onDisconnected() {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText("未连接");
            connectButton.setEnabled(true);
            disconnectButton.setEnabled(false);
            sendButton.setEnabled(false);
            messageArea.setEnabled(false);
            receiverCombo.setEnabled(false);
            userListModel.clear();
            appendMessage("[系统消息] ", "已断开与聊天服务器的连接", serverStyle);
        });
    }
    
    @Override
    public void onConnectionError(String errorMessage) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText("连接错误");
            connectButton.setEnabled(true);
            disconnectButton.setEnabled(false);
            sendButton.setEnabled(false);
            messageArea.setEnabled(false);
            receiverCombo.setEnabled(false);
            appendMessage("[错误] ", "连接错误: " + errorMessage, errorStyle);
        });
    }
    
    @Override
    public void onConnectionFailed(String errorMessage) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText("连接失败");
            connectButton.setEnabled(true);
            disconnectButton.setEnabled(false);
            appendMessage("[错误] ", "连接失败: " + errorMessage, errorStyle);
            JOptionPane.showMessageDialog(this, "无法连接到聊天服务器: " + errorMessage, "连接失败", JOptionPane.ERROR_MESSAGE);
        });
    }
    
    /**
     * 测试方法
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            ChatFrame chatFrame = new ChatFrame("测试用户");
            chatFrame.setVisible(true);
        });
    }
} 