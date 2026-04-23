# 后端 API（Spring Boot 3 + Java 17）

## 配置

默认连接 [application.yml](src/main/resources/application.yml) 中的 MySQL（请按本机环境修改）：

- 库名：`counselor_qualify`
- 用户：`root` / `123456`

可在项目根目录执行 `docker compose up -d` 启动 MySQL。

## 运行

```bash
mvn spring-boot:run
```

服务地址：`http://localhost:8080`

首次启动使用 `spring.jpa.hibernate.ddl-auto: update` 自动建表。

## 主要接口

- `POST /api/auth/register` — 注册（`role`: `USER` | `COUNSELOR`，不允许创建 `ADMIN`）
- `POST /api/auth/login` — 登录，返回 JWT
- `GET /api/counselors` — 分页查询（匿名可访问）
- `GET /api/counselors/{counselorUserId}` — 详情（带 JWT 时普通用户可看到 `myRating`）
- `GET/PUT /api/counselor/me/profile` — 咨询师维护本人档案（需咨询师角色）
- `GET /api/admin/counselors/pending` — 管理员查询待审核列表
- `PUT /api/admin/counselors/{counselorUserId}/verify` — 管理员通过审核
- `PUT /api/admin/counselors/{counselorUserId}/reject` — 管理员驳回审核
- `POST/PUT /api/counselors/{counselorUserId}/ratings` — 用户四维评价（需普通用户角色）

## 唯一管理员初始化

启动时若数据库中不存在 `ADMIN` 角色账号，系统会自动创建一个管理员。配置位于：

- `app.admin.enabled`
- `app.admin.username`
- `app.admin.password`

建议首次登录后立即修改管理员密码（本项目当前为教学示例，默认密码仅用于初始化）。

请求头：`Authorization: Bearer <token>`
