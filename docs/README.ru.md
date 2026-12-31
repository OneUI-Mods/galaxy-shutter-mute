# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [**Русский**](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

Galaxy Shutter Mute — приложение проекта [OneUI Mods](https://github.com/OneUI-Mods), позволяющее включать и отключать звук затвора камеры на устройствах Samsung Galaxy. Оно не является официальным приложением Samsung.

## Требования

- Устройство Samsung Galaxy (только `arm64-v8a`)
- Android 7.0 или новее (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 или новее

На Android 5 и 6 по-прежнему доступна версия **v1.1.3**. Возможность изменить звук затвора зависит от модели устройства, региона и версии приложения «Камера».

## Установка и использование

Начиная с версии v1.2 приложение устанавливается стандартным установщиком Android и изменяет настройку через Shizuku после предоставления доступа.

1. Скачайте и установите подписанный релизный APK из [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) или [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases).
2. Запустите Shizuku 13 или новее.
3. Откройте Galaxy Shutter Mute, нажмите **Разрешить доступ** и подтвердите запрос в Shizuku.
4. Переведите переключатель **Звук затвора** в положение **ВЫКЛ (OFF)**, чтобы отключить звук, или **ВКЛ (ON)**, чтобы вернуть его.

Если изменение не применилось сразу, перезапустите приложение «Камера».

## Основные возможности и улучшения

- **Экран разрешений и состояние звука затвора** — оба экрана выполнены в едином стиле Material 3 с корректными отступами Edge-to-Edge для Android 15 и выше. При отказе устройства изменить настройку отображается сообщение об ошибке.
- **Material You (Dynamic Color)** — на поддерживаемых устройствах с Android 12 и выше цвета приложения подстраиваются под обои; при отключении или отсутствии поддержки используется стандартная синяя тема.
- **Полноэкранный просмотр лицензий** — лицензии приложения и используемых библиотек (включая Shizuku API) собраны на одном экране с поиском, копированием текста и поддержкой крупного шрифта.
- **Оптимизация релизного APK** — включены сжатие кода и ресурсов R8; пакет содержит только ABI `arm64-v8a` и языковые ресурсы для 10 поддерживаемых локалей.

## Поддерживаемые языки

Приложение поддерживает все 10 языков:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

На Android 13 и выше язык приложения можно выбрать отдельно в **Настройки → Приложения → Языки приложений** (`android:localeConfig`).

## Сообщения об ошибках, разработка и лицензия

Сообщайте об ошибках в [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues), указав модель устройства, версии Android, Galaxy Shutter Mute и камеры, а также шаги воспроизведения.

- [Руководство разработчика (японский)](development.md)
- [Среда сборки](build-environment.md)
- [Лицензия MIT для приложения](../LICENSE)

## Поддержать разработку

Если этот проект вам полезен, вы можете поддержать мою работу через [GitHub Sponsors](https://github.com/sponsors/ryuya0124).

[![Поддержать разработку](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
