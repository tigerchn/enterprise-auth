package com.example.auth.system.service.impl;

import com.example.auth.system.entity.SysLoginLog;
import com.example.auth.system.entity.SysUser;
import com.example.auth.system.mapper.SysLoginLogMapper;
import com.example.auth.system.service.LoginLogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoginLogServiceImpl implements LoginLogService {

    private final SysLoginLogMapper loginLogMapper;

    @Override
    public void recordSuccess(SysUser user, HttpServletRequest request) {
        SysLoginLog log = baseLog(user.getUsername(), request);
        log.setUserId(user.getId());
        log.setStatus(1);
        log.setMessage("登录成功");
        loginLogMapper.insert(log);
    }

    @Override
    public void recordFail(String username, String message, HttpServletRequest request) {
        SysLoginLog log = baseLog(username, request);
        log.setStatus(0);
        log.setMessage(message);
        loginLogMapper.insert(log);
    }

    private SysLoginLog baseLog(String username, HttpServletRequest request) {
        SysLoginLog log = new SysLoginLog();
        log.setUsername(username);
        log.setIp(resolveClientIp(request));
        log.setUserAgent(request.getHeader("User-Agent"));
        log.setLoginTime(LocalDateTime.now());
        return log;
    }

    private String resolveClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isBlank()) {
            return ip.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
