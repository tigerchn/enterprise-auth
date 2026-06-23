package com.example.auth.system.service.impl;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import com.example.auth.common.exception.BizException;
import com.example.auth.system.dto.LoginRequest;
import com.example.auth.system.dto.LoginVO;
import com.example.auth.system.dto.UserInfoVO;
import com.example.auth.system.entity.SysUser;
import com.example.auth.system.mapper.SysUserMapper;
import com.example.auth.system.service.AuthService;
import com.example.auth.system.service.LoginLogService;
import com.example.auth.system.service.PermissionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SysUserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final LoginLogService loginLogService;
    private final PermissionService permissionService;

    @Override
    public LoginVO login(LoginRequest request, HttpServletRequest httpRequest) {
        SysUser user = userMapper.selectByUsername(request.getUsername());
        if (user == null || user.getStatus() == null || user.getStatus() != 1) {
            loginLogService.recordFail(request.getUsername(), "账号不存在或已禁用", httpRequest);
            throw new BizException("账号或密码错误");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            loginLogService.recordFail(user.getUsername(), "密码错误", httpRequest);
            throw new BizException("账号或密码错误");
        }

        StpUtil.login(user.getId());
        SaSession session = StpUtil.getSession();
        session.set("username", user.getUsername());
        if (user.getNickname() != null) {
            session.set("nickname", user.getNickname());
        }
        if (user.getDeptId() != null) {
            session.set("deptId", user.getDeptId());
        }

        loginLogService.recordSuccess(user, httpRequest);

        return LoginVO.builder()
                .token(StpUtil.getTokenValue())
                .tokenTimeout(StpUtil.getTokenTimeout())
                .build();
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }

    @Override
    public UserInfoVO getCurrentUserInfo() {
        long userId = StpUtil.getLoginIdAsLong();
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException(401, "用户不存在或已失效");
        }

        return UserInfoVO.builder()
                .userId(userId)
                .username(user.getUsername())
                .nickname(user.getNickname())
                .roles(permissionService.listRoleCodesByUserId(userId))
                .permissions(permissionService.listPermCodesByUserId(userId))
                .build();
    }
}
