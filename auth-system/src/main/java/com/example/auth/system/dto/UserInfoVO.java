package com.example.auth.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@Schema(description = "当前登录用户信息")
public class UserInfoVO {

    @Schema(description = "用户 ID", example = "1")
    private Long userId;

    @Schema(description = "用户名", example = "admin")
    private String username;

    @Schema(description = "昵称", example = "超级管理员")
    private String nickname;

    @Schema(description = "角色编码列表", example = "[\"admin\"]")
    private List<String> roles;

    @Schema(description = "权限标识列表", example = "[\"system:user:list\",\"system:role:list\"]")
    private List<String> permissions;
}
