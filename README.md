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
- **演示视频**：[Releases · v1.0.3-video](https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment/releases/tag/v1.0.3-video)（5 分 59 秒）
- **自动构建**：[Actions · Build APK](https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment/actions/workflows/build-apk.yml) —— 每次推送自动编译并跑单元测试
- **测试报告**：[`third phase/testing/`](third%20phase/testing) —— 单元测试 17/17、托管模拟器冒烟、真机 3 台、云平台尝试记录
- **用户测试与迭代**：[`third phase/feedback/`](third%20phase/feedback) —— 15 份问卷、5 条反馈→改动映射、3 人复测结果
- **团队分工**：[`third phase/团队分工.md`](third%20phase/%E5%9B%A2%E9%98%9F%E5%88%86%E5%B7%A5.md) —— 阶段分工与协作机制

## 项目文档 / Project documents

- **Software Design Document (English)**：[`docs/Software-Design-Document.pdf`](docs/Software-Design-Document.pdf) · [`.docx`](docs/Software-Design-Document.docx)
- **App Business Plan (English)**：[`first phase/Increment App Business Plan.md`](first%20phase/Increment%20App%20Business%20Plan.md)
- **Pitch Deck**：[`first phase/Web Pitch Deck/`](first%20phase/Web%20Pitch%20Deck)（EN / CN）
- **全部文档索引**：[`docs/README.md`](docs/README.md)

### 快速开始

```bash
git clone https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment.git
cd "2026-Autumn-Aberdeen-15-Increment/third phase/Increment"
./gradlew assembleDebug        # 产物：app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # 17 个单元测试（字幕解析、时间轴裁剪、句子识别）
```

环境要求：Android Studio（自带 JDK）或 JDK 17+，Android SDK Platform 37。

### 第三阶段的两处迭代（来自 15 位同学的反馈）

| 反馈 | 改动 | 复测 |
| --- | --- | --- |
| 首页不知道从哪开始（3.33/5） | 新增首次启动三步引导卡（`Onboarding.kt`） | 4.67/5 |
| 「首听」太长，5/15 人选为最卡 | 首听默认只练 60 秒，可切「听全片」 | 0/3 人觉得卡 |

详见 [`third phase/feedback/改进效果.md`](third%20phase/feedback/改进效果.md)。

## 链接 / Links

- 第一阶段网站：https://bg7ldb.top/increment-p1
- 第二阶段网站：https://bg7ldb.top/increment-p2
- 第三阶段安装包：[Releases](https://github.com/android-app-development-course/2026-Autumn-Aberdeen-15-Increment/releases)
