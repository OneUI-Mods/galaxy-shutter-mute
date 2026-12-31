# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [**한국어**](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

Samsung Galaxy 기기의 카메라 셔터음을 켜거나 끌 수 있는 [OneUI Mods](https://github.com/OneUI-Mods) 앱입니다. Samsung 공식 앱이 아닙니다.

## 지원 환경

- Samsung Galaxy 기기(`arm64-v8a` 전용)
- Android 7.0 이상(`minSdk 24`, `targetSdk 35`)
- Shizuku 13 이상

Android 5 및 6에서는 계속해서 **v1.1.3**을 사용할 수 있습니다. 셔터음 설정 변경 가능 여부는 기기, 지역 및 카메라 앱 버전에 따라 달라질 수 있습니다.

## 설치 및 사용 방법

v1.2부터는 일반 Android 설치 프로그램으로 설치합니다. Shizuku에서 접근 권한을 허용하면 Shizuku를 통해 설정을 변경할 수 있습니다.

1. [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) 또는 [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases)에서 서명된 릴리스 APK를 다운로드하여 설치합니다.
2. Shizuku 13 이상을 실행합니다.
3. Galaxy Shutter Mute를 열고 **접근 허용**을 탭한 뒤 Shizuku 확인 화면에서 허용합니다.
4. **셔터음** 스위치를 **끄기(OFF)**로 설정하면 무음으로 전환되며, **켜기(ON)**로 설정하면 소리가 복원됩니다.

변경 사항이 즉시 반영되지 않으면 카메라 앱을 다시 열어 주세요.

## 주요 기능 및 개선 사항

- **권한 안내 및 셔터음 상태 표시** — 두 화면 모두 Material 3 디자인으로 통일되었으며 Android 15 이상의 Edge-to-Edge 화면 여백을 지원합니다. 기기에서 설정 변경이 거부되면 화면에 오류가 표시됩니다.
- **Material You(Dynamic Color)** — Android 12 이상의 지원 기기에서 스위치를 켜면 배경화면에 맞춰 앱 색상이 변경됩니다. 끄거나 미지원 기기에서는 기본 블루 테마를 사용합니다.
- **전체 화면 라이선스 보기** — 앱 본체와 Shizuku API를 포함한 사용 라이브러리의 라이선스를 한 화면에서 검색, 열람 및 복사할 수 있으며 큰 글꼴 크기도 지원합니다.
- **릴리스 APK 경량화** — R8 코드 축소 및 리소스 축소를 적용하고 `arm64-v8a` ABI와 지원 10개 로케일 리소스만 포함합니다.

## 지원 언어

다음 10개 언어를 지원합니다.

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

Android 13 이상 기기에서는 OS의 **설정 → 애플리케이션 → 앱 언어**에서 이 앱의 표시 언어를 개별적으로 설정할 수 있습니다(`android:localeConfig` 지원).

## 버그 제보, 개발 및 라이선스

버그는 [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues)에 기기 모델명, Android·Galaxy Shutter Mute·카메라 앱 버전, 재현 절차를 함께 적어 제보해 주세요.

- [개발자 가이드(일본어)](development.md)
- [빌드 환경](build-environment.md)
- [앱 본체 MIT 라이선스](../LICENSE)

## 개발 후원하기

이 프로젝트가 도움이 되었다면 [GitHub Sponsors](https://github.com/sponsors/ryuya0124)를 통해 개발을 후원해 주세요.

[![개발 후원하기](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
