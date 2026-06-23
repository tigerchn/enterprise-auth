package com.example.auth.system.service;

import com.example.auth.system.dto.LoginRequest;
import com.example.auth.system.dto.LoginVO;
import com.example.auth.system.dto.UserInfoVO;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

    LoginVO login(LoginRequest request, HttpServletRequest httpRequest);

    void logout();

    UserInfoVO getCurrentUserInfo();
}
