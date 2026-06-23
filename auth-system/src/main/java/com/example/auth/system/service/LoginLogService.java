package com.example.auth.system.service;

import com.example.auth.system.entity.SysUser;
import jakarta.servlet.http.HttpServletRequest;

public interface LoginLogService {

    void recordSuccess(SysUser user, HttpServletRequest request);

    void recordFail(String username, String message, HttpServletRequest request);
}
