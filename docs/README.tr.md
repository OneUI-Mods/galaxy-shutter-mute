# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [**Türkçe**](README.tr.md) · [Español](README.es.md)

Galaxy Shutter Mute, Samsung Galaxy cihazlarda kamera deklanşör sesini açıp kapatmanızı sağlayan bir [OneUI Mods](https://github.com/OneUI-Mods) uygulamasıdır. Resmi bir Samsung uygulaması değildir.

## Gereksinimler

- Samsung Galaxy cihazı (yalnızca `arm64-v8a`)
- Android 7.0 veya üzeri (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 veya üzeri

Android 5 ve 6 cihazlarda **v1.1.3** sürümü kullanılmaya devam edebilir. Deklanşör sesinin değiştirilebilmesi cihaza, bölgeye ve kamera uygulaması sürümüne bağlıdır.

## Kurulum ve kullanım

v1.2 sürümünden itibaren uygulama standart Android yükleyicisiyle kurulur ve erişim izni verildikten sonra ayarı Shizuku üzerinden değiştirir.

1. İmzalı sürüm APK dosyasını [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) veya [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases) üzerinden indirip yükleyin.
2. Shizuku 13 veya üzerini başlatın.
3. Galaxy Shutter Mute uygulamasını açın, **Erişime izin ver** seçeneğine dokunun ve Shizuku onay ekranında izin verin.
4. Sesi kapatmak için **Deklanşör sesi** anahtarını **KAPALI (OFF)**, geri açmak için **AÇIK (ON)** konumuna getirin.

Değişiklik hemen geçerli olmazsa kamera uygulamasını kapatıp yeniden açın.

## Özellikler ve iyileştirmeler

- **İzin rehberi ve deklanşör sesi durumu** — her iki ekran da yenilenmiş Material 3 arayüzünü ve Android 15 ve üzeri için Edge-to-Edge kenar boşluğu desteğini kullanır. Cihaz değişikliği reddederse ekranda hata gösterilir.
- **Material You (Dynamic Color)** — Android 12 ve üzeri desteklenen cihazlarda uygulama renklerini duvar kağıdına uyarlamak için anahtarı açabilirsiniz; kapalıyken veya desteklenmiyorsa standart mavi tema kullanılır.
- **Tam ekran lisans görüntüleyici** — uygulama ve Shizuku API dahil kütüphanelerinin lisanslarını tek ekranda listeler; arama, tam metni okuma/kopyalama ve büyük yazı tipi desteği sunar.
- **Daha küçük sürüm APK'sı** — R8 kod ve kaynak küçültme uygular; yalnızca `arm64-v8a` ABI'sini ve desteklenen 10 dilin kaynaklarını içerir.

## Desteklenen diller

Uygulama aşağıdaki 10 dilin tamamını destekler:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

Android 13 ve üzeri cihazlarda, **Ayarlar → Uygulamalar → Uygulama dilleri** üzerinden bu uygulama için ayrı bir dil seçebilirsiniz (`android:localeConfig` desteği).

## Hata bildirimi, geliştirme ve lisans

Hataları cihaz modeli, Android, Galaxy Shutter Mute ve kamera uygulaması sürümleri ile yeniden oluşturma adımlarını ekleyerek [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) sayfasından bildirin.

- [Geliştirici kılavuzu (Japonca)](development.md)
- [Derleme ortamı](build-environment.md)
- [Uygulama için MIT lisansı](../LICENSE)

## Geliştirmeye destek olun

Bu projeyi yararlı bulduysanız çalışmalarıma [GitHub Sponsors](https://github.com/sponsors/ryuya0124) üzerinden destek olabilirsiniz.

[![Geliştirmeye destek olun](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
