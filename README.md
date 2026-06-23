# Enterprise Auth

JDK 21 + Spring Boot 3.4 + Sa-Token 企业级权限认证骨架（多模块 Maven 工程）。

详细设计见：[docs/JDK21-SpringBoot-SaToken-企业级整合方案.md](docs/JDK21-SpringBoot-SaToken-企业级整合方案.md)

## 模块结构

```
enterprise-auth/
├── auth-common/      # 统一响应、异常、常量
├── auth-system/      # 用户/角色/权限业务与 API
├── auth-framework/   # Sa-Token、MyBatis-Plus、全局异常
└── auth-api/         # 启动入口与配置文件
```

## 快速启动（local 模式，无需 MySQL/Redis）

默认使用 H2 内存库 + Sa-Token 内存会话，适合本地体验与单元测试。

```bash
mvn clean package -DskipTests
mvn spring-boot:run -pl auth-api
```

或：

```bash
cd auth-api
mvn spring-boot:run
```

启动后访问：

| 地址 | 说明 |
|------|------|
| http://localhost:8080/doc.html | Knife4j API 文档 |
| http://localhost:8080/h2-console | H2 控制台（JDBC URL 见 application-local.yml） |

**默认账号**：`admin` / `Admin@123`

## dev 模式（MySQL + Redis）

1. 启动依赖服务：

```bash
docker compose -f docker-compose.dev.yml up -d
```

2. 启用 Redis 依赖（Maven profile）并将配置类复制到工程：

```bash
# 复制 Redis 会话配置（仅需一次）
cp docs/templates/RedisSaTokenConfig.java auth-api/src/main/java/com/example/auth/config/

# 带 Redis 依赖编译运行
mvn spring-boot:run -pl auth-api -Pdev-redis -Dspring-boot.run.profiles=dev
```

3. 首次启动会自动初始化管理员账号与 RBAC 数据（若库中尚无 admin 用户）。

> local 模式默认使用 Sa-Token 内存会话；生产多实例部署请务必接入 Redis，参见整合方案文档第 9 章。

## API 示例

```bash
# 登录
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"admin\",\"password\":\"Admin@123\"}"

# 获取当前用户信息（替换 TOKEN）
curl http://localhost:8080/api/auth/info \
  -H "Authorization: Bearer TOKEN"

# 用户列表（需 system:user:list 权限）
curl "http://localhost:8080/api/system/users?page=1&size=10" \
  -H "Authorization: Bearer TOKEN"
```

## 已实现能力（Phase 1~3）

- [x] 多模块 Maven 工程骨架
- [x] Sa-Token 登录 / 登出 / 路由拦截
- [x] StpInterface RBAC 权限加载
- [x] `@SaCheckPermission` 接口鉴权
- [x] BCrypt 密码、登录日志
- [x] 用户 / 角色分页查询 API
- [x] 统一响应体与全局异常处理
- [x] Knife4j API 文档（/doc.html）
- [x] local（H2）与 dev（MySQL+Redis）双环境

## 环境要求

- JDK 21+
- Maven 3.9+
- Docker（仅 dev 模式需要）

## 运行测试

```bash
mvn test -pl auth-api
```
