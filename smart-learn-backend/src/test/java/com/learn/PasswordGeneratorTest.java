package com.learn;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordGeneratorTest {

    @Test
    public void generateNewPassword() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        // 对 "123456" 进行加密
        String encodedPassword = encoder.encode("123456");
        System.out.println("新生成的 BCrypt 密码: " + encodedPassword);
    }
}