package com.example.auth.system.service;

import com.example.auth.common.result.PageResult;
import com.example.auth.system.dto.UserVO;

public interface UserService {

    PageResult<UserVO> listUsers(int page, int size);
}
