package com.util;

import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.digest.SM3;

public class SM3Util {
    public static String hash(String input) {
        SM3 sm3 = SmUtil.sm3();
        return sm3.digestHex(input);
    }
}