# plan2 后端

日/月计划与成果验收系统后端，技术栈为 Spring Boot + MyBatis Plus。

## 运行

```bash
mvn spring-boot:run
```

默认地址：`http://localhost:8080`

默认使用 H2 内存数据库，启动时自动建表和初始化用户。需要 MySQL 时，把 `src/main/resources/application.yml` 里的 datasource 换成 MySQL 配置，并执行 `src/main/resources/schema.sql`。

## 默认账号

| 用户 | 密码 | 角色 |
| --- | --- | --- |
| `emp01` | `123456` | `EMPLOYEE` |
| `leader01` | `123456` | `LEADER` |

登录后把返回的 token 放到请求头：

```http
Authorization: Bearer <token>
```

也可以使用：

```http
X-Token: <token>
```

## 状态值

计划类型：

- `DAY`：日计划，必须传 `planDate`，格式 `yyyy-MM-dd`
- `MONTH`：月计划，必须传 `planMonth`，格式 `yyyy-MM`

计划状态：

- `SUBMITTED`：待领导审批
- `APPROVED`：审批通过
- `REJECTED`：审批驳回

成果状态：

- `SUBMITTED`：待领导验收
- `ACCEPTED`：验收通过
- `REJECTED`：验收驳回

## 主要接口

### 登录

`POST /api/auth/login`

```json
{
  "username": "emp01",
  "password": "123456"
}
```

### 创建用户

`POST /api/users`

```json
{
  "username": "emp02",
  "password": "123456",
  "realName": "员工二",
  "role": "EMPLOYEE"
}
```

### 员工提交计划

`POST /api/plans`

```json
{
  "planType": "DAY",
  "title": "今日工作计划",
  "content": "完成客户资料整理和日报提交",
  "planDate": "2026-06-18"
}
```

月计划示例：

```json
{
  "planType": "MONTH",
  "title": "6 月工作计划",
  "content": "完成月度客户跟进和项目复盘",
  "planMonth": "2026-06"
}
```

### 计划查询与审批

- 员工查自己的计划：`GET /api/plans/my?status=SUBMITTED&planType=DAY`
- 领导查待审批计划：`GET /api/plans/pending`
- 领导查全部计划：`GET /api/plans/leader`
- 计划详情：`GET /api/plans/{planId}`
- 领导审批计划：`POST /api/plans/{planId}/approval`

```json
{
  "approved": true,
  "comment": "同意执行"
}
```

### 员工提交成果

计划审批通过后才能提交成果。

`POST /api/results`

```json
{
  "planId": 1,
  "resultSummary": "已完成客户资料整理，并提交日报",
  "evidenceUrl": "https://example.com/file"
}
```

### 成果查询与验收

- 员工查自己的成果：`GET /api/results/my`
- 领导查待验收成果：`GET /api/results/pending`
- 领导查全部成果：`GET /api/results/leader`
- 成果详情：`GET /api/results/{resultId}`
- 领导验收成果：`POST /api/results/{resultId}/acceptance`

```json
{
  "accepted": true,
  "comment": "成果符合要求"
}
```
# day-and-month-Plan
