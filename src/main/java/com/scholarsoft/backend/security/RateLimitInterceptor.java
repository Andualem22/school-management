package com.scholarsoft.backend.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final Map<String, Long> requestCounts = new ConcurrentHashMap<>();
    private static final int MAX_REQUESTS = 100; // per minute
    private static final long TIME_LIMIT = TimeUnit.MINUTES.toMillis(1);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String clientIp = request.getRemoteAddr();
        long currentTime = System.currentTimeMillis();

        requestCounts.entrySet().removeIf(entry -> currentTime - entry.getValue() > TIME_LIMIT);

        long count = requestCounts.keySet().stream().filter(ip -> ip.startsWith(clientIp)).count();

        if (count >= MAX_REQUESTS) {
            response.setStatus(429); // Too Many Requests
            response.getWriter().write("{\"status\": 429, \"message\": \"Rate limit exceeded. Please try again in a minute.\"}");
            return false;
        }

        requestCounts.put(clientIp + "-" + currentTime, currentTime);
        return true;
    }
}
