package com.example.auth.system.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "登录响应")
public class LoginVO {

    @Schema(description = "访问令牌，请求头格式：Authorization: Bearer {token}", example = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx")
    private String token;

    @Schema(description = "Token 剩余有效时间（秒）", example = "86400")
    private long tokenTimeout;
}
