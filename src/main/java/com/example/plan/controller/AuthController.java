package com.example.plan.controller;
/** @author PLanxuli */
import com.example.plan.common.ApiResponse;
import com.example.plan.dto.LoginRequest;
import com.example.plan.service.SysUserService;
import com.example.plan.utils.CurrentUserContext;
import com.example.plan.vo.LoginResponse;
import com.example.plan.vo.UserVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final SysUserService sysUserService;

    public AuthController(SysUserService sysUserService) {
        this.sysUserService = sysUserService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(sysUserService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<UserVO> me() {
        return ApiResponse.success(sysUserService.getCurrentUser(CurrentUserContext.get()));
    }
}
