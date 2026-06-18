package com.example.plan.utils;
/** @author PLanxuli */
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenUtil {
    private final Map<String, AuthUser> tokenStore = new ConcurrentHashMap<>();

    public String createToken(AuthUser user) {
        String token = UUID.randomUUID().toString().replace("-", "");
        tokenStore.put(token, user);
        return token;
    }

    public AuthUser getUser(String token) {
        if (!StringUtils.hasText(token)) {
            return null;
        }
        return tokenStore.get(token);
    }

    public AuthUser getUser(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (!StringUtils.hasText(token)) {
            token = request.getHeader("X-Token");
        }
        return getUser(token);
    }
}
