#!/bin/bash

# Android APK Build Script for NephriteGuanYinGame
# 此脚本用于在无 Android Studio 的情况下构建 APK

set -e

echo "======================================"
echo "碾玉观音 - APK 构建脚本"
echo "======================================"

# 检查 Java
if ! command -v java &> /dev/null; then
    echo "错误：未找到 Java。请先安装 JDK 17 或更高版本。"
    echo "下载地址：https://adoptium.net/"
    exit 1
fi

echo "✓ Java 已安装：$(java -version 2>&1 | head -1)"

# 检查 Android SDK
if [ -z "$ANDROID_HOME" ]; then
    echo "错误：ANDROID_HOME 环境变量未设置。"
    echo "请设置 Android SDK 路径，例如："
    echo "  export ANDROID_HOME=~/Android/Sdk"
    echo "  export PATH=\$PATH:\$ANDROID_HOME/tools:\$ANDROID_HOME/platform-tools"
    exit 1
fi

echo "✓ Android SDK: $ANDROID_HOME"

# 创建本地属性文件
cat > local.properties << EOF
sdk.dir=$ANDROID_HOME
EOF

echo "✓ 已创建 local.properties"

# 检查 gradle wrapper
if [ ! -f "gradlew" ]; then
    echo "正在创建 Gradle Wrapper..."
    # 如果系统有 gradle，生成 wrapper
    if command -v gradle &> /dev/null; then
        gradle wrapper
    else
        echo "错误：未找到 Gradle。"
        echo "请手动下载 gradle-wrapper.jar 放到 gradle/wrapper/ 目录"
        exit 1
    fi
fi

# 构建 APK
echo ""
echo "开始构建 APK..."
echo ""

./gradlew clean assembleDebug --stacktrace

# 检查输出
if [ -f "app/build/outputs/apk/debug/app-debug.apk" ]; then
    echo ""
    echo "======================================"
    echo "✓ 构建成功！"
    echo "APK 位置：app/build/outputs/apk/debug/app-debug.apk"
    echo "======================================"
else
    echo ""
    echo "错误：APK 文件未生成"
    exit 1
fi
