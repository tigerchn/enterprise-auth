package com.example.auth.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.auth.common.constant.ApiDocConstants;
import com.example.auth.common.result.R;
import com.example.auth.system.dto.LoginRequest;
import com.example.auth.system.dto.LoginVO;
import com.example.auth.system.dto.UserInfoVO;
import com.example.auth.system.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "认证管理", description = "登录、登出、获取当前登录用户信息")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "用户登录", description = "使用账号密码登录，成功后返回 Token，后续请求在 Header 携带：Authorization: Bearer {token}")
    @SecurityRequirements
    @PostMapping("/login")
    public R<LoginVO> login(@Valid @RequestBody LoginRequest request, HttpServletRequest httpRequest) {
        return R.ok(authService.login(request, httpRequest));
    }

    @Operation(summary = "用户登出", description = "注销当前 Token，使其立即失效")
    @SecurityRequirement(name = ApiDocConstants.SCHEME_NAME)
    @PostMapping("/logout")
    @SaCheckLogin
    public R<Void> logout() {
        authService.logout();
        return R.ok();
    }

    @Operation(summary = "获取当前用户信息", description = "返回当前登录用户的账号、角色、权限列表")
    @SecurityRequirement(name = ApiDocConstants.SCHEME_NAME)
    @GetMapping("/info")
    @SaCheckLogin
    public R<UserInfoVO> info() {
        return R.ok(authService.getCurrentUserInfo());
    }
}
