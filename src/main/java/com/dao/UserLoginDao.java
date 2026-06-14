package com.dao;

import com.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

public class UserLoginDao {
    public String getPasswordByStudentNo(String studentNo) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            return session.selectOne("com.mapper.UserLoginMapper.getPasswordByStudentNo", studentNo);
        }
    }
}