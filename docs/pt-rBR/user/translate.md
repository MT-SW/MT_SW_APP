---
title: Traduzir o aplicativo
parent: Guia do usuário
nav_order: 17
last_updated: 2026-10-21
description: Como o aplicativo e a sua documentação são traduzidos pelo Crowdin, e as orientações para contribuir com traduções.
aliases:
  - translate
  - crowdin
  - localization
---

# Traduzir o aplicativo

O aplicativo e a documentação dentro dele são traduzidos no Crowdin. Esta página mostra como contribuir. O aplicativo usa o [Crowdin](https://crowdin.com/) para gerenciar as traduções da comunidade, tanto da interface quanto da documentação dentro do aplicativo.

## O que é traduzido

| Recurso | Local de origem | Observações |
|---|---|---|
| Textos da interface | `core/resources/composeResources/values/strings.xml` | Botões, rótulos, mensagens e todo texto visível ao usuário |
| Nomes das configurações | `core/resources/composeResources/values/schema_strings.xml` | Nomes e descrições das configurações do nó, gerados a partir dos protobufs do mesh |
| Páginas do Guia do usuário | `docs/en/user/*.md` | Documentação dentro do aplicativo, mostrada em Ajuda e documentação |
| Metadados da Fastlane | `fastlane/metadata/android/en-US/` | Título, descrição e registro de mudanças da listagem na Google Play |

> ℹ️ **Observação:** as páginas do Guia do desenvolvedor são somente em inglês. A documentação técnica voltada a quem contribui com o código não é traduzida.

## Como contribuir

1. **Acesse o projeto no Crowdin.** Abra o [projeto de tradução do aplicativo original](https://crowdin.com/project/meshtastic-android), entre com a sua conta ou crie uma conta gratuita.
2. **Escolha o seu idioma.** Selecione um idioma já existente ou peça um novo abrindo uma issue no projeto original no [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new). As traduções são feitas no projeto do aplicativo original; para assuntos do próprio MT_SW, informe-nos em Configurações → Relatar um erro ou ideia.
3. **Traduza os textos.** O Crowdin mostra o texto original em inglês à esquerda e a sua tradução à direita. Traduza cada texto e salve.
4. **Confira o contexto.** Muitos textos têm capturas de tela ou comentários de contexto. Veja-os para entender onde o texto aparece no aplicativo. Uma tarefa agendada puxa as traduções do Crowdin e abre um pull request; elas só entram no aplicativo depois que um mantenedor aprova e um novo build é publicado.

> 💡 **Dica:** mantenha as traduções curtas. Os textos da interface costumam aparecer em botões, chips ou colunas estreitas. Se a tradução for bem mais longa que o original em inglês, considere abreviar, desde que o sentido continue claro.

## Como adicionar um novo idioma

Se o seu idioma não estiver na lista do Crowdin:

1. Abra uma issue no projeto original no [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) pedindo o novo idioma.
2. Um mantenedor adiciona o idioma ao projeto do Crowdin.
3. Depois disso, você pode começar a traduzir. O aplicativo oferece todos os idiomas que têm uma pasta de textos, então a primeira sincronização que trouxer o seu idioma já o adiciona ao aplicativo.

## Como as traduções são organizadas

O aplicativo Android usa **recursos do Compose Multiplatform** para todos os textos visíveis ao usuário:

```text
core/resources/composeResources/
├── values/              ← inglês (padrão)
│   └── strings.xml
├── values-de/           ← alemão
│   └── strings.xml
├── values-fr/           ← francês
│   └── strings.xml
└── ...
```

A documentação dentro do aplicativo segue um padrão parecido, em `docs/`:

```text
docs/
├── en/user/             ← original em inglês (padrão)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← francês
│   ├── onboarding.md
│   └── ...
├── de/user/             ← alemão
│   └── ...
└── ...
```

Os textos do aplicativo e as páginas de documentação usam os mesmos nomes de locale, então `values-de` e `docs/de` contêm o mesmo idioma. A maioria usa apenas o código do idioma, que vale para todas as regiões daquele idioma. Alguns nomeiam uma região ou escrita quando o idioma precisa disso: `pt-rBR` (português do Brasil), `zh-rTW` (chinês tradicional, onde `zh` simples é o simplificado) e `b+sr+Latn` para o sérvio em alfabeto latino, onde `sr` simples é o cirílico. Os textos do aplicativo em sérvio latino estão suspensos por enquanto; as páginas de documentação são traduzidas normalmente. O norueguês bokmål é `nb`.

O aplicativo segue o idioma do seu telefone, a menos que você escolha outro em **Idioma** nas configurações do aplicativo.

Uma página vinda do Crowdin aparece com o aviso **Traduzido pela comunidade** embaixo do título. Se a página não tiver tradução no Crowdin para o seu idioma, a versão Google do aplicativo traduz automaticamente o original em inglês na hora e mostra o aviso **Traduzido automaticamente**; as versões FOSS e a do computador mostram a página em inglês. A sua tradução do Crowdin substitui a automática assim que chega.

## Orientações para a tradução

- **Não traduza** termos técnicos como "LoRa", "MQTT", "BLE", "TAK", "SNR" ou "RSSI", pois são usados em todo lugar.
- **Mantenha os marcadores.** Textos como `%1$s` ou `%d` são preenchidos durante o uso. Não os remova nem mude a ordem, a menos que a gramática do seu idioma exija.
- **Use o mesmo tom.** O aplicativo tem uma voz amigável e direta. Evite uma linguagem excessivamente formal.
- **Teste, se possível.** Troque o idioma do seu telefone e abra o aplicativo para ver como as traduções ficam no contexto.

## Dúvidas?

Se tiver dúvidas sobre o contexto de um texto específico ou precisar de ajuda para começar, abra uma discussão nas [Discussões do GitHub do projeto original](https://github.com/orgs/meshtastic/discussions).

Obrigado por ajudar a ampliar o alcance do MT_SW.

## Tópicos relacionados

- [Unidades e idioma](units-and-locale) — como o aplicativo escolhe os formatos de número, data e unidade da sua região
- [Ajuda e documentação](help-and-docs) — o navegador de documentação do aplicativo, onde estas páginas são publicadas
- [Primeiros passos](onboarding) — onde um novo usuário encontra pela primeira vez os textos traduzidos
