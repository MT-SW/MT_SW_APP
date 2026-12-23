---
title: Traduzir a aplicação
parent: User Guide
nav_order: 17
last_updated: 2026-10-21
description: Como a aplicação e a sua documentação são traduzidas através do Crowdin, e orientações para contribuir com traduções.
aliases:
  - translate
  - crowdin
  - localization
---

# Traduzir a aplicação

A aplicação e a sua documentação integrada são traduzidas no Crowdin — esta página mostra como contribuir. A aplicação usa o [Crowdin](https://crowdin.com/) para gerir as traduções da comunidade, tanto da interface como da documentação integrada.

## O que é traduzido

| Recurso | Localização de origem | Notas |
|---|---|---|
| Textos da interface | `core/resources/composeResources/values/strings.xml` | Botões, rótulos, mensagens e todo o texto visível para o utilizador |
| Nomes das definições | `core/resources/composeResources/values/schema_strings.xml` | Nomes e descrições das definições do nó, gerados a partir dos protobufs da mesh |
| Páginas do Guia do Utilizador | `docs/en/user/*.md` | Documentação integrada, apresentada em Ajuda e Documentação |
| Metadados da Fastlane | `fastlane/metadata/android/en-US/` | Título, descrição e registos de alterações da ficha na Google Play |

> ℹ️ **Nota:** As páginas do Guia do Programador estão apenas em inglês. A documentação técnica destinada a contribuidores não é traduzida.

## Como contribuir

1. **Visite o projeto no Crowdin.** Abra o [projeto Crowdin da aplicação original](https://crowdin.com/project/meshtastic-android) e inicie sessão ou crie uma conta gratuita.
2. **Escolha o seu idioma.** Selecione um idioma existente ou peça um novo abrindo um pedido no projeto original no [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (as traduções são feitas no projeto da aplicação original; para assuntos do próprio MT_SW, informe-nos em: Definições → Reportar um erro ou ideia).
3. **Traduza os textos.** O Crowdin mostra o texto original em inglês à esquerda e a sua tradução à direita. Traduza cada texto e guarde.
4. **Veja o contexto.** Muitos textos têm capturas de ecrã ou comentários de contexto — consulte-os para perceber onde o texto aparece na aplicação. Uma tarefa agendada puxa as traduções do Crowdin e abre um pedido de integração (pull request); entram em uso quando um responsável o aprovar e sair uma nova versão.

> 💡 **Dica:** Mantenha as traduções curtas. Os textos da interface aparecem muitas vezes em botões, etiquetas ou colunas estreitas. Se a tradução for bastante mais longa do que o original em inglês, considere abreviar, desde que o sentido se mantenha claro.

## Como adicionar um novo idioma

Se o seu idioma não estiver na lista do Crowdin:

1. Abra um pedido no projeto original no [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) a pedir o novo idioma.
2. Um responsável acrescenta o idioma ao projeto do Crowdin.
3. Depois de adicionado, pode começar a traduzir. A aplicação oferece todos os idiomas que tenham uma pasta de textos, por isso a primeira sincronização que trouxer o seu idioma também o acrescenta à aplicação.

## Como as traduções estão organizadas

A aplicação Android usa **recursos do Compose Multiplatform** para todos os textos visíveis para o utilizador:

```text
core/resources/composeResources/
├── values/              ← Inglês (predefinido)
│   └── strings.xml
├── values-de/           ← Alemão
│   └── strings.xml
├── values-fr/           ← Francês
│   └── strings.xml
└── ...
```

A documentação integrada segue um padrão semelhante dentro de `docs/`:

```text
docs/
├── en/user/             ← Origem em inglês (predefinida)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Francês
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Alemão
│   └── ...
└── ...
```

Os textos da aplicação e as páginas de documentação usam os mesmos códigos de idioma, por isso `values-de` e `docs/de` contêm o mesmo idioma. A maioria usa apenas o código do idioma, que abrange todas as regiões desse idioma. Alguns indicam uma região ou escrita quando o idioma o exige: `pt-rBR` (português do Brasil), `zh-rTW` (chinês tradicional, onde `zh` simples é simplificado) e `b+sr+Latn` para sérvio em alfabeto latino, onde `sr` simples é cirílico. Os textos da aplicação em sérvio latino estão, por enquanto, em suspenso; as páginas de documentação são traduzidas normalmente. O norueguês bokmål é `nb`.

A aplicação segue o idioma do seu telemóvel, a menos que escolha outro em **Idioma** nas definições da aplicação.

Uma página vinda do Crowdin aparece marcada como **Traduzido pela comunidade** por baixo do título, na aplicação. Se uma página não tiver tradução do Crowdin para o seu idioma, a versão Google da aplicação Android traduz automaticamente o texto inglês no momento e marca-o como **Traduzido automaticamente**; as versões FOSS e de computador mostram a página em inglês. A sua tradução do Crowdin substitui a automática assim que for publicada.

## Orientações para a tradução

- **Não traduza** termos técnicos como "LoRa", "MQTT", "BLE", "TAK", "SNR" ou "RSSI" — são termos universais.
- **Mantenha os marcadores intactos.** Textos como `%1$s` ou `%d` são preenchidos durante a execução. Não os remova nem altere a ordem, salvo se a gramática do seu idioma o exigir.
- **Respeite o tom.** A aplicação usa um tom amigável e direto. Evite uma linguagem demasiado formal.
- **Teste, se possível.** Mude o idioma do telemóvel e abra a aplicação para ver como as traduções ficam no contexto.

## Dúvidas?

Se tiver dúvidas sobre o contexto de um texto específico ou precisar de ajuda para começar, abra uma discussão na página de [Discussions do projeto original no GitHub](https://github.com/orgs/meshtastic/discussions).

Obrigado por ajudar a levar o MT_SW mais longe.

## Temas relacionados

- [Unidades e idioma](units-and-locale) — como a aplicação escolhe os formatos de números, datas e unidades para a sua região
- [Ajuda e Documentação](help-and-docs) — o navegador de documentação integrado, onde estas páginas são publicadas
- [Primeiros passos](onboarding) — onde um novo utilizador encontra pela primeira vez os textos traduzidos
