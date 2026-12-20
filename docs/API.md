# OpenCommand 接口参考

[返回 README](../README.md) · [English](API_en-US.md)

## 身份验证

1. 调用 `ping`，从 `data` 读取插件版本。可选字段 `serverFamily` 和 `gameVersion` 用于识别服务端。
2. 为在线玩家调用 `sendCode`，保存返回的 `token`。
3. 将令牌和四位验证码提交给 `verify`。验证成功后，用该令牌调用 `command`。

控制台连接使用插件配置中的 `consoleToken`。该字段为空时，插件会自动生成令牌。手动修改配置后请重启服务端。

## 命令执行

命令接口只收集本次调用的同步反馈。异步操作可能已生效，请在游戏内确认后再决定是否重试。

多条命令可以用 `|` 或换行分隔。

```shell
/a 1 | /a 2
/a 3
```

## 多服务器
### 主服务器 (Dispatch)
1. 在 `opencommand-plugin` 目录下打开 `config.json`
2. 修改 `socketPort` 值为一个未被使用的端口
3. 设置 `socketToken` 多服务器通信密钥，建议使用至少32字符的长随机字符串。
4. 重新启动服务端即可生效配置

### 子服务器 (Game)
1. 在 `opencommand-plugin` 目录下打开 `config.json`
2. 修改 `socketHost` 和 `socketPort` 值为主服务器的地址和端口
3. 设置 `socketToken` 和主服务器相同的值
4. 设置 `socketDisplayName` 值为你的服务器名称，用于[多服务器列表](#获取多服务器列表)。
5. 重新启动服务端即可生效配置

---

## `config.json`

```json5
{
  // 控制台连接令牌（检测到空时会自动生成）
  "consoleToken": "",
  // 验证码过期时间（秒）
  "codeExpirationTime_S": 60,
  // 临时令牌过期时间（秒）
  "tempTokenExpirationTime_S": 300,
  // 授权令牌最后使用过期时间（小时）
  "tokenLastUseExpirationTime_H": 48,
  // 多服务器通信端口
  "socketPort": 5746,
  // 多服务器通信密钥
  "socketToken": "",
  // 多服务器Dispatch服务器地址
  "socketHost": "127.0.0.1",
  // 多服务器显示名称
  "socketDisplayName": ""
}
```

## API `/opencommand/api`

示例

```
https://127.0.0.1/opencommand/api
```

### Request 请求

```java
public final class JsonRequest {
    public String token = "";
    public String action = "";
    public String server = "";
    public Object data = null;
}
```

### Response 响应

```java
public final class JsonResponse {
    public int retcode = 200;
    public String message = "Success";
    public Object data;
    public String serverFamily;
    public String gameVersion;
}
```

### Actions 动作

#### `测试连接`

##### Request

| 请求参数   | 请求数据   | 类型       |
|--------|--------|----------|
| action | `ping` | `String` |

##### Response

| 返回参数 | 示例 | 类型 |
|---|---|---|
| retcode | `200` | Int |
| message | `Success` | String |
| data | `1.8.0` | String |
| serverFamily | `AstaPS` | String，可选 |
| gameVersion | `7.3.0` | String，可选 |

#### `获取在线玩家`

##### Request

| 请求参数   | 请求数据     | 类型       |
|--------|----------|----------|
| action | `online` | `String` |

##### Response

| 返回参数    | 返回数据                            | 类型           |
|---------|---------------------------------|--------------|
| retcode | `200`                           | `Int`        |
| message | `Success`                       | `String`     |
| data    | `{"count": 0, playerList": []}` | `JsonObject` |

#### `发送验证码`

##### Request

| 请求参数   | 请求数据       | 类型       |
|--------|------------|----------|
| action | `sendCode` | `String` |
| data   | `uid`      | `Int`    |

##### Response

| 返回参数    | 返回数据      | 类型       |
|---------|-----------|----------|
| retcode | `200`     | `Int`    |
| message | `Success` | `String` |
| data    | `token`   | `String` |

#### `验证验证码`

##### Request

| 请求参数   | 请求数据     | 类型       |
|--------|----------|----------|
| action | `verify` | `String` |
| token  | `token`  | `String` |
| data   | `code`   | `Int`    |

##### Response

成功

| 返回参数    | 返回数据      | 类型       |
|---------|-----------|----------|
| retcode | `200`     | `Int`    |
| message | `Success` | `String` |
| data    | `null`    | `null`   |

失败

| 返回参数    | 返回数据                  | 类型       |
|---------|-----------------------|----------|
| retcode | `400`                 | `Int`    |
| message | `Verification failed` | `String` |
| data    | `null`                | `null`   |

#### `执行命令`

##### Request

| 请求参数   | 请求数据      | 类型       |
|--------|-----------|----------|
| action | `command` | `String` |
| token  | `token`   | `String` |
| data   | `command` | `String` |

##### Response

成功

| 返回参数    | 返回数据             | 类型       |
|---------|------------------|----------|
| retcode | `200`            | `Int`    |
| message | `Success`        | `String` |
| data    | `Command return` | `String` |

### 执行控制台命令

#### `获取运行模式`

##### Request

| 请求参数   | 请求数据      | 类型       |
|--------|-----------|----------|
| action | `runmode` | `String` |
| token  | `token`   | `String` |

##### Response

成功

| 返回参数    | 返回数据                  | 类型       |
|---------|-----------------------|----------|
| retcode | `200`                 | `Int`    |
| message | `Success`             | `String` |
| data    | `1 (多服务器) / 0 (单服务器)` | `Int`    |

#### `获取多服务器列表`

##### Request

| 请求参数   | 请求数据     | 类型       |
|--------|----------|----------|
| action | `server` | `String` |
| token  | `token`  | `String` |

##### Response

成功

| 返回参数    | 返回数据      | 类型           |
|---------|-----------|--------------|
| retcode | `200`     | `Int`        |
| message | `Success` | `String`     |
| data    | `{}`      | `JsonObject` |

```json5
{
  "retcode": 200,
  "message": "success",
  "data": {
    // 服务器 UUID
    "13d82d0d-c7d9-47dd-830c-76588006ef6e": "2.8.0 服务器",
    "e6b83224-a761-4023-be57-e054c5bb823a": "2.8.0 开发服务器"
  }
}
```

#### `执行命令`

##### Request

> 如果为单服务器则无需填写服务器 UUID

| 请求参数   | 请求数据      | 类型       |
|--------|-----------|----------|
| action | `command` | `String` |
| token  | `token`   | `String` |
| server | `UUID`    | `String` |
| data   | `command` | `String` |

##### Response

成功

| 返回参数    | 返回数据             | 类型       |
|---------|------------------|----------|
| retcode | `200`            | `Int`    |
| message | `Success`        | `String` |
| data    | `Command return` | `String` |
