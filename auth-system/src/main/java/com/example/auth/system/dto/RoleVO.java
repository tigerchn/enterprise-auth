package com.example.auth.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "角色信息")
public class RoleVO {

    @Schema(description = "角色 ID", example = "1")
    private Long id;

    @Schema(description = "角色编码", example = "admin")
    private String roleCode;

    @Schema(description = "角色名称", example = "超级管理员")
    private String roleName;

    @Schema(description = "状态：1 正常，0 禁用", example = "1")
    private Integer status;
}
