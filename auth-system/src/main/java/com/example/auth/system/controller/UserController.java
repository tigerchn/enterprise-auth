package com.example.auth.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.example.auth.common.constant.ApiDocConstants;
import com.example.auth.common.result.PageResult;
import com.example.auth.common.result.R;
import com.example.auth.system.dto.UserVO;
import com.example.auth.system.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "用户管理", description = "系统用户查询（需 system:user:list 权限）")
@RestController
@RequestMapping("/api/system/users")
@RequiredArgsConstructor
@SecurityRequirement(name = ApiDocConstants.SCHEME_NAME)
public class UserController {

    private final UserService userService;

    @Operation(summary = "分页查询用户", description = "按页码分页返回用户列表")
    @SaCheckPermission("system:user:list")
    @GetMapping
    public R<PageResult<UserVO>> list(
            @Parameter(description = "页码，从 1 开始", example = "1")
            @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页条数", example = "10")
            @RequestParam(defaultValue = "10") int size) {
        return R.ok(userService.listUsers(page, size));
    }
}
