---
title: Registos de depuração
parent: Guia do utilizador
nav_order: 22
last_updated: 2026-11-16
description: Ver e exportar os registos de depuração da própria aplicação a partir da aplicação, e anexar uma captura a um relatório de erro para ajudar a diagnosticar problemas — sem adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Registos de depuração

Quando algo funciona mal, os registos de depuração da aplicação são a coisa mais útil que pode anexar a um relatório de erro. O MT_SW pode recolhê-los **por si, a partir da própria aplicação** — não precisa de `adb` nem de qualquer ferramenta de computador para os recolher.

Abra o **Painel de depuração** em **Definições → Avançado → Painel de depuração**.

Se estiver a abrir um pedido, exporte os seus registos (ver [Exportar](#exporting)) e anexe o ficheiro `.txt` ao seu relatório: os erros do MT_SW reportam-se em **Definições → Reportar um erro ou ideia** (o nosso Discord, os grupos e a mesh); só quando o erro também acontece na aplicação original pode ser reportado no [registo de problemas do Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Uma captura de registos que cubra o momento em que o problema aconteceu transforma "não funciona" numa coisa que um programador consegue de facto seguir.

## Os dois separadores

O Painel de depuração tem quatro separadores (**Registos do dispositivo** é um acrescento do MT_SW):

- **Pacotes** — o tráfego da mesh descodificado que o seu nó enviou e recebeu (mensagens ao nível do protocolo). Útil para diagnosticar o comportamento da mesh e do encaminhamento.
- **Registos da aplicação** — o registo de diagnóstico da própria aplicação (*logcat* do Android), incluindo avisos, erros e rastreios de pilha da própria aplicação. Normalmente é isto que um relatório de erro precisa.
- **Registos do dispositivo** — registos em direto enviados pelo próprio rádio (o mesmo da sua porta série), com pesquisa, cores por nível e exportação. Ative primeiro "Registos de depuração" nas definições de segurança do dispositivo. Por Bluetooth funciona com qualquer firmware; por Wi-Fi e USB só com o firmware MT_SW.
- **Espelho** — uma vista em direto do ecrã do nó ligado com comandos remotos; ver [Espelho](#mirror).

Os separadores **Pacotes** e **Registos da aplicação** têm cada um o seu próprio botão de **exportação** e produzem o seu próprio ficheiro, por isso pode levar o que for relevante — ou ambos.

## Ver os pacotes

O separador **Pacotes** lista cada pacote registado; toque num para o expandir, incluindo o seu conteúdo descodificado quando existe.

- **Pesquisa** — escreva em **Pesquisar nos registos…** para destacar as correspondências, e avance entre elas com as setas.
- **Filtros** — acrescente os seus próprios filtros de texto, ou escolha entre **Filtros predefinidos**: o ID do seu próprio nó, o endereço de difusão `!ffffffff`, `decoded`, a data de hoje e cada nome de porta. O interruptor de correspondência alterna entre corresponder a qualquer filtro ou a todos.
- **Definições** — o ícone de engrenagem mostra **Guardar registos da mesh**, que liga ou desliga a escrita dos pacotes no registo, e **Período de retenção do registo da mesh**, de uma hora a um ano, ou **Nunca apagar registos**.
- **Limpar registos** — o ícone de apagar remove todos os pacotes guardados, depois de confirmar.

## Ver os registos da aplicação

O separador **Registos da aplicação** mostra as linhas de registo mais recentes **apenas desta aplicação** — nunca de outras aplicações do seu telemóvel.

- **Pesquisa** — escreva na caixa de pesquisa para filtrar as linhas correspondentes.
- **Filtro de nível** — os chips **V / D / I / W / E** ativam e desativam as linhas Verbose, Debug, Info, Warn e Error. Toque num nível para o ocultar; toque de novo para o repor. As linhas Fatal são sempre mostradas.
- **Atualizar** — o ícone de atualizar volta a ler os registos mais recentes.

As linhas de erro e de aviso são coloridas para que os problemas se destaquem.

## Espelho

O separador **Espelho** mostra o ecrã do nó ligado. Diz **Não ligado a um dispositivo.** sem ligação, e **O espelho do ecrã precisa de firmware mais recente** quando o nó não reporta um ecrã; o D-pad continua a enviar teclas nesse caso.

- **Espelho desligado / A espelhar** — o interruptor transmite o ecrã continuamente, e **Atualizar** obtém um único fotograma. Num ecrã e-ink prefira **Atualizar**, porque o ecrã atualiza devagar.
- **D-pad** — as teclas de seta, **OK** e **Voltar** pressionam os botões do nó.
- **Teclado** — o chip **Teclado** captura as teclas: as setas navegam, Enter é OK, Esc é voltar, e o texto escrito chega ao nó. Num nó sem ecrã tátil, tocar na imagem espelhada também alterna essa opção. Num nó com ecrã tátil, um toque ou toque prolongado na imagem envia um toque, e um deslizar envia uma direção.

O espelhamento para quando sai do separador, e os controlos ficam desativados num nó gerido.

O espelhamento exige firmware mais recente do que 2.8.2 num nó com BaseUI. Os nós InkHUD não podem ser espelhados, e os nós Meshtastic UI (MUI) só com firmware compilado com espelhamento MUI, que nenhuma versão ativa, e só em placas que também possam correr o BaseUI. Um nó MUI transmite para uma ligação de cada vez, por isso uma segunda aplicação não recebe imagem até a primeira parar.

## Exportar

Toque no ícone de **transferir** para guardar os registos atuais num ficheiro. A aplicação mostra primeiro um aviso sobre o que o ficheiro contém — confirme-o e depois escolha onde o ficheiro fica através do seletor de ficheiros do sistema. O ficheiro tem um nome com data e hora (por exemplo `meshtastic_logcat_20260701_143312.txt`), para que exportações repetidas nunca se sobreponham. O mesmo aviso protege a exportação do separador **Pacotes**. Depois do aviso, a aplicação pergunta o formato: texto ou JSON (os mesmos dados, sem chaves nem palavras-passe, numa forma estruturada), para os registos de pacotes, os registos do dispositivo e o logcat.

Anexe esse ficheiro ao seu relatório (ver acima para onde o enviar).

> 🔒 **Privacidade:** As exportações **ocultam automaticamente** as chaves privadas, as chaves de administração, as chaves de sessão e as PSK dos canais, e suprimem os bytes brutos dos pacotes. Tudo o resto fica — o ficheiro pode conter o texto das suas mensagens, localizações precisas e detalhes dos nós. Leia-o antes de o partilhar publicamente, e partilhe-o em privado se tiver qualquer dúvida.

## Computador

A aplicação de computador não tem logcat do sistema, por isso o separador **Registos da aplicação** mostra a própria saída de registo capturada pela aplicação. A pesquisa, a filtragem e a exportação funcionam da mesma forma. As versões de produção capturam linhas Info, Warn e Error; as linhas Verbose e Debug só aparecem nas versões de desenvolvimento.

## Temas relacionados

- [Ajuda e documentação na aplicação](help-and-docs) — ler esta documentação offline dentro da aplicação
- [Ligações](connections) — se o problema for ligar-se ao nó para começar
