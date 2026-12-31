# Galaxy Shutter Mute

<img src="../design/launcher.svg" width="96" alt="App icon">

[日本語](../README.md) · [English](../README.en.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [Русский](README.ru.md) · [**Português (Brasil)**](README.pt-BR.md) · [Bahasa Indonesia](README.id.md) · [Türkçe](README.tr.md) · [Español](README.es.md)

O Galaxy Shutter Mute faz parte do [OneUI Mods](https://github.com/OneUI-Mods) e permite ativar ou desativar o som do obturador da câmera em dispositivos Samsung Galaxy. Não é um aplicativo oficial da Samsung.

## Requisitos

- Dispositivo Samsung Galaxy (apenas `arm64-v8a`)
- Android 7.0 ou superior (`minSdk 24`, `targetSdk 35`)
- Shizuku 13 ou superior

No Android 5 e 6, ainda é possível usar a **v1.1.3**. A disponibilidade da alteração do som do obturador depende do modelo do aparelho, da região e da versão do aplicativo Câmera.

## Instalação e uso

A partir da v1.2, o aplicativo é instalado pelo instalador padrão do Android e altera a configuração por meio do Shizuku após a concessão de acesso.

1. Baixe e instale o APK de lançamento assinado pelo [OneUI Mods Manager](https://github.com/OneUI-Mods/OneUIModsManager), [Galaxy Shutter Mute Manager](https://github.com/OneUI-Mods/galaxy-shutter-mute-manager) ou [Releases](https://github.com/OneUI-Mods/galaxy-shutter-mute/releases).
2. Inicie o Shizuku 13 ou superior.
3. Abra o Galaxy Shutter Mute, toque em **Permitir acesso** e aprove a solicitação no Shizuku.
4. Defina a opção **Som do obturador** como **DESATIVADO (OFF)** para silenciar ou **ATIVADO (ON)** para restaurar o som.

Se a mudança não entrar em vigor imediatamente, reabra o aplicativo Câmera.

## Recursos e melhorias

- **Orientação de permissão e status do obturador** — ambas as telas compartilham uma interface Material 3 renovada, com espaçamento Edge-to-Edge adequado para Android 15 e superior. Se o dispositivo recusar a alteração, um erro é exibido na tela.
- **Material You (Dynamic Color)** — em dispositivos compatíveis com Android 12 ou superior, ative a opção para adaptar as cores do app ao papel de parede; quando desativada ou indisponível, usa o tema azul padrão.
- **Visualizador de licenças em tela cheia** — reúne as licenças do aplicativo e das bibliotecas (incluindo Shizuku API) com busca, leitura, cópia do texto e suporte a fontes grandes.
- **APK de lançamento reduzido** — usa redução de código e recursos com R8 e inclui apenas a ABI `arm64-v8a` e os 10 idiomas suportados.

## Idiomas suportados

O aplicativo oferece suporte a todos os 10 idiomas abaixo:

- 日本語 / English / 한국어 / 简体中文 / 繁體中文 / Русский / Português (Brasil) / Bahasa Indonesia / Türkçe / Español

No Android 13 ou superior, é possível definir o idioma do app individualmente em **Configurações → Aplicativos → Idiomas dos apps** (`android:localeConfig`).

## Relato de bugs, desenvolvimento e licença

Relate problemas em [Issues](https://github.com/OneUI-Mods/galaxy-shutter-mute/issues) informando o modelo do dispositivo, as versões do Android, do Galaxy Shutter Mute e do app Câmera, além dos passos para reproduzir.

- [Guia do desenvolvedor (japonês)](development.md)
- [Ambiente de compilação](build-environment.md)
- [Licença MIT do aplicativo](../LICENSE)

## Apoie o desenvolvimento

Se este projeto é útil para você, considere apoiar meu trabalho pelo [GitHub Sponsors](https://github.com/sponsors/ryuya0124).

[![Apoie o desenvolvimento](https://img.shields.io/badge/Sponsor-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white)](https://github.com/sponsors/ryuya0124)
