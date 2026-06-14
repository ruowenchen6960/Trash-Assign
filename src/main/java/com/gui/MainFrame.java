package com.gui;

import com.entity.ScoreVO;
import com.service.ScoreService;
import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class MainFrame extends JFrame {
    private String studentNo;
    private ScoreService scoreService = new ScoreService();
    private DefaultListModel<String> listModel;
    private JList<String> scoreList;
    private JLabel lblAverageGPA;
    private List<ScoreVO> currentScoreDetails;
    private BigDecimal currentAvgGPA;

    public MainFrame(String studentNo) {
        this.studentNo = studentNo;
        setTitle("学生成绩管理系统 - " + studentNo);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);

        JPanel buttonPanel = new JPanel();
        JButton btnQuery = new JButton("成绩查询");
        JButton btnReport = new JButton("生成成绩报表");
        JButton btnExit = new JButton("退出系统");
        buttonPanel.add(btnQuery);
        buttonPanel.add(btnReport);
        buttonPanel.add(btnExit);

        listModel = new DefaultListModel<>();
        scoreList = new JList<>(listModel);
        scoreList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(scoreList);

        lblAverageGPA = new JLabel("平均绩点: --", SwingConstants.CENTER);
        lblAverageGPA.setFont(new Font("宋体", Font.BOLD, 14));

        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(lblAverageGPA, BorderLayout.SOUTH);

        btnQuery.addActionListener(e -> queryScores());
        btnReport.addActionListener(e -> generateReport());
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void queryScores() {
        scoreService.updateAllGradePoints(studentNo);
        currentScoreDetails = scoreService.getScoreDetails(studentNo);
        listModel.clear();
        listModel.addElement(String.format("%-12s %-20s %-6s %-10s %-6s %-6s",
                "课程编码", "课程名称", "学分", "类型", "成绩", "绩点"));
        listModel.addElement("--------------------------------------------------------------------------------");
        for (ScoreVO vo : currentScoreDetails) {
            listModel.addElement(String.format("%-12s %-20s %-6.1f %-10s %-6.1f %-6.2f",
                    vo.getCourseCode(),
                    vo.getCourseName(),
                    vo.getCredit(),
                    vo.getCourseType().equals("REQUIRED") ? "必修" : "选修",
                    vo.getScore(),
                    vo.getGradePoint()));
        }
        currentAvgGPA = scoreService.calculateWeightedAverageGPA(currentScoreDetails);
        lblAverageGPA.setText("加权平均绩点: " + currentAvgGPA);
    }

    private void generateReport() {
        if (currentScoreDetails == null || currentScoreDetails.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请先点击“成绩查询”获取数据", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String fileName = studentNo + "_score.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("学生学号: " + studentNo);
            writer.newLine();
            writer.write(String.format("%-12s %-20s %-6s %-10s %-6s %-6s",
                    "课程编码", "课程名称", "学分", "类型", "成绩", "绩点"));
            writer.newLine();
            writer.write("--------------------------------------------------------------------------------");
            writer.newLine();
            for (ScoreVO vo : currentScoreDetails) {
                writer.write(String.format("%-12s %-20s %-6.1f %-10s %-6.1f %-6.2f",
                        vo.getCourseCode(),
                        vo.getCourseName(),
                        vo.getCredit(),
                        vo.getCourseType().equals("REQUIRED") ? "必修" : "选修",
                        vo.getScore(),
                        vo.getGradePoint()));
                writer.newLine();
            }
            writer.write("--------------------------------------------------------------------------------");
            writer.newLine();
            writer.write("加权平均绩点: " + currentAvgGPA);
            JOptionPane.showMessageDialog(this, "成绩报表已生成: " + fileName, "成功", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "生成报表失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}