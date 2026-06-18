package com.example.plan.utils;
/** @author PLanxuli */
import com.example.plan.common.BusinessException;

public final class CurrentUserContext {
    private static final ThreadLocal<AuthUser> CURRENT = new ThreadLocal<>();

    private CurrentUserContext() {
    }

    public static void set(AuthUser user) {
        CURRENT.set(user);
    }

    public static AuthUser get() {
        AuthUser user = CURRENT.get();
        if (user == null) {
            throw new BusinessException(401, "未登录或登录已失效");
        }
        return user;
    }

    public static void clear() {
        CURRENT.remove();
    }
}
