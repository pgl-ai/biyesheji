package com.learn.common;

/**
 * 系统常量类
 */
public class Constant {
    // 用户身份类型
    public static final Integer USER_TYPE_STUDENT = 1; // 学生
    public static final Integer USER_TYPE_TEACHER = 2;   // 教师
    public static final Integer USER_TYPE_ADMIN = 3;     // 管理员

    // 试题题型
    public static final Integer QUESTION_TYPE_SINGLE = 1; // 单选
    public static final Integer QUESTION_TYPE_MULTIPLE = 2; // 多选
    public static final Integer QUESTION_TYPE_JUDGE = 3;   // 判断
    public static final Integer QUESTION_TYPE_SHORT = 4;   // 简答

    // 答题是否正确
    public static final Integer ANSWER_CORRECT = 1; // 正确
    public static final Integer ANSWER_ERROR = 0;   // 错误

    // Redis键前缀
    public static final String REDIS_KEY_JWT = "smart:learn:jwt:"; // Token缓存
    public static final String REDIS_KEY_USER = "smart:learn:user:"; // 用户信息缓存

    // JWT前缀
    public static final String JWT_PREFIX = "Bearer ";
}