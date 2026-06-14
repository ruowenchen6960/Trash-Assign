package com.dao;

import com.entity.Score;
import com.entity.ScoreVO;
import com.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScoreDao {
    public List<Score> getScoresByStudentNo(String studentNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            return session.selectList("com.mapper.ScoreMapper.getScoresByStudentNo", studentNo);
        }
    }

    public void updateGradePoint(Integer id, BigDecimal gradePoint) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            Map<String, Object> params = new HashMap<>();
            params.put("id", id);
            params.put("gradePoint", gradePoint);
            session.update("com.mapper.ScoreMapper.updateGradePoint", params);
            session.commit();
        }
    }

    public List<ScoreVO> getScoreDetailsWithCourse(String studentNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            return session.selectList("com.mapper.ScoreMapper.getScoreDetailsWithCourse", studentNo);
        }
    }
}