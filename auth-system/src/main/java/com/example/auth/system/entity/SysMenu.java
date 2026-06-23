package com.example.auth.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_menu")
public class SysMenu {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    private Long parentId;

    private String menuName;

    private String permCode;

    /** 1目录 2菜单 3按钮 */
    private Integer menuType;

    private String path;

    private Integer sort;

    private Integer status;

    @TableLogic
    private Integer deleted;
}
