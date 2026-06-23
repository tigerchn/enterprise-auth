package com.example.auth.init;

import com.example.auth.common.constant.AuthConstants;
import com.example.auth.system.entity.SysMenu;
import com.example.auth.system.entity.SysRole;
import com.example.auth.system.entity.SysUser;
import com.example.auth.system.mapper.SysMenuMapper;
import com.example.auth.system.mapper.SysRoleMapper;
import com.example.auth.system.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final SysUserMapper userMapper;
    private final SysRoleMapper roleMapper;
    private final SysMenuMapper menuMapper;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(ApplicationArguments args) {
        if (userMapper.selectByUsername(AuthConstants.DEFAULT_ADMIN_USERNAME) != null) {
            return;
        }

        SysRole adminRole = new SysRole();
        adminRole.setRoleCode(AuthConstants.ROLE_ADMIN);
        adminRole.setRoleName("超级管理员");
        adminRole.setStatus(1);
        adminRole.setDeleted(0);
        roleMapper.insert(adminRole);

        SysUser admin = new SysUser();
        admin.setUsername(AuthConstants.DEFAULT_ADMIN_USERNAME);
        admin.setPassword(passwordEncoder.encode(AuthConstants.DEFAULT_ADMIN_PASSWORD));
        admin.setNickname("超级管理员");
        admin.setStatus(1);
        admin.setDeleted(0);
        admin.setCreateTime(LocalDateTime.now());
        admin.setUpdateTime(LocalDateTime.now());
        userMapper.insert(admin);

        SysMenu userListMenu = createMenu(0L, "用户列表", "system:user:list", 2, "/system/users", 1);
        SysMenu roleListMenu = createMenu(0L, "角色列表", "system:role:list", 2, "/system/roles", 2);
        menuMapper.insert(userListMenu);
        menuMapper.insert(roleListMenu);

        jdbcTemplate.update("INSERT INTO sys_user_role (user_id, role_id) VALUES (?, ?)",
                admin.getId(), adminRole.getId());
        jdbcTemplate.update("INSERT INTO sys_role_menu (role_id, menu_id) VALUES (?, ?)",
                adminRole.getId(), userListMenu.getId());
        jdbcTemplate.update("INSERT INTO sys_role_menu (role_id, menu_id) VALUES (?, ?)",
                adminRole.getId(), roleListMenu.getId());

        log.info("初始化完成：默认管理员账号 {} / {}", AuthConstants.DEFAULT_ADMIN_USERNAME,
                AuthConstants.DEFAULT_ADMIN_PASSWORD);
    }

    private SysMenu createMenu(Long parentId, String name, String permCode, int menuType, String path, int sort) {
        SysMenu menu = new SysMenu();
        menu.setParentId(parentId);
        menu.setMenuName(name);
        menu.setPermCode(permCode);
        menu.setMenuType(menuType);
        menu.setPath(path);
        menu.setSort(sort);
        menu.setStatus(1);
        menu.setDeleted(0);
        return menu;
    }
}
