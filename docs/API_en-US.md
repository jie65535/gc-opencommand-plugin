# OpenCommand reference

[Back to README](../README_en-US.md) · [中文](API.md)

## Authentication

1. Call `ping` to check the plugin version in `data`. The optional `serverFamily` and `gameVersion` fields identify the server.
2. Call `sendCode` for an online player and keep the returned `token`.
3. Send the token and the four-digit code to `verify`. Use the verified token for `command`.

For console access, use `consoleToken` from the plugin configuration. The plugin generates a token if the field is empty. Restart after editing the configuration.

## Commands

Command replies include only synchronous feedback from the current invocation. Check asynchronous actions in game before retrying.

Separate commands with `|` or a newline.

```shell
/a 1 | /a 2
/a 3
```

## Multi server
### Master server (Dispatch)
1. Open `config.json` in the `opencommand-plugin` directory
2. Modify the `socketPort` value to an unused port
3. Set `socketToken` multi server communication key. It is recommended to use a long random string of at least 32 characters.
4. Restart the server to make the configuration effective

### Sub server (Game)
1. Open `config.json` in the `opencommand-plugin` directory
2. Modify the `socketHost` and `socketPort` values to the address and port of the primary server
3. Set the same value of `socketToken` and the primary server
4. Set the `socketDisplayName` value to your server name in the [server list](#get-multi-server-list).
5. Restart the server to make the configuration effective

---

## `config.json`

```json5
{
   // console connection token (automatically generated when empty is detected)
  "consoleToken": "",
   // Verification code expiration time (seconds)
  "codeExpirationTime_S": 60,
   // Temporary token expiration time (seconds)
  "tempTokenExpirationTime_S": 300,
  // Authorization token last used expiration time (hours)
  "tokenLastUseExpirationTime_H": 48,
   // Multi-server communication port
   "socketPort": 5746,
   // Multi-server communication key
   "socketToken": "",
   // Multi-server Dispatch server address
   "socketHost": "127.0.0.1",
   // multi-server display name
   "socketDisplayName": ""
}
```

## API `/opencommand/api`

Example

```
https://127.0.0.1/opencommand/api
```

## Request

```java
public final class JsonRequest {
    public String token = "";
    public String action = "";
    public String server = "";
    public Object data = null;
}
```

## Response

```java
public final class JsonResponse {
    public int retcode = 200;
    public String message = "Success";
    public Object data;
    public String serverFamily;
    public String gameVersion;
}
```

### Actions

#### `Test connection`

##### Request

| Request | Request data | type     |
|---------|--------------|----------|
| action  | `ping`       | `String` |

##### Response

| Field | Example | Type |
|---|---|---|
| retcode | `200` | Int |
| message | `Success` | String |
| data | `1.8.0` | String |
| serverFamily | `AstaPS` | String, optional |
| gameVersion | `7.3.0` | String, optional |

#### `Get online players`

##### Request

| Request | Request data | type     |
|---------|--------------|----------|
| action  | `online`     | `String` |

##### Response

| Response | Response data                   | type         |
|----------|---------------------------------|--------------|
| retcode  | `200`                           | `String`     |
| message  | `Success`                       | `String`     |
| data     | `{"count": 0, playerList": []}` | `JsonObject` |

#### `Send code`

##### Request

| Request | Request data | type     |
|---------|--------------|----------|
| action  | `sendCode`   | `String` |
| data    | `uid`        | `Int`    |

##### Response

| Response | Response data | type     |
|----------|---------------|----------|
| retcode  | `200`         | `String` |
| message  | `Success`     | `String` |
| data     | `token`       | `String` |

#### `Verify code`

##### Request

| Request | Request data | type     |
|---------|--------------|----------|
| action  | `verify`     | `String` |
| token   | `token`      | `String` |
| data    | `code`       | `Int`    |

##### Response

Success

| Response | Response data | type     |
|----------|---------------|----------|
| retcode  | `200`         | `String` |
| message  | `Success`     | `String` |
| data     | `null`        | `null`   |

Failed

| Response | Response data         | type     |
|----------|-----------------------|----------|
| retcode  | `400`                 | `String` |
| message  | `Verification failed` | `String` |
| data     | `null`                | `null`   |

#### `Run command`

##### Request

| Request | Request data | type     |
|---------|--------------|----------|
| action  | `command`    | `String` |
| token   | `token`      | `String` |
| data    | `command`    | `String` |

##### Response

Success

| Response | Response data    | type     |
|----------|------------------|----------|
| retcode  | `200`            | `String` |
| message  | `Success`        | `String` |
| data     | `Command return` | `String` |

### Run console command

#### `Get run mode`

##### Request

| Request | Request data | Type     |
|---------|--------------|----------|
| action  | `runmode`    | `String` |
| token   | `token`      | `String` |

##### Response

Success

| Request | Response data                          | Type     |
|---------|----------------------------------------|----------|
| retcode | `200`                                  | `Int`    |
| message | `Success`                              | `String` |
| data    | `1 (Multi server) / 0 (Single server)` | `Int`    |

#### `Get multi server list`

##### Request

| Request | Request data | Type     |
|---------|--------------|----------|
| action  | `server`     | `String` |
| token   | `token`      | `String` |

##### Response

Success

| Request | Response data | Type         |
|---------|---------------|--------------|
| retcode | `200`         | `Int`        |
| message | `Success`     | `String`     |
| data    | `{}`          | `JsonObject` |

```json5
{
  "retcode": 200,
  "message": "success",
  "data": {
    // Server UUID
    "13d82d0d-c7d9-47dd-830c-76588006ef6e": "2.8.0 Server",
    "e6b83224-a761-4023-be57-e054c5bb823a": "2.8.0 Dev server"
  }
}
```

#### `Run command`

##### Request

> If it is a single server, there is no need to fill in server UUID.

| Request | Request data | Type     |
|---------|--------------|----------|
| action  | `command`    | `String` |
| token   | `token`      | `String` |
| server  | `UUID`       | `String` |
| data    | `command`    | `String` |

##### Response

Success

| Request | Response data    | Type     |
|---------|------------------|----------|
| retcode | `200`            | `Int`    |
| message | `Success`        | `String` |
| data    | `Command return` | `String` |
