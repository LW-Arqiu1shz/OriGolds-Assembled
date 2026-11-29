# 金源工艺 · 合 · OriGolds-Assembled

> 本分支 / This branch: **26.1.2NeoForge**

[中文](#中文) · [English](#english)

> Author / 作者：**Arqiu-owo** · Code: `LGPL-3.0-only` · Assets: `CC-BY-NC-SA-4.0` — see [LICENSE.md](LICENSE.md)

---

## 中文

金源工艺、古金极锻、工业时代三合一，装这一个就够了。

### 功能

- 用 NeoForge 的 jar-in-jar 内嵌金源工艺系列的三个模组，一个 jar 装好全套，不用再分别找前置和附属：
  - [金源工艺](https://github.com/LW-Arqiu1shz/OriGolds)（OriGolds）
  - [金源工艺：古金极锻](https://github.com/LW-Arqiu1shz/OriGolds-Ancient-Reforge)（OriGolds: Ancient Reforge）
  - [金源工艺：工业时代](https://github.com/LW-Arqiu1shz/OriGolds-Industrialized-Age)（OriGolds: Industrialized Age）
- 1.0.0 内嵌的版本：金源工艺 1.1.4、古金极锻 1.3.2、工业时代 1.1.2。
- 本模组自己没有玩法内容，只有模组列表里的中英双语名称、简介和搜索（中文名和英文名都能搜到）。

装了本模组就**不要再单独安装**这三个模组。三个模组都添加了新物品，**客户端和服务端都需要安装**。

### 支持的版本

| 分支 | Minecraft | 加载器 |
|---|---|---|
| [`1.21.1NeoForge`](../../tree/1.21.1NeoForge) | 1.21.1 | NeoForge 21.1.244+ |
| [`26.1.2NeoForge`](../../tree/26.1.2NeoForge) | 26.1.2 | NeoForge 26.1.2.103+ |
| [`26.3NeoForge`](../../tree/26.3NeoForge) | 26.3 | NeoForge 26.3.0.51-beta+ |

每个版本是仓库里的一个**分支**（`1.21.1NeoForge` 是默认分支），分支根目录就是 Gradle 工程。
[CHANGELOG.md](CHANGELOG.md) 里有更新记录。

### 自己编译

需要 **Gradle 9.7+**（仓库里没有附带 Gradle Wrapper），以及 **JDK 21**（1.21.1）或 **JDK 25**（26.1.2 / 26.3）。

要内嵌的三个 jar 不在仓库里。编译前先把同一 Minecraft 版本的金源工艺、古金极锻、工业时代 jar 各一个放进 `bundled/`
（从上面三个仓库的 Release 下载，或者自己编译），详见 [bundled/README.md](bundled/README.md)。然后在根目录运行：

```
gradle build
```

jar 会生成在 `build/libs/` 里。

---

## English

OriGolds, Ancient Reforge and Industrialized Age in one jar.

### Features

- Bundles the three OriGolds series mods with NeoForge jar-in-jar, so one jar installs the whole set and you no longer need to track down the base mod and add-ons:
  - [OriGolds](https://github.com/LW-Arqiu1shz/OriGolds)
  - [OriGolds: Ancient Reforge](https://github.com/LW-Arqiu1shz/OriGolds-Ancient-Reforge)
  - [OriGolds: Industrialized Age](https://github.com/LW-Arqiu1shz/OriGolds-Industrialized-Age)
- Bundled in 1.0.0: OriGolds 1.1.4, Ancient Reforge 1.3.2 and Industrialized Age 1.1.2.
- This mod has no gameplay of its own; it only adds a bilingual (Chinese/English) name, description and search in the mod list.

With this mod installed, **don't install** the three mods separately. They add new items, so it **must be installed on both the client and the server**.

### Supported versions

| Branch | Minecraft | Loader |
|---|---|---|
| [`1.21.1NeoForge`](../../tree/1.21.1NeoForge) | 1.21.1 | NeoForge 21.1.244+ |
| [`26.1.2NeoForge`](../../tree/26.1.2NeoForge) | 26.1.2 | NeoForge 26.1.2.103+ |
| [`26.3NeoForge`](../../tree/26.3NeoForge) | 26.3 | NeoForge 26.3.0.51-beta+ |

Each version lives on its own **branch** (`1.21.1NeoForge` is the default branch); the branch root is the Gradle project.
See [CHANGELOG.md](CHANGELOG.md) for the changelog.

### Building

Requires **Gradle 9.7+** (no Gradle Wrapper is included) and **JDK 21** (1.21.1) or **JDK 25** (26.1.2 / 26.3).

The three bundled jars are not in the repository. Before building, put one OriGolds, one Ancient Reforge and one
Industrialized Age jar for the same Minecraft version into `bundled/` (download them from the releases of the three
repositories above, or build them yourself); see [bundled/README.md](bundled/README.md). Then run, in the repository root:

```
gradle build
```

The jar is written to `build/libs/`.

---

## 贡献者 / Contributors

- **Arqiu-owo** — 设计、美术、文案、调试 / Design, art, writing and testing
- **Claude**（Anthropic）— 程序、项目管理 / Programming and project management
- **DeepSeek** — 程序、项目管理 / Programming and project management

## License / 许可证

- Code / 代码：[GNU LGPL v3.0](COPYING.LESSER)（with [GPL v3.0](COPYING)）
- Assets (images) / 素材（图片）：[CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/)

Details / 详情：[LICENSE.md](LICENSE.md)
