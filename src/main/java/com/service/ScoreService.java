package com.service;

import com.dao.ScoreDao;
import com.entity.Score;
import com.entity.ScoreVO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ScoreService {
    private ScoreDao scoreDao = new ScoreDao();

    private BigDecimal calculateGradePoint(BigDecimal score) {
        if (score.compareTo(BigDecimal.valueOf(60)) < 0) return BigDecimal.ZERO;
        BigDecimal gp = score.subtract(BigDecimal.valueOf(50))
                .divide(BigDecimal.valueOf(10), 2, RoundingMode.HALF_UP);
        return gp.compareTo(BigDecimal.valueOf(4.0)) > 0 ? BigDecimal.valueOf(4.0) : gp;
    }

    public void updateAllGradePoints(String studentNo) {
        List<Score> scores = scoreDao.getScoresByStudentNo(studentNo);
        for (Score score : scores) {
            BigDecimal newGp = calculateGradePoint(score.getScore());
            if (score.getGradePoint() == null || newGp.compareTo(score.getGradePoint()) != 0) {
                scoreDao.updateGradePoint(score.getId(), newGp);
            }
        }
    }

    public List<ScoreVO> getScoreDetails(String studentNo) {
        return scoreDao.getScoreDetailsWithCourse(studentNo);
    }

    public BigDecimal calculateWeightedAverageGPA(List<ScoreVO> details) {
        BigDecimal totalCredits = BigDecimal.ZERO;
        BigDecimal totalPoints = BigDecimal.ZERO;
        for (ScoreVO vo : details) {
            BigDecimal credit = vo.getCredit();
            BigDecimal gp = vo.getGradePoint() != null ? vo.getGradePoint() : BigDecimal.ZERO;
            totalCredits = totalCredits.add(credit);
            totalPoints = totalPoints.add(credit.multiply(gp));
        }
        if (totalCredits.compareTo(BigDecimal.ZERO) == 0) return BigDecimal.ZERO;
        return totalPoints.divide(totalCredits, 2, RoundingMode.HALF_UP);
    }
}
