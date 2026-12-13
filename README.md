# claude-minecraft-lab

The example projects for the Claude & Minecraft article series on [vervecode.dev](https://vervecode.dev/). Each folder is a complete project for one article, built by Claude Code from the prompt in `prompts/`.

vervecode.dev〈Claude & Minecraft〉系列文章的範例專案。每個資料夾是一篇文章的完整專案，由 Claude Code 依照 `prompts/` 裡的提示詞產生。

| Folder | Article | Minecraft | Verified |
| --- | --- | --- | --- |
| `paper/01-project` | Paper plugin project setup / 插件專案建立 | 26.3 | 2026-12-13 |

See [VERSIONS.md](VERSIONS.md) for the exact versions. GitHub Actions builds every folder on each push, so a folder that stops compiling marks an article that needs an update.

## Build

```powershell
cd paper/01-project
.\gradlew.bat build
.\gradlew.bat runServer
```

The first `runServer` stops at the EULA. Change `run/eula.txt` to `eula=true` and run it again.

## License

MIT
