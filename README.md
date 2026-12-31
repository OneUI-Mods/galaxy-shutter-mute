# Galaxy Shutter Mute

<img src="design/launcher.svg" width="96" alt="App icon">

[**日本語**](README.md) · [English](README.en.md) · [한국어](docs/README.ko.md) · [简体中文](docs/README.zh-CN.md) · [繁體中文](docs/README.zh-TW.md) · [Русский](docs/README.ru.md) · [Português (Brasil)](docs/README.pt-BR.md) · [Bahasa Indonesia](docs/README.id.md) · [Türkçe](docs/README.tr.md) · [Español](docs/README.es.md)

Samsung Galaxy のカメラのシャッター音をオン・オフできる [OneUI Mods](https://github.com/OneUI-Mods) のアプリです。Samsung の公式アプリではありません。

## 対応環境

- Samsung Galaxy（`arm64-v8a` 専用）
- Android 7.0 以降（`minSdk 24`、`targetSdk 35`）
- Shizuku 13 以降

Android 5・6 では引き続き **v1.1.3** を利用できます。シャッター音の設定を変更できるかどうかは、端末・地域・カメラアプリのバージョンによって異なります。

## インストールと使い方

v1.2 以降は通常の Android インストーラで導入します。Shizuku でアプリのアクセスを許可すると、Shizuku 経由で設定を変更できます。

1. [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager)、[Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager)、[Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases) のいずれかから署名済みのリリース APK を入手し、インストールします。
2. Shizuku 13 以降を起動します。
3. Galaxy Shutter Mute を開き、**「アクセスを許可」** をタップして Shizuku の確認画面で許可します。
4. **「シャッター音」** スイッチを **OFF** にすると消音できます。音を戻すには **ON** にします。

変更が反映されない場合は、カメラアプリを開き直してください。

## 主な機能と改善点

- **権限案内とシャッター音の状態表示** — 両画面を刷新し、デザインを Material 3 に統一しました。Android 15 以降の Edge-to-Edge 表示にも対応し、システムバーと重ならないレイアウトを維持します。設定の変更が拒否されると、画面にエラーが表示されます。
- **Material You（Dynamic Color）** — Android 12 以降の対応端末では、スイッチをオンにすると壁紙に合わせてアプリの色が変わります。オフ時や非対応端末では標準のブルーテーマを使用します。
- **フルスクリーンのライセンス画面** — アプリ本体と Shizuku API を含む利用ライブラリのライセンスを一つの画面にまとめました。名前などで検索し、本文を閲覧・コピーできます。大きな文字サイズにも対応しています。
- **リリース APK の軽量化** — R8 によるコード縮小とリソース縮小を有効にし、対応 ABI を `arm64-v8a`、収録言語を対応 10 ロケールに限定しています。

## 対応言語

以下の全 10 言語に対応しています。

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

Android 13 以降の端末では、OS の **「設定」→「アプリ」→「アプリの言語」** からアプリ単体の表示言語を変更できます（`android:localeConfig` 対応）。

## 不具合報告・開発・ライセンス

不具合は [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) にご報告ください。端末名、Android・Galaxy Shutter Mute・カメラアプリの各バージョン、再現手順を添えてください。

- [開発者向けガイド（日本語）](docs/development.md)
- [ビルド環境](docs/build-environment.md)
- [アプリ本体の MIT ライセンス](LICENSE)

## 開発を応援する

このプロジェクトが役に立ったら、[GitHub Sponsors](https://github.com/sponsors/ryuya0124) で開発を応援していただけるとうれしいです。

[![開発を応援する](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
