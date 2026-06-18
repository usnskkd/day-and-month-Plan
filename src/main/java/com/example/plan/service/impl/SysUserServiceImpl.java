package com.example.plan.service.impl;
/** @author PLanxuli */
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.plan.common.BusinessException;
import com.example.plan.constant.Roles;
import com.example.plan.dto.LoginRequest;
import com.example.plan.dto.UserCreateRequest;
import com.example.plan.entity.SysUser;
import com.example.plan.mapper.SysUserMapper;
import com.example.plan.service.SysUserService;
import com.example.plan.utils.AuthUser;
import com.example.plan.utils.PasswordUtil;
import com.example.plan.utils.TextUtil;
import com.example.plan.utils.TokenUtil;
import com.example.plan.vo.LoginResponse;
import com.example.plan.vo.UserVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Locale;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    private final TokenUtil tokenUtil;

    public SysUserServiceImpl(TokenUtil tokenUtil) {
        this.tokenUtil = tokenUtil;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        String username = TextUtil.trimToNull(request.getUsername());
        SysUser user = getOne(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getUsername, username), false);
        if (user == null || !Boolean.TRUE.equals(user.getEnabled())) {
            throw new BusinessException(401, "账号不存在或已禁用");
        }
        if (!PasswordUtil.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        AuthUser authUser = new AuthUser(user.getId(), user.getUsername(), user.getRealName(), user.getRole());
        String token = tokenUtil.createToken(authUser);

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setRealName(user.getRealName());
        response.setRole(user.getRole());
        return response;
    }

    @Override
    public UserVO createUser(UserCreateRequest request) {
        String role = request.getRole().trim().toUpperCase(Locale.ROOT);
        if (!Roles.isValid(role)) {
            throw new BusinessException("角色只能是 EMPLOYEE 或 LEADER");
        }
        String username = TextUtil.trimToNull(request.getUsername());
        if (!StringUtils.hasText(username)) {
            throw new BusinessException("用户名不能为空");
        }
        long exists = count(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getUsername, username));
        if (exists > 0) {
            throw new BusinessException("用户名已存在");
        }

        SysUser user = new SysUser();
        user.setUsername(username);
        user.setPasswordHash(PasswordUtil.sha256(request.getPassword()));
        user.setRealName(TextUtil.trimToNull(request.getRealName()));
        user.setRole(role);
        user.setEnabled(true);
        save(user);
        return UserVO.from(user);
    }

    @Override
    public UserVO getCurrentUser(AuthUser authUser) {
        return UserVO.from(requireUser(authUser.getUserId()));
    }

    @Override
    public SysUser requireUser(Long userId) {
        SysUser user = getById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return user;
    }

    @Override
    public String resolveRealName(Long userId) {
        if (userId == null) {
            return null;
        }
        SysUser user = getById(userId);
        return user == null ? null : user.getRealName();
    }
}
