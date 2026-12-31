# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [**简体中文**](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

Galaxy Shutter Mute 是 [OneUI Mods](https://github.com/OneUI-Mods) 推出的应用，用于在 Samsung Galaxy 设备上开启或关闭相机快门音。它并非 Samsung 官方应用。

## 运行环境

- Samsung Galaxy 设备（仅限 `arm64-v8a`）
- Android 7.0 及以上（`minSdk 24`，`targetSdk 35`）
- Shizuku 13 及以上

Android 5 和 6 设备可继续使用 **v1.1.3**。能否更改快门音设置取决于设备型号、地区以及相机应用版本。

## 安装与使用方法

自 v1.2 起，本应用可通过标准 Android 安装器直接安装。授予 Shizuku 权限后，即可通过 Shizuku 修改快门音设置。

1. 从 [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager)、[Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) 或 [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases) 获取并安装已签名的正式版 APK。
2. 启动 Shizuku 13 或更高版本。
3. 打开 Galaxy Shutter Mute，点击**允许访问**并在 Shizuku 弹窗中批准授权。
4. 将**快门音**开关设为**关闭（OFF）**即可静音；设为**开启（ON）**可恢复声音。

如果更改未立即生效，请重新打开相机应用。

## 主要功能与改进

- **权限引导与快门音状态显示** — 两个页面均采用统一的 Material 3 设计，并适配 Android 15 及以上的 Edge-to-Edge 全屏安全边距。如果系统拒绝修改，界面会显示错误提示。
- **Material You（动态取色）** — 在支持动态取色的 Android 12 及以上设备上开启开关，即可让应用配色跟随壁纸变化；关闭或不支持时使用标准蓝色主题。
- **全屏开源许可界面** — 在同一页面集中展示应用本身及包含 Shizuku API 在内的所有依赖库许可，支持搜索、查看与复制全文，并适配大号字体。
- **精简正式版 APK 体积** — 启用了 R8 代码压缩与资源压缩，仅包含 `arm64-v8a` ABI 以及所支持的 10 种语言资源。

## 支持语言

本应用支持以下全部 10 种语言：

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

在 Android 13 及以上设备上，可通过系统**设置 → 应用 → 应用语言**为本应用单独指定语言（支持 `android:localeConfig`）。

## 问题反馈、开发与许可协议

请在 [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) 反馈问题，并附上设备型号以及 Android、Galaxy Shutter Mute 和相机应用的版本与复现步骤。

- [开发者指南（日语）](development.md)
- [构建环境](build-environment.md)
- [应用本体 MIT 许可协议](../LICENSE)

## 支持开发

如果这个项目对你有帮助，欢迎通过 [GitHub Sponsors](https://github.com/sponsors/ryuya0124) 支持我的开发工作。

[![支持开发](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
