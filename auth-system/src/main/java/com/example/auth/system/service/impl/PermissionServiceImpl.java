package com.example.auth.system.service.impl;

import com.example.auth.system.mapper.SysUserMapper;
import com.example.auth.system.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final SysUserMapper userMapper;

    @Override
    public List<String> listPermCodesByUserId(Long userId) {
        return userMapper.selectPermCodesByUserId(userId);
    }

    @Override
    public List<String> listRoleCodesByUserId(Long userId) {
        return userMapper.selectRoleCodesByUserId(userId);
    }
}
