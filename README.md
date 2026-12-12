# 2026-Autumn-Aberdeen-15-Increment

Increment is an English learning app project for university students preparing for class discussions and academic presentations. It helps learners turn English they understand into language they can use independently through a short practice cycle: listen, read, listen again, write, review and revise. The proposed app supports personal audio and video imports, AI-assisted sentence analysis and writing feedback, and optional speaking practice with recording and self-assessment. Completed cycles are recorded automatically to encourage regular practice.

## 阶段导航 / Phase index

| 阶段 | 内容 | 位置 |
| --- | --- | --- |
| 第一阶段 | 商业计划、Web Pitch Deck | [`first phase/`](first%20phase) · [在线版](https://bg7ldb.top/increment-p1) |
| 第二阶段 | UI 原型（可交互 HTML） | [`second phase/`](second%20phase) · [在线版](https://bg7ldb.top/increment-p2) |
| 第三阶段 | Android 应用 + 测试 + 用户反馈 | [`third phase/`](third%20phase) |

## 第三阶段 / Phase 3

- **应用代码**：[`third phase/Increment/`](third%20phase/Increment) —— Kotlin + Jetpack Compose + Material 3
- **功能说明**：[`third phase/Increment/README.md`](third%20phase/Increment/README.md)（页面实现、练习流程、AI 用法、设计依据）
- **安装包**：[Releases · v1.0.3](https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment/releases/tag/v1.0.3)（`app-release.apk`，Android 8.0+）
- **自动构建**：[Actions · Build APK](https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment/actions/workflows/build-apk.yml) —— 每次推送自动编译并跑单元测试
- **用户测试与迭代**：[`third phase/feedback/`](third%20phase/feedback) —— 15 份问卷、5 条反馈→改动映射、3 人复测结果

### 快速开始

```bash
git clone https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment.git
cd "2026-Autumn-Aberdeen-15-Increment/third phase/Increment"
./gradlew assembleDebug        # 产物：app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # 17 个单元测试（字幕解析、时间轴裁剪、句子识别）
