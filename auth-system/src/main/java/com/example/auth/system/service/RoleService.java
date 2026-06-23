package com.example.auth.system.service;

import com.example.auth.common.result.PageResult;
import com.example.auth.system.dto.RoleVO;

public interface RoleService {

    PageResult<RoleVO> listRoles(int page, int size);
}
