# gc-opencommand-plugin

中文 | [English](README_en-US.md)

OpenCommand 让第三方客户端通过 HTTP 执行服务端命令。同一份插件支持 Grasscutter（Java 17）和 AstaPS（Java 21）。

## 服务端安装

**本机安装**　[GcTools](https://github.com/jie65535/GrasscutterCommandGenerator) 内置了 OpenCommand。停服后打开「连接服务器 → 连接本地服务器」，选择服务端目录，按提示安装后重启服务端。

**手动安装**　从 [GitHub](https://github.com/jie65535/gc-opencommand-plugin/releases/latest) 或 [Gitee](https://gitee.com/jie65535/gc-opencommand-plugin/releases) 下载 JAR。停服后备份原插件和配置，将新 JAR 放入 `plugins`，确保只保留一份 OpenCommand。重启后在 GcTools 中点击「检测地址」。

## 连接方式

- **玩家**　进入游戏，在客户端填写 OpenCommand 地址和 UID，发送验证码并输入游戏内收到的四位数字。
- **控制台**　GcTools 可直接读取本机令牌。手动连接时使用 `plugins/opencommand-plugin/config.json` 中的 `consoleToken`。请勿分享含令牌的配置、日志或备份。

[配置、多服务器与 HTTP API 参考](docs/API.md)

## 使用本插件的应用
- [GcTools](https://github.com/jie65535/GrasscutterCommandGenerator) —— Windows 客户端工具
- [JGrasscutterCommand](https://github.com/jie65535/JGrasscutterCommand) —— [Mirai](https://github.com/mamoe/mirai) 插件，在QQ里执行命令
- [Yunzai-GrasscutterCommand](https://github.com/Zyy-boop/Yunzai-GrasscutterCommand) —— Yunzai-bot插件，在QQ里执行命令

<details>
<summary>从源码构建</summary>

1. 克隆仓库并进入根目录，将 `JAVA_HOME` 指向 JDK 21。
2. 新建 `lib` 目录，放入与 [CI](.github/workflows/build.yml) 一致的 [Grasscutter 1.7.0](https://github.com/Grasscutters/Grasscutter/releases/download/v1.7.0/grasscutter-1.7.0.jar) 和 [AstaPS 7.3.201](https://github.com/MeChen618/AstaPS/releases/download/7.3.201/grasscutter.jar)，分别命名为 `grasscutter-1.7.0.jar` 和 `grasscutter-7.3.201.jar`。
3. 在 Windows 执行 `gradlew.bat build`，在 Linux 执行 `bash ./gradlew build`。构建完成后可在 `build/libs/` 找到插件 JAR。

</details>
