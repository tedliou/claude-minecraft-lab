# paper/01-project：建立 Paper 插件專案

對應文章：〈Claude & Minecraft Paper 插件專案建立〉（發佈後補上網址）。

在 Claude 桌面版的 Code 分頁選擇 `C:\MinecraftDev` 資料夾，依序送出下面兩段提示詞。Claude 產生的專案就是 `paper/01-project/`。

## 第一段：建立專案

```text
我想用 Paper 開發 Minecraft 26.4 的伺服器插件。請在這個資料夾建立一個名為 home-plugin 的 Paper 插件專案：

1. 依照 PaperMC 官方文件 https://docs.papermc.io/paper/dev/project-setup/ 建立 Gradle 專案，使用 Java 25。
2. 加入 run-paper，讓我能用 gradlew runServer 啟動 Minecraft 26.4 的測試伺服器。
3. 插件只做一件事：玩家輸入 /home 時，傳送回自己的重生點；沒有重生點就回到世界的出生點。
4. 在專案根目錄寫一份 CLAUDE.md，記下 Minecraft、Paper API、Java 與 Gradle 的版本和官方文件網址，之後的修改都以這些版本為準。
5. 完成後執行 gradlew build 確認能編譯，再初始化 Git 並做第一次 commit。
```

## 第二段：固定 Paper API 的版本

Paper 26.4 目前只有 alpha 建置。第一段做完時，Claude 可能把 Paper API 寫成 `26.4.build.+`，這段請它固定成一個建置版本。

```text
paper-api 現在寫成 26.4.build.+，每次建置可能抓到不同的版本。請把它固定成目前最新的 26.4 建置版本，並同步更新 CLAUDE.md。改完執行 gradlew build 確認能編譯，再 commit。
```

