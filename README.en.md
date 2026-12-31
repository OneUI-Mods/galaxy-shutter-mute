# Galaxy Shutter Mute

<img src="design/launcher.svg" width="96" alt="App icon">

[日本語](README.md) · [**English**](README.en.md) · [한국어](docs/README.ko.md) · [简体中文](docs/README.zh-CN.md) · [繁體中文](docs/README.zh-TW.md) · [Русский](docs/README.ru.md) · [Português (Brasil)](docs/README.pt-BR.md) · [Bahasa Indonesia](docs/README.id.md) · [Türkçe](docs/README.tr.md) · [Español](docs/README.es.md)

Galaxy Shutter Mute is part of [OneUI Mods](https://github.com/OneUI-Mods). It lets you turn the camera shutter sound on or off on Samsung Galaxy devices. It is not an official Samsung app.

## Requirements

- A Samsung Galaxy device (`arm64-v8a` only)
- Android 7.0 or later (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 or later

On Android 5 and 6, you can still use **v1.1.3**. Whether you can change the shutter sound setting depends on your device, region, and camera app version.

## Installation and usage

Starting with v1.2, you install the app with the standard Android installer. Once you grant access, the app changes the setting through Shizuku.

1. Download and install the signed release APK from [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager), or [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases).
2. Start Shizuku 13 or later.
3. Open Galaxy Shutter Mute, tap **Allow access**, and approve the request in Shizuku.
4. Set the **Shutter sound** switch to **OFF** to mute the shutter. Set it to **ON** to restore the sound.

If the change does not take effect, reopen the camera app.

## Features and improvements

- **Permission guidance and shutter sound status** — Both screens share a redesigned Material 3 interface with proper edge-to-edge inset handling on Android 15 and later. If the device rejects a change, the app displays an error on screen.
- **Material You (Dynamic Color)** — On supported devices running Android 12 or later, turn on the switch to match the app’s colors to your wallpaper. The app uses the default blue theme when the switch is off or the device does not support dynamic color.
- **Full-screen license viewer** — A single screen lists licenses for the app and its libraries, including the Shizuku API. You can search by name, read the full text, and copy it. The viewer also supports large text sizes.
- **Smaller release APK** — The release build uses R8 code shrinking and resource shrinking, and includes only the `arm64-v8a` ABI and the 10 supported language resources.

## Supported languages

The app supports all 10 languages below:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

On Android 13 and later, you can set a per-app language in Android **Settings → Apps → App languages** (`android:localeConfig`).

## Bug reports, development, and license

Please report bugs in [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues). Include your device model, the versions of Android, Galaxy Shutter Mute, and the camera app, and steps to reproduce the problem.

- [Developer guide (Japanese)](docs/development.md)
- [Build environment](docs/build-environment.md)
- [MIT license for the app](LICENSE)

## Support development

If this project helps you, consider supporting my work on [GitHub Sponsors](https://github.com/sponsors/ryuya0124).

[![Support development](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
