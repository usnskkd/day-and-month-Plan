package com.example.plan.config;
/** @author PLanxuli */
import com.example.plan.common.BusinessException;
import com.example.plan.common.RequireRole;
import com.example.plan.utils.AuthUser;
import com.example.plan.utils.CurrentUserContext;
import com.example.plan.utils.TokenUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    private final TokenUtil tokenUtil;

    public AuthInterceptor(TokenUtil tokenUtil) {
        this.tokenUtil = tokenUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        AuthUser user = tokenUtil.getUser(request);
        if (user == null) {
            throw new BusinessException(401, "未登录或登录已失效");
        }
        CurrentUserContext.set(user);

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);
        if (requireRole == null) {
            requireRole = handlerMethod.getBeanType().getAnnotation(RequireRole.class);
        }
        if (requireRole != null && requireRole.value().length > 0) {
            boolean matched = Arrays.asList(requireRole.value()).contains(user.getRole());
            if (!matched) {
                CurrentUserContext.clear();
                throw new BusinessException(403, "没有权限访问该接口");
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        CurrentUserContext.clear();
    }
}
