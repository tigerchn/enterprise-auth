package com.example.auth.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.auth.common.result.PageResult;
import com.example.auth.system.dto.RoleVO;
import com.example.auth.system.entity.SysRole;
import com.example.auth.system.mapper.SysRoleMapper;
import com.example.auth.system.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final SysRoleMapper roleMapper;

    @Override
    public PageResult<RoleVO> listRoles(int page, int size) {
        IPage<SysRole> rolePage = roleMapper.selectPage(new Page<>(page, size), null);
        List<RoleVO> records = rolePage.getRecords().stream().map(this::toVO).toList();
        return PageResult.of(rolePage.getTotal(), records);
    }

    private RoleVO toVO(SysRole role) {
        RoleVO vo = new RoleVO();
        vo.setId(role.getId());
        vo.setRoleCode(role.getRoleCode());
        vo.setRoleName(role.getRoleName());
        vo.setStatus(role.getStatus());
        return vo;
    }
}
