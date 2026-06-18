package com.example.plan.service;
/** @author PLanxuli */
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.plan.dto.LoginRequest;
import com.example.plan.dto.UserCreateRequest;
import com.example.plan.entity.SysUser;
import com.example.plan.utils.AuthUser;
import com.example.plan.vo.LoginResponse;
import com.example.plan.vo.UserVO;

public interface SysUserService extends IService<SysUser> {
    LoginResponse login(LoginRequest request);

    UserVO createUser(UserCreateRequest request);

    UserVO getCurrentUser(AuthUser authUser);

    SysUser requireUser(Long userId);

    String resolveRealName(Long userId);
}
