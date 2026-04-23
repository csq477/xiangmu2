# 心理咨询咨询师资质查询与评价系统

基于 **Spring Boot 3（Java 17）** 与 **Vue 3 + Vite** 的全栈示例：支持按证书编号、擅长领域、用户评分检索咨询师；咨询师维护公开档案并提交审核；管理员审核通过后显示已核验；普通用户四维评价咨询师，降低信息不对称风险。

## 环境要求

- JDK 17、Maven 3.6+
- Node.js 18+（前端）
- Docker（可选，用于启动 MySQL）

## 1. 启动数据库（可选）

在项目根目录：

```bash
docker compose up -d
```

等待 MySQL 就绪后，后端会使用 `application.yml` 中的连接串自动建表（`ddl-auto: update`）。

## 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认端口：`http://localhost:8080`

## 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

浏览器访问：`http://localhost:5173`（开发环境通过 Vite 将 `/api` 代理到 `8080`）。

## 功能自测建议

1. 首次启动时系统会自动初始化唯一管理员账号（见后端 `application.yml` 的 `app.admin` 配置）。
2. 注册两个账号：一个角色选「心理咨询师」，一个选「普通用户」。
3. 咨询师登录后进入「我的档案」，填写证书编号、擅长领域并保存，状态会变为「核验中」。
4. 使用管理员登录「审核管理」，对待审核咨询师执行通过/驳回。
5. 普通用户登录后在详情页提交四维评分（专业性、沟通共情、责任心、效果满意度）与短评。

## 目录说明

- [backend/](backend/) — REST API、JWT、JPA 实体与业务逻辑
- [frontend/](frontend/) — Vue3 SPA、Element Plus、Pinia、Vue Router

证书与资质信息由咨询师自行填报；当前为平台管理员审核模式，不包含与官方发证机构的实时联网核验，可在报告中说明后续扩展方向。
