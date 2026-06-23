package com.example.auth.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.auth.common.result.PageResult;
import com.example.auth.system.dto.UserVO;
import com.example.auth.system.entity.SysUser;
import com.example.auth.system.mapper.SysUserMapper;
import com.example.auth.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final SysUserMapper userMapper;

    @Override
    public PageResult<UserVO> listUsers(int page, int size) {
        IPage<SysUser> userPage = userMapper.selectPage(new Page<>(page, size), null);
        List<UserVO> records = userPage.getRecords().stream().map(this::toVO).toList();
        return PageResult.of(userPage.getTotal(), records);
    }

    private UserVO toVO(SysUser user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setDeptId(user.getDeptId());
        vo.setStatus(user.getStatus());
        return vo;
    }
}
