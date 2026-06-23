CREATE TABLE IF NOT EXISTS sys_user (
    id          BIGINT PRIMARY KEY,
    username    VARCHAR(64)  NOT NULL UNIQUE,
    password    VARCHAR(128) NOT NULL,
    nickname    VARCHAR(64),
    dept_id     BIGINT,
    status      TINYINT DEFAULT 1,
    deleted     TINYINT DEFAULT 0,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS sys_role (
    id        BIGINT PRIMARY KEY,
    role_code VARCHAR(64) NOT NULL UNIQUE,
    role_name VARCHAR(64) NOT NULL,
    status    TINYINT DEFAULT 1,
    deleted   TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS sys_menu (
    id        BIGINT PRIMARY KEY,
    parent_id BIGINT DEFAULT 0,
    menu_name VARCHAR(64) NOT NULL,
    perm_code VARCHAR(128),
    menu_type TINYINT,
    path      VARCHAR(128),
    sort      INT DEFAULT 0,
    status    TINYINT DEFAULT 1,
    deleted   TINYINT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS sys_user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE IF NOT EXISTS sys_role_menu (
    role_id BIGINT NOT NULL,
    menu_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, menu_id)
);

CREATE TABLE IF NOT EXISTS sys_login_log (
    id         BIGINT PRIMARY KEY,
    username   VARCHAR(64),
    user_id    BIGINT,
    ip         VARCHAR(64),
    user_agent VARCHAR(512),
    status     TINYINT,
    message    VARCHAR(255),
    login_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
