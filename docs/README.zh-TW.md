# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [**繁體中文**](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

Galaxy Shutter Mute 是 [OneUI Mods](https://github.com/OneUI-Mods) 推出的應用程式，可開啟或關閉 Samsung Galaxy 裝置的相機快門聲。並非 Samsung 官方應用程式。

## 系統需求

- Samsung Galaxy 裝置（僅支援 `arm64-v8a`）
- Android 7.0 以上（`minSdk 24`，`targetSdk 35`）
- Shizuku 13 以上

Android 5 與 6 裝置仍可使用 **v1.1.3**。能否變更快門聲設定取決於裝置型號、地區與相機應用程式版本。

## 安裝與使用方式

自 v1.2 起可透過一般 Android 安裝程式安裝。授權 Shizuku 後，應用程式便能透過 Shizuku 變更設定。

1. 從 [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager)、[Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) 或 [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases) 下載並安裝已簽署的正式版 APK。
2. 啟動 Shizuku 13 或以上版本。
3. 開啟 Galaxy Shutter Mute，點擊**允許存取**並在 Shizuku 確認畫面中核准。
4. 將**快門聲**開關切至**關閉（OFF）**即可靜音；切至**開啟（ON）**可恢復聲音。

若變更未生效，請重新開啟相機應用程式。

## 主要功能與改進

- **權限引導與快門聲狀態顯示** — 兩個畫面均統一為 Material 3 介面，並支援 Android 15 以上的 Edge-to-Edge 安全邊距配置。若裝置拒絕變更，畫面會顯示錯誤訊息。
- **Material You（動態色彩）** — 在 Android 12 以上支援裝置中開啟開關，即可讓應用程式配色配合桌布調整；關閉或不支援時使用標準藍色主題。
- **全螢幕授權條款檢視器** — 於單一畫面整理應用程式本體與包含 Shizuku API 在內的相依函式庫授權，支援搜尋、檢視及複製全文，亦相容大字體設定。
- **精簡正式版 APK** — 啟用 R8 程式碼與資源縮減，僅收錄 `arm64-v8a` ABI 以及支援的 10 種語言資源。

## 支援語言

支援以下全部 10 種語言：

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

在 Android 13 以上裝置中，可透過系統**設定 → 應用程式 → 應用程式語言**單獨指定顯示語言（支援 `android:localeConfig`）。

## 問題回報、開發與授權

問題請回報至 [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues)，並附上裝置型號、Android、Galaxy Shutter Mute 與相機應用程式版本及重現步驟。

- [開發者指南（日文）](development.md)
- [建置環境](build-environment.md)
- [應用程式本體 MIT 授權條款](../LICENSE)

## 支持開發

如果這個專案對你有幫助，歡迎透過 [GitHub Sponsors](https://github.com/sponsors/ryuya0124) 支持我的開發工作。

[![支持開發](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
