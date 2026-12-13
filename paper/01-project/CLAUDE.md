# home-plugin

Paper 伺服器插件。唯一功能：玩家輸入 `/home` 時傳送回自己的重生點，沒有重生點就回到主世界的出生點。

## 版本基準

之後的所有修改都以下列版本為準。要升級任一項時，先更新這張表與對應的設定檔，再改程式碼。

| 項目 | 版本 | 設定位置 |
| --- | --- | --- |
| Minecraft | 26.3 | `build.gradle.kts` 的 `runServer { minecraftVersion("26.3") }` |
| Paper API | `io.papermc.paper:paper-api:26.3.build.277-stable` | `build.gradle.kts` 的 `dependencies` |
| plugin.yml `api-version` | `'26.3'` | `src/main/resources/plugin.yml` |
| Java | 25（Gradle toolchain） | `build.gradle.kts` 的 `java.toolchain` |
| Gradle | 9.9.4（Gradle Wrapper） | `gradle/wrapper/gradle-wrapper.properties` |
| run-paper | `xyz.jpenilla.run-paper` 3.1.0 | `build.gradle.kts` 的 `plugins` |

Paper 從 26.1 起改用 `{版本}.build.{編號}-{通道}` 的版本格式，不再是 `1.21.x-R0.1-SNAPSHOT`。查 API 時要看 26.x 的文件，不要套用 1.21 以前的寫法。

## 官方文件

- Paper 專案設定：https://docs.papermc.io/paper/dev/project-setup/
- plugin.yml：https://docs.papermc.io/paper/dev/plugin-yml/
- Paper 開發文件首頁：https://docs.papermc.io/paper/dev/
- Paper API Javadoc：https://jd.papermc.io/paper/
- Paper 版本與建置清單（Fill API）：https://fill.papermc.io/v3/projects/paper
- run-paper：https://github.com/jpenilla/run-paper
- Gradle 9.9.4 使用手冊：https://docs.gradle.org/9.9.4/userguide/userguide.html
- Java 25 API：https://docs.oracle.com/en/java/javase/25/docs/api/

## 常用指令

- `./gradlew build`：編譯並產生 `build/libs/home-plugin-1.0.0.jar`
- `./gradlew runServer`：下載 Paper 26.3 並啟動測試伺服器，資料放在 `run/`。第一次啟動要把 `run/eula.txt` 改成 `eula=true` 再重跑。

## 程式結構

- `src/main/java/com/example/homeplugin/HomePlugin.java`：插件主類別，在 `onEnable` 用 `registerCommand` 註冊 Brigadier 的 `BasicCommand`。
- `src/main/resources/plugin.yml`：插件描述檔，`version` 由 Gradle 帶入。
