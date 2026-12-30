---
title: Logs de depuração
parent: Guia do usuário
nav_order: 22
last_updated: 2026-12-27
description: Veja e exporte os logs de depuração do próprio aplicativo de dentro dele, e anexe uma captura a um relatório de erro para ajudar a diagnosticar problemas — sem precisar de adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Logs de depuração

Quando algo funciona mal, os logs de depuração do aplicativo são a coisa mais útil que você pode anexar a um relatório de erro. O MT_SW pode capturá-los **para você, de dentro do aplicativo** — você não precisa de `adb` nem de nenhuma ferramenta de computador para coletá-los.

Abra o **Painel de depuração** em **Configurações → Avançado → Painel de depuração**.

Se você estiver abrindo um relatório, exporte os seus logs (veja [Exportando](#exportando)) e anexe o arquivo `.txt` ao seu relatório: relate os erros do MT_SW por **Configurações → Relatar um erro ou ideia** (o nosso Discord, os grupos e a mesh); somente quando o erro também acontece no aplicativo original você pode relatá-lo no [rastreador de problemas do Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Uma captura de log que cubra o momento do problema transforma "não funciona" em algo que um desenvolvedor realmente consegue rastrear.

## As três abas

O Painel de depuração tem quatro abas (**Logs do dispositivo** é uma adição do MT_SW):

- **Pacotes** — o tráfego decodificado da mesh que o seu nó enviou e recebeu (mensagens no nível do protocolo). Útil para diagnosticar o comportamento da mesh e do roteamento.
- **Logs do app** — o log de diagnóstico do próprio aplicativo (o *logcat* do Android), incluindo avisos, erros e rastros de pilha do próprio aplicativo. Normalmente é isso que um relatório de erro precisa.
- **Logs do dispositivo** — logs ao vivo enviados pelo próprio rádio (o mesmo que na sua porta serial), com busca, cores por nível e exportação. Ative antes "Logs de depuração" nas configurações de segurança do dispositivo. Pelo Bluetooth funciona com qualquer firmware; pelo Wi-Fi e pelo USB, somente com o firmware MT_SW.
- **Espelho** — uma visão ao vivo da tela do nó conectado com controles remotos; veja [Espelho](#espelho).

As abas **Pacotes** e **Logs do app** têm cada uma o próprio botão de **exportar** e geram um arquivo próprio, então você pode pegar a que for relevante — ou as duas.

## Vendo os pacotes

A aba **Packets** lista cada pacote registrado; toque em um para expandi-lo, incluindo seu conteúdo decodificado quando houver. Abaixo do tipo, uma entrada mostra como o rádio estava conectado (**Bluetooth**, **Network**, **Serial** ou **Demo Mode**) e quando essa conexão começou, e **Replayed by the radio** em um pacote que o rádio ouviu antes de o app se conectar. Entradas registradas por uma versão anterior à 2.8.7 não mostram isso.

- **Busca** — digite em **Pesquisar nos logs…** para destacar as ocorrências, e avance entre elas com as setas.
- **Filtros** — adicione os seus próprios filtros de texto, ou escolha entre **Filtros predefinidos**: o ID do seu nó, o endereço de transmissão `!ffffffff`, `decoded`, a data de hoje e cada nome de porta. A opção de correspondência alterna entre corresponder a qualquer filtro ou a todos eles.
- **Settings** (Configurações) — o ícone de engrenagem mostra **Packet log** (Log de pacotes): de uma hora a um ano, **Keep forever** (Manter para sempre) ou **Don't store** (Não armazenar). Esta última apaga, depois de confirmar, os pacotes salvos de todos os rádios e não salva nenhum novo. Escolher um período de novo liga o log outra vez. Gráficos de nós, trilhas de posição e traceroutes são feitos a partir deste log.
- **Clear Logs** (Limpar logs) — o ícone de lixeira apaga, depois de confirmar, os pacotes salvos de todos os rádios. Novos pacotes continuam sendo salvos.

Nos apps para Android e desktop, cada rádio tem seu próprio log de pacotes. **Clear Logs** e **Don't store** limpam todos. Um período menor se aplica de imediato ao rádio que você está usando, e ao log de outro rádio em cerca de uma hora depois de trocar para ele.

## Vendo os logs do app

A aba **Logs do app** mostra as linhas de log mais recentes **somente deste aplicativo** — nunca de outros aplicativos do seu celular.

- **Busca** — digite na caixa de busca para filtrar as linhas correspondentes.
- **Filtro de nível** — os chips **V / D / I / W / E** ligam e desligam as linhas Verbose, Debug, Info, Warn e Error. Toque em um nível para ocultá-lo; toque de novo para mostrá-lo. Linhas Fatal são sempre exibidas.
- **Atualizar** — o ícone de atualizar relê os logs mais recentes.

Linhas de erro e de aviso ganham cor, para que os problemas se destaquem.

## Espelho

A aba **Espelho** mostra a tela do nó conectado. Ela diz **Não conectado a um dispositivo.** sem conexão, e **O espelhamento de tela precisa de firmware mais novo** quando o nó não informa um display; o direcional continua enviando teclas nesse caso.

- **Espelho desligado / Espelhando** — a chave transmite a tela continuamente, e **Atualizar** busca um quadro. Em um display e-ink, prefira **Atualizar**, pois a tela demora a atualizar.
- **Direcional** — as setas, **OK** e **Voltar** pressionam os botões do nó.
- **Teclado** — o chip **Teclado** captura as teclas: as setas navegam, Enter é OK, Esc é voltar, e o texto digitado chega ao nó. Em um nó sem painel de toque, tocar na tela espelhada também alterna o teclado. Em um nó com toque, um toque ou toque e segure na imagem envia um toque, e um deslize envia uma direção.

O espelhamento para quando você sai da aba, e os controles ficam desligados em um nó gerenciado.

O espelhamento exige firmware mais novo que 2.8.2 em um nó que roda o BaseUI. Nós com InkHUD não podem ser espelhados, e nós com Meshtastic UI (MUI) só quando o firmware foi compilado com espelhamento MUI, o que nenhuma versão habilita, e somente em placas que também conseguem rodar o BaseUI. Um nó MUI transmite para uma conexão por vez, então um segundo aplicativo não recebe imagem até o primeiro parar.

## Exportando

Toque no ícone de **download** para salvar os logs atuais em um arquivo. O aplicativo mostra primeiro um aviso sobre o que o arquivo contém — confirme e depois escolha onde o arquivo vai pelo seletor de arquivos do sistema. O arquivo recebe um nome com data e hora (por exemplo `meshtastic_logcat_20260701_143312.txt`), para que exportações repetidas nunca se sobrescrevam. O mesmo aviso protege a exportação da aba **Pacotes**. Depois do aviso, o aplicativo pede o formato: texto ou JSON (os mesmos dados, sem chaves e senhas, em forma estruturada), para os logs de pacotes, os logs do dispositivo e o logcat.

Um log de pacotes grande demora para salvar. Se uma exportação de **Packets** parar no meio, o arquivo termina com **Export stopped early: older entries are missing** (Exportação interrompida cedo: faltam entradas antigas). Exporte de novo para obter o log inteiro.

Anexe esse arquivo ao seu relatório (veja acima para onde enviá-lo).

> 🔒 **Privacidade:** As exportações **ocultam automaticamente** chaves privadas, chaves de administrador, senhas de sessão e PSKs de canal, e suprimem os bytes brutos dos pacotes. Todo o resto permanece — o arquivo pode conter o texto das suas mensagens, localizações precisas e detalhes dos nós. Leia antes de compartilhar publicamente, e compartilhe em particular se tiver qualquer dúvida.

## Computador

O aplicativo de computador não tem logcat do sistema, então a aba **Logs do app** mostra a saída de log capturada pelo próprio aplicativo. Busca, filtragem e exportação funcionam da mesma forma. As versões de lançamento capturam linhas Info, Warn e Error; linhas Verbose e Debug aparecem somente nas versões de desenvolvimento.

## Tópicos relacionados

- [Ajuda e documentação no app](help-and-docs) — ler esta documentação offline, dentro do aplicativo
- [Conexões](connections) — se o problema for conseguir conectar-se ao seu nó
