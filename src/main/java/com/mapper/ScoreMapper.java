package com.mapper;

import com.entity.Score;
import com.entity.ScoreVO;
import java.math.BigDecimal;
import java.util.List;

public interface ScoreMapper {
    List<Score> getScoresByStudentNo(String studentNo);
    void updateGradePoint(Integer id, BigDecimal gradePoint);
    List<ScoreVO> getScoreDetailsWithCourse(String studentNo);
}