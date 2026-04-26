# 碾玉观音·命运的岔路 - 安卓游戏

## 项目说明

这是一个基于南宋话本《碾玉观音》改编的文字剧情互动游戏。

## 构建方法

### 方法 1：使用 Android Studio（推荐）

1. 下载并安装 Android Studio：https://developer.android.com/studio
2. 打开 Android Studio，选择 "Open an Existing Project"
3. 选择本目录（NephriteGuanYinGame）
4. 等待 Gradle 同步完成
5. 点击 Build → Build Bundle(s) / APK(s) → Build APK(s)
6. APK 文件将生成在 `app/build/outputs/apk/debug/` 目录

### 方法 2：使用命令行

```bash
# 确保已设置 ANDROID_HOME 环境变量
export ANDROID_HOME=/path/to/android/sdk

# 在 Linux/Mac 上
./gradlew assembleDebug

# 在 Windows 上
gradlew.bat assembleDebug
```

APK 文件位置：`app/build/outputs/apk/debug/app-debug.apk`

## 游戏玩法

1. 安装 APK 到安卓设备
2. 开始游戏，扮演碾玉匠崔宁
3. 在关键剧情点做出选择
4. 探索 9 种不同的结局

## 系统要求

- Android 7.0 (API 24) 及以上版本
- 屏幕方向：竖屏

## 项目结构

```
NephriteGuanYinGame/
├── app/
│   ├── src/main/
│   │   ├── java/com/monkeycode/nephriteguanin/
│   │   │   ├── MainActivity.kt      # 主界面
│   │   │   └── StoryData.kt         # 剧情数据
│   │   ├── res/                      # 资源文件
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── gradle.properties
```
