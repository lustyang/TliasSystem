package com.ecjtu.interceptor;

import com.ecjtu.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Component
public class TokenInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(TokenInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取请求头中的token
        String token = request.getHeader("token");
        //token不存在或为空,返回401状态码
        if (token == null || token.isEmpty()) {
            log.info("令牌不存在或为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //解析token,如果token无效,返回401状态码
        Map<String, Object> payload;
        try {
            payload = JwtUtils.parseToken(token);
        } catch (Exception e) {
            log.info("令牌无效，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //令牌有效,放行
        log.info("令牌有效，放行 username:{}", payload.get("username"));
        return true;
    }
}
