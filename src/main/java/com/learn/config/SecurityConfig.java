package com.learn.config;

import com.learn.common.RestAuthenticationEntryPoint;
import com.learn.security.JwtAuthenticationFilter;
import com.learn.service.impl.UserDetailsServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsUtils;

import javax.annotation.Resource;

/**
 * Spring Security 核心配置类
 * 适配：Spring Boot 2.7.x + JWT + 前后端分离
 * 权限：学生/教师/管理员 三级角色控制
 */
@Configuration
@EnableWebSecurity
// 开启方法级权限注解
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Resource
    private UserDetailsServiceImpl userDetailsService;

    @Resource
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Resource
    private RestAuthenticationEntryPoint restAuthenticationEntryPoint;

    /**
     * 密码加密器（BCrypt强哈希）
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 认证管理器Bean（登录接口需要注入使用）
     * 新方式：通过 AuthenticationConfiguration 获取
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * 核心安全配置（新方式：使用 SecurityFilterChain）
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 前后端分离：关闭CSRF
                .csrf().disable()
                // 关闭session（无状态）
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                // 权限拦截规则
                .authorizeRequests()
                // 放行跨域预检请求
                .requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
                // 白名单接口：无需登录即可访问
                .antMatchers(whiteList()).permitAll()

                // 角色权限控制（严格匹配论文权限设计）
                .antMatchers("/student/**").hasRole("STUDENT")    // 学生端接口
                .antMatchers("/teacher/**").hasRole("TEACHER")    // 教师端接口
                .antMatchers("/admin/**").hasRole("ADMIN")        // 管理员端接口

                // 其余所有请求：必须登录认证
                .anyRequest().authenticated()
                .and()
                // 异常处理：未登录/Token无效时返回JSON
                .exceptionHandling().authenticationEntryPoint(restAuthenticationEntryPoint)
                .and()
                // 添加JWT过滤器：在用户名密码认证之前执行
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                // 开启跨域配置
                .cors();

        return http.build();
    }

    /**
     * 白名单接口（完全匹配你的系统所有公共接口）
     */
    private String[] whiteList() {
        return new String[]{
                // 用户模块
                "/user/login",
                "/user/register",
                "/user/forget-pwd",
                // 静态资源/错误页面
                "/error",
                "/favicon.ico",
                // Swagger/ Knife4j 文档（可选）
                "/doc.html",
                "/webjars/**",
                "/swagger-resources/**",
                "/v2/api-docs/**"
        };
    }
}