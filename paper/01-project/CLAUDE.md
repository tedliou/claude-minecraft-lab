# home-plugin

Paper 伺服器插件。玩家輸入 `/home` 時傳送回自己的重生點（床或重生錨）；沒有有效的重生點就回到主世界出生點。

## 版本基準

之後的修改一律以下列版本為準。要升級版本時，先改這張表，再改 `build.gradle.kts` 與 `plugin.yml`。

| 項目 | 版本 | 設定位置 |
| --- | --- | --- |
| Minecraft | 26.4 | `build.gradle.kts` 的 `tasks.runServer { minecraftVersion("26.4") }` |
| Paper API | `io.papermc.paper:paper-api:26.4.build.65-alpha`（固定版本） | `build.gradle.kts` 的 `dependencies` |
| plugin.yml `api-version` | `'26.4'` | `src/main/resources/plugin.yml` |
| Java | 25（Gradle toolchain） | `build.gradle.kts` 的 `java.toolchain` |
| Gradle | 9.9.4（Gradle Wrapper） | `gradle/wrapper/gradle-wrapper.properties` |
| run-paper | 3.1.0（需要 Gradle 9.7 以上） | `build.gradle.kts` 的 `plugins` |

注意：2026-12-13 建立專案時，Paper 26.4 只有 ALPHA 頻道的建置，還沒有 stable。目前固定在 2026-12-12 發佈的 alpha 建置 65。要升級時到 Fill API 或 Maven 的 `maven-metadata.xml` 查最新建置號，再改這張表與 `build.gradle.kts`。

## 官方文件

- Paper 專案設定：https://docs.papermc.io/paper/dev/project-setup/
- plugin.yml：https://docs.papermc.io/paper/dev/plugin-yml/
- 指令（Brigadier / BasicCommand）：https://docs.papermc.io/paper/dev/command-api/basics/introduction/
- Paper 開發文件首頁：https://docs.papermc.io/paper/dev/
- Paper 版本與建置列表（Fill API）：https://fill.papermc.io/v3/projects/paper
- run-paper（run-task）：https://github.com/jpenilla/run-task
- Gradle 文件：https://docs.gradle.org/9.9.4/userguide/userguide.html
- Java 25 API：https://docs.oracle.com/en/java/javase/25/docs/api/

## 常用指令

- 編譯：`gradlew build`，產物在 `build/libs/home-plugin-1.0.0.jar`
- 啟動測試伺服器：`gradlew runServer`，伺服器檔案放在 `run/`。第一次啟動要在 `run/eula.txt` 把 `eula` 改成 `true`。

## 程式結構

- `HomePlugin`：插件進入點，在 `LifecycleEvents.COMMANDS` 註冊 `/home`。
- `HomeCommand`：`BasicCommand` 實作。用 `Player#getRespawnLocation()` 取重生點，取不到就用 `Bukkit.getWorlds().getFirst().getSpawnLocation()`，再以 `teleportAsync` 傳送。
