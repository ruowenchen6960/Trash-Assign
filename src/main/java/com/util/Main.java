package com.util;

import com.gui.LoginFrame;

public class Main {
    public static void main(String[] args) {
        // 设置界面风格为系统样式
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
