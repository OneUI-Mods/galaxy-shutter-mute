# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [Português (Brasil)](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [**Español**](README.es.md)

Galaxy Shutter Mute forma parte de [OneUI Mods](https://github.com/OneUI-Mods) y permite activar o desactivar el sonido del obturador de la cámara en dispositivos Samsung Galaxy. No es una aplicación oficial de Samsung.

## Requisitos

- Un dispositivo Samsung Galaxy (solo `arm64-v8a`)
- Android 7.0 o posterior (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 o posterior

En Android 5 y 6 se puede seguir utilizando **v1.1.3**. La posibilidad de cambiar el sonido del obturador depende del dispositivo, la región y la versión de la aplicación Cámara.

## Instalación y uso

Desde la v1.2, la aplicación se instala con el instalador estándar de Android y modifica el ajuste mediante Shizuku una vez concedido el acceso.

1. Descarga e instala el APK de lanzamiento firmado desde [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) o [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases).
2. Inicia Shizuku 13 o posterior.
3. Abre Galaxy Shutter Mute, toca **Permitir acceso** y aprueba la solicitud en Shizuku.
4. Coloca el interruptor **Sonido del obturador** en **DESACTIVADO (OFF)** para silenciarlo o en **ACTIVADO (ON)** para restaurarlo.

Si el cambio no surte efecto de inmediato, vuelve a abrir la aplicación Cámara.

## Funciones y mejoras

- **Guía de permisos y estado del obturador** — ambas pantallas comparten una interfaz Material 3 renovada con gestión de márgenes Edge-to-Edge en Android 15 y versiones posteriores. Si el dispositivo rechaza el cambio, se muestra un error en pantalla.
- **Material You (Color dinámico)** — en dispositivos compatibles con Android 12 o posterior, activa el interruptor para adaptar los colores de la app a tu fondo de pantalla; si está desactivado o no es compatible, se usa el tema azul predeterminado.
- **Visor de licencias a pantalla completa** — reúne las licencias de la app y de sus bibliotecas (incluida la API de Shizuku) en una sola pantalla con búsqueda, lectura, copia del texto completo y compatibilidad con tamaños de fuente grandes.
- **APK de lanzamiento más compacto** — utiliza reducción de código y recursos con R8 e incluye solo la ABI `arm64-v8a` y los recursos de los 10 idiomas compatibles.

## Idiomas compatibles

La aplicación es compatible con los siguientes 10 idiomas:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

En Android 13 y versiones posteriores, puedes configurar un idioma específico para la aplicación en **Ajustes → Aplicaciones → Idiomas de las aplicaciones** (`android:localeConfig`).

## Informes de errores, desarrollo y licencia

Informa de errores en [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) incluyendo el modelo del dispositivo, las versiones de Android, Galaxy Shutter Mute y la aplicación Cámara, junto con los pasos para reproducirlos.

- [Guía para desarrolladores (japonés)](development.md)
- [Entorno de compilación](build-environment.md)
- [Licencia MIT de la aplicación](../LICENSE)

## Apoya el desarrollo

Si este proyecto te resulta útil, puedes apoyar mi trabajo a través de [GitHub Sponsors](https://github.com/sponsors/ryuya0124).

[![Apoya el desarrollo](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
