# gc-opencommand-plugin

[中文](README.md) | English

OpenCommand lets clients run commands on Grasscutter (Java 17) and AstaPS (Java 21) through the same plugin.

## Installation

**Local server**　[GcTools](https://github.com/jie65535/GrasscutterCommandGenerator) includes OpenCommand. Stop the server, select **Connect to a local server** in GcTools and choose the server folder. Follow the prompts, then restart the server.

**Manual installation**　Download the JAR from [GitHub](https://github.com/jie65535/gc-opencommand-plugin/releases/latest) or [Gitee](https://gitee.com/jie65535/gc-opencommand-plugin/releases). Stop the server and back up the existing plugin and configuration. Place the downloaded JAR in `plugins` and remove any older OpenCommand JARs. Restart and test the address in GcTools.

## Connecting

- **Player**　Sign in to the game. Enter the OpenCommand address and your UID in the client, request a code and enter the four digits sent in game.
- **Console**　GcTools can read the local token. For manual setup, use `consoleToken` from `plugins/opencommand-plugin/config.json`. Keep tokens, logs and backups private.

[Configuration, multiple servers and HTTP API](docs/API_en-US.md)

## Applications using this plug-in
- [GcTools](https://github.com/jie65535/GrasscutterCommandGenerator) —— Windows Client Tools
- [JGrasscutterCommand](https://github.com/jie65535/JGrasscutterCommand) —— [Mirai](https://github.com/mamoe/mirai) Plugin, run commands in QQ
- [Yunzai-GrasscutterCommand](https://github.com/Zyy-boop/Yunzai-GrasscutterCommand) —— Yunzai-bot plugin, execute commands in QQ

<details>
<summary>Build from source</summary>

1. Clone this repository, open its root directory and set `JAVA_HOME` to JDK 21.
2. Create `lib` and use the same JARs as [CI](.github/workflows/build.yml). Save [Grasscutter 1.7.0](https://github.com/Grasscutters/Grasscutter/releases/download/v1.7.0/grasscutter-1.7.0.jar) as `grasscutter-1.7.0.jar` and [AstaPS 7.3.201](https://github.com/MeChen618/AstaPS/releases/download/7.3.201/grasscutter.jar) as `grasscutter-7.3.201.jar`.
3. Run `gradlew.bat build` on Windows or `bash ./gradlew build` on Linux. Find the plugin JAR in `build/libs/`.

</details>
