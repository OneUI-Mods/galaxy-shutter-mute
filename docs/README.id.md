# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [**Bahasa Indonesia**](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

Galaxy Shutter Mute adalah bagian dari [OneUI Mods](https://github.com/OneUI-Mods) yang memungkinkan Anda mengaktifkan atau menonaktifkan suara rana kamera pada perangkat Samsung Galaxy. Ini bukan aplikasi resmi Samsung.

## Persyaratan

- Perangkat Samsung Galaxy (khusus `arm64-v8a`)
- Android 7.0 atau lebih baru (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 atau lebih baru

Pada Android 5 dan 6, Anda tetap dapat menggunakan **v1.1.3**. Kemampuan mengubah suara rana bergantung pada perangkat, wilayah, dan versi aplikasi kamera.

## Pemasangan dan penggunaan

Mulai v1.2, aplikasi dipasang dengan pemasang Android standar dan mengubah pengaturan melalui Shizuku setelah izin diberikan.

1. Unduh dan pasang APK rilis bertanda tangan dari [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager), atau [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases).
2. Jalankan Shizuku 13 atau lebih baru.
3. Buka Galaxy Shutter Mute, ketuk **Izinkan akses**, lalu setujui permintaan di Shizuku.
4. Atur tombol **Suara rana** ke **NONAKTIF (OFF)** untuk membisukan, atau **AKTIF (ON)** untuk mengembalikan suara.

Jika perubahan belum berlaku, buka ulang aplikasi kamera.

## Fitur dan peningkatan

- **Panduan izin dan status suara rana** — kedua layar mengusung antarmuka Material 3 yang seragam dengan penanganan inset Edge-to-Edge untuk Android 15 ke atas. Jika perangkat menolak perubahan, kesalahan ditampilkan di layar.
- **Material You (Dynamic Color)** — pada perangkat Android 12 ke atas yang mendukung, aktifkan tombol untuk menyesuaikan warna aplikasi dengan wallpaper; jika nonaktif atau tidak didukung, tema biru standar digunakan.
- **Penampil lisensi layar penuh** — menggabungkan lisensi aplikasi dan pustakanya (termasuk Shizuku API) dalam satu layar dengan pencarian, salin teks, dan dukungan ukuran teks besar.
- **APK rilis lebih ringkas** — menerapkan penyusutan kode dan sumber daya R8, serta hanya menyertakan ABI `arm64-v8a` dan sumber daya 10 bahasa yang didukung.

## Bahasa yang didukung

Aplikasi ini mendukung semua 10 bahasa berikut:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

Di Android 13 atau lebih baru, Anda dapat mengatur bahasa khusus aplikasi melalui **Pengaturan → Aplikasi → Bahasa aplikasi** (`android:localeConfig`).

## Laporan bug, pengembangan, dan lisensi

Laporkan bug di [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) dengan menyertakan model perangkat, versi Android, Galaxy Shutter Mute, dan aplikasi kamera, serta langkah reproduksi.

- [Panduan pengembang (Jepang)](development.md)
- [Lingkungan build](build-environment.md)
- [Lisensi MIT untuk aplikasi](../LICENSE)

## Dukung pengembangan

Jika proyek ini bermanfaat bagi Anda, Anda bisa mendukung pengembangannya melalui [GitHub Sponsors](https://github.com/sponsors/ryuya0124).

[![Dukung pengembangan](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
