# bundled/

编译前在这里放三个 jar（同一 Minecraft 版本、NeoForge），构建时会原样内嵌进本模组（jar-in-jar）：

- 金源工艺 OriGolds：`origolds-<版本>+<MC版本>NeoForge.jar`
- 金源工艺：古金极锻 OriGolds: Ancient Reforge：`origolds_ar-<版本>+<MC版本>NeoForge.jar`
- 金源工艺：工业时代 OriGolds: Industrialized Age：`origolds_ia-<版本>+<MC版本>NeoForge.jar`

必须正好是这三个模组各一个，否则构建会报错。`META-INF/jarjar/metadata.json` 会按 jar 里的 `neoforge.mods.toml` 自动生成。
jar 不入库（见 `.gitignore`），可以从
[OriGolds](https://github.com/LW-Arqiu1shz/OriGolds/releases)、
[OriGolds-Ancient-Reforge](https://github.com/LW-Arqiu1shz/OriGolds-Ancient-Reforge/releases)、
[OriGolds-Industrialized-Age](https://github.com/LW-Arqiu1shz/OriGolds-Industrialized-Age/releases) 的 Release 下载。

---

Before building, put three jars here (same Minecraft version, NeoForge); they are embedded as-is (jar-in-jar):
one each of OriGolds (`origolds-*`), Ancient Reforge (`origolds_ar-*`) and Industrialized Age (`origolds_ia-*`).
Exactly one of each is required, or the build fails. `META-INF/jarjar/metadata.json` is generated from each jar's
`neoforge.mods.toml`. The jars are not committed; download them from the releases of the three repositories linked above.
