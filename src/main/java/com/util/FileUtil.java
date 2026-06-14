package com.util;

import com.entity.ScoreVO;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class FileUtil {
    // 导出成绩到 txt 文件
    public static void exportScore(String studentNo, List<ScoreVO> list, BigDecimal avgPoint) {
        String fileName = studentNo + "_score.txt";
        try (FileWriter fw = new FileWriter(fileName)) {
            // 写入表头
            fw.write("课程编码\t课程名称\t学分\t课程类型\t成绩\t绩点\r\n");
            // 写入每条成绩
            for (ScoreVO vo : list) {
                String line = vo.getCourseCode() + "\t"
                        + vo.getCourseName() + "\t"
                        + vo.getCredit() + "\t"
                        + vo.getCourseType() + "\t"
                        + vo.getScore() + "\t"
                        + vo.getGradePoint() + "\r\n";
                fw.write(line);
            }
            // 最后一行：平均绩点
            fw.write("学生平均绩点：" + avgPoint);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}