package com.ecjtu.filter;

import com.ecjtu.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(TokenFilter.class);

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //servletRequest:请求对象
        //servletResponse:响应对象
        //filterChain:过滤器链
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //获取请求的URI
        String requestURI = request.getRequestURI();
        //判断url是否包含/login,如果包含,则是登录操作,放行
        if (requestURI.contains("login")) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        //获取请求头中的token
        String token = request.getHeader("token");
        //token不存在或为空,返回401状态码
        if (token == null || token.isEmpty()) {
            log.info("令牌不存在或为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //解析token,如果token无效,返回401状态码
        try {
            JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌无效，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //令牌有效,放行
        log.info("令牌有效，放行");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
