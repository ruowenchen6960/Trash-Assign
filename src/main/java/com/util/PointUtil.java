package com.util;

import java.math.BigDecimal;

public class PointUtil {
    // 根据分数计算绩点
    public static BigDecimal calcPoint(BigDecimal score) {
        double s = score.doubleValue();
        if (s >= 90) return new BigDecimal("4.00");
        else if (s >= 80) return new BigDecimal("3.00");
        else if (s >= 70) return new BigDecimal("2.00");
        else if (s >= 60) return new BigDecimal("1.00");
        else return new BigDecimal("0.00");
    }
}
