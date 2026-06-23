package com.example.auth.system.service;

import java.util.List;

public interface PermissionService {

    List<String> listPermCodesByUserId(Long userId);

    List<String> listRoleCodesByUserId(Long userId);
}
