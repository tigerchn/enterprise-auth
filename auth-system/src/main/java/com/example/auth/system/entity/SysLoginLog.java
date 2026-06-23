package com.example.auth.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_login_log")
public class SysLoginLog {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private String username;

    private Long userId;

    private String ip;

    private String userAgent;

    /** 0失败 1成功 */
    private Integer status;

    private String message;

    private LocalDateTime loginTime;
}
