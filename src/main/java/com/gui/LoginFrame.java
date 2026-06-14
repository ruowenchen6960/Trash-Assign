package com.gui;

import com.dao.UserLoginDao;
import com.util.SM3Util;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField tfStudentNo;
    private JPasswordField pfPassword;
    private JButton btnLogin;
    private int loginAttempts = 0;
    private UserLoginDao loginDao = new UserLoginDao();

    public LoginFrame() {
        setTitle("学生成绩管理系统 - 登录");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("学号:"));
        tfStudentNo = new JTextField();
        panel.add(tfStudentNo);
        panel.add(new JLabel("密码:"));
        pfPassword = new JPasswordField();
        panel.add(pfPassword);
        panel.add(new JLabel(""));
        btnLogin = new JButton("登录");
        panel.add(btnLogin);
        add(panel);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {
        String studentNo = tfStudentNo.getText().trim();
        String password = new String(pfPassword.getPassword());

        if (studentNo.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入学号和密码", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String storedHash = loginDao.getPasswordByStudentNo(studentNo);
        if (storedHash == null) {
            loginFailed();
            return;
        }

        String inputHash = SM3Util.hash(password);
        if (inputHash.equalsIgnoreCase(storedHash)) {
            JOptionPane.showMessageDialog(this, "登录成功！", "成功", JOptionPane.INFORMATION_MESSAGE);
            new MainFrame(studentNo).setVisible(true);
            dispose();
        } else {
            loginFailed();
        }
    }

    private void loginFailed() {
        loginAttempts++;
        if (loginAttempts >= 3) {
            JOptionPane.showMessageDialog(this, "连续三次登录失败，程序将退出", "错误", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        } else {
            JOptionPane.showMessageDialog(this, "学号或密码错误，剩余尝试次数: " + (3 - loginAttempts), "错误", JOptionPane.ERROR_MESSAGE);
            tfStudentNo.setText("");
            pfPassword.setText("");
        }
    }
}