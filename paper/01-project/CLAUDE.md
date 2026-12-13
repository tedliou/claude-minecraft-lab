# home-plugin

Paper 伺服器插件。玩家輸入 `/home` 時傳送回自己的重生點，沒有重生點就回到所在世界的出生點。

## 版本基準

之後的修改一律以下列版本為準。要升級版本時，先更新這份表格，再改 `build.gradle.kts` 與 `plugin.yml`。

| 項目 | 版本 | 設定位置 |
| --- | --- | --- |
| Minecraft | 26.4 | `build.gradle.kts` 的 `tasks.runServer { minecraftVersion("26.4") }` |
| Paper API | `io.papermc.paper:paper-api:26.4.build.65-alpha` | `build.gradle.kts` 的 `dependencies` |
| plugin.yml `api-version` | `'26.4'` | `src/main/resources/plugin.yml` |
| Java | 25（Gradle toolchain） | `build.gradle.kts` 的 `java.toolchain` |
| Gradle | 9.9.4（Gradle Wrapper） | `gradle/wrapper/gradle-wrapper.properties` |
| run-paper | `xyz.jpenilla.run-paper` 3.1.0 | `build.gradle.kts` 的 `plugins` |

- Paper API 版本固定寫死，不要改成 `26.4.build.+` 這類會自動更新的寫法。
- 建立專案時（2026-12-13），26.4 只有 alpha 通道的建置，所以版本帶 `-alpha`。有 stable 建置後再評估是否升級。

## 常用指令

- 編譯：`gradlew build`，產物在 `build/libs/`
- 啟動測試伺服器：`gradlew runServer`，伺服器檔案在 `run/`。第一次啟動後要把 `run/eula.txt` 改成 `eula=true`。

## 官方文件

- Paper 專案設定：https://docs.papermc.io/paper/dev/project-setup/
- plugin.yml：https://docs.papermc.io/paper/dev/plugin-yml/
- Paper 開發文件首頁：https://docs.papermc.io/paper/dev/
- Paper API Javadoc：https://jd.papermc.io/paper/
- run-paper（run-task）：https://github.com/jpenilla/run-task
- Gradle 文件：https://docs.gradle.org/9.9.4/userguide/userguide.html
- Java 25 API：https://docs.oracle.com/en/java/javase/25/docs/api/
