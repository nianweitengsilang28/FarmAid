# 支农宝 — API 接口规范

> 后端地址：`http://{host}:8080/api`
> 内容类型：`application/json`
> 认证方式：`Authorization: Bearer {token}`

---

## 1. 通用响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

| code | 含义 |
|------|------|
| 200 | 成功 |
| 400 | 参数错误 |
| 401 | 未认证 / Token 过期 |
| 500 | 服务器错误 |

## 2. 认证模块 `POST /auth`

### 2.1 注册 `POST /auth/register`

```
Request:  { "phone": "13800138000", "code": "000000", "nickname": "张三" }
Response: { "code": 200, "message": "success", "data": { "userId": 1, "token": "eyJ...", ... } }
```

### 2.2 登录 `POST /auth/login`

```
Request:  { "phone": "13800138000", "code": "000000" }
Response: { "code": 200, "data": { "userId": 1, "token": "eyJ...", "nickname": "张三", "role": "buyer" } }
```

## 3. 用户模块 `GET/PUT /user`

### 3.1 获取用户信息 `GET /user/profile`
### 3.2 更新用户信息 `PUT /user/profile`
### 3.3 切换角色 `PUT /user/role`

```
Request:  { "role": "seller" }
```

## 4. 商品模块 `/products`

### 4.1 商品列表 `GET /products?page=1&pageSize=10&category=蔬菜&keyword=白菜`
### 4.2 商品详情 `GET /products/{id}`
### 4.3 发布商品 `POST /products`（卖家）
### 4.4 更新商品 `PUT /products/{id}`（卖家）
### 4.5 删除商品 `DELETE /products/{id}`（卖家）

## 5. 后续模块（阶段 2-3 补充）

- `/orders` — 订单
- `/cart` — 购物车
- `/messages` — 消息
- `/articles` — 学堂文章
- `/posts` — 农友圈动态
- `/upload` — 文件上传
