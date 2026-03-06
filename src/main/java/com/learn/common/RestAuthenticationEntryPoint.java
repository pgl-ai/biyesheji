package com.learn.common;

import cn.hutool.json.JSONUtil;
import com.learn.common.Result;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 未登录/Token无效时，返回JSON格式提示
 */
@Component
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException { // 移除了未使用的 ServletException 声明
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        PrintWriter writer = response.getWriter();
        Result<Object> result = Result.error(401, "未登录或登录已过期，请重新登录");
        writer.write(JSONUtil.toJsonStr(result));
        writer.flush();
        writer.close();
    }
}