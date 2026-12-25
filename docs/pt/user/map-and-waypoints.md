---
title: Mapa e waypoints
parent: Manual do Utilizador
nav_order: 6
last_updated: 2026-12-22
description: Veja as posições dos nós no mapa, crie e partilhe waypoints, faça a gestão das camadas do mapa, o Planeador de locais e os levantamentos de sinal, e controle a partilha de posição e a privacidade.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Mapa e waypoints

O ecrã do Mapa mostra as posições geográficas dos nós da sua rede, juntamente com os waypoints partilhados.

Na aplicação web, o mapa, os mapas dos nós, os percursos, o mapa de traceroute e o mapa de descoberta funcionam com o MapLibre, e o [Planeador de locais](#planeador-de-locais) e as [camadas do mapa](#camadas-do-mapa) também funcionam aí. Os ficheiros importados e as estimativas de cobertura duram até recarregar ou fechar o separador do navegador, e os ficheiros `.kmz` não podem ser importados. Os mapas offline e os descarregamentos de terreno só existem nas aplicações Android e de computador.

## Vista do mapa

O mapa mostra:
- **Posições dos nós** — marcadores coloridos para cada nó que comunica a localização
- **Waypoints** — pontos de interesse partilhados
- **A sua posição** — a sua localização GPS atual

### Marcadores dos nós

Cada nó que comunica uma posição aparece como um marcador de **chip de nó** com o nome curto do nó. O chip tem a cor da identidade própria do nó (uma cor estável derivada do seu número de nó) — o mesmo chip usado na lista de nós, por isso um nó tem o mesmo aspeto em todo o lado. A cor do marcador **não** indica se o nó está online ou offline. Quando a posição de um nó se atualiza em direto, o marcador pulsa brevemente. Tocar num chip abre os detalhes desse nó.

### Controlos do mapa

- **Zoom** — com um gesto de pinça ou com os botões +/-
- **Deslocar** — arraste para explorar
- **Centrar** — toque no botão de localização para seguir a sua posição
- **Toque num nó** — toque num marcador de nó para ver os detalhes

A barra de ferramentas flutuante dá acesso rápido à bússola, aos seletores de tipo de mapa e de camadas, aos filtros de nós, ao Planeador de locais e ao registo de localização. Toque na bússola para voltar a orientar o mapa com o norte para cima, ou toque no botão de localização para seguir a sua posição atual. Enquanto o mapa o segue, a bússola passa a ligar e desligar o bloqueio de orientação, para que o mapa rode com o telemóvel. Nas versões **Google Play** junta-se a elas um botão de atualização enquanto estiver visível uma camada de rede; nas versões **FOSS** e **Computador**, atualize uma camada de rede a partir da sua própria linha na folha de camadas.

![Barra de ferramentas flutuante do mapa com bússola, filtro, atualização e controlos de localização](../../assets/screenshots/map_controls_overlay.png)

### Filtrar o mapa

Toque no botão de filtro na barra de ferramentas flutuante para abrir **Filtrar mapa**. **Apresentação** controla o que é desenhado: **Só favoritos**, **Mostrar waypoints**, **Mostrar círculos de precisão** e um cursor que oculta os nós dos quais não se ouve nada há algum tempo. **Funções dos nós** é um chip por função de equipamento, mais **Todos** para mostrar todas as funções; um chip selecionado significa que essa função é mostrada. **Nós** restringe ainda mais o conjunto com **Ocultar nós offline**, **Mostrar só nós diretos**, **Só assinados**, **Só encriptados**, **Excluir MQTT**, **Mostrar nós ignorados** e **Incluir desconhecidos** — as mesmas regras dos [filtros da lista de nós](nodes).

Um ponto no botão de filtro significa que pelo menos um filtro está a ocultar nós — verifique-o antes de concluir que a rede está calma. Desligar **Mostrar waypoints** oculta todos os waypoints, incluindo os seus. **Mostrar nós ignorados** acrescenta-os ao mapa em vez de mostrar apenas eles — ao contrário do **Mostrar só nós ignorados** da lista de nós.

## Vista de rede em RA

A vista de rede desenha os nós e os waypoints sobre a câmara do telemóvel, cada um na direção e à altura em que se encontra, com a sua distância e a idade da sua posição. Precisa de uma câmara traseira e de um sensor de orientação, por isso só aparece em telemóveis Android que tenham ambos, tanto nas versões Google Play como FOSS. Não está disponível no Computador. Ao abrir, pede acesso à câmara e depois à localização.

Toque no botão da vista de rede (**Abrir vista de rede**) entre os botões do mapa, ao lado do planeador, para ver a rede inteira. A vista abre primeiro como **panorama do terreno**: o horizonte em todas as direções, visto a partir do sítio onde está o seu nó (a sua posição e altura), com os nós colocados contra ele. Muda o local com o botão "De": o seu nó (a predefinição), este telemóvel, outro nó qualquer com posição, ou uma posição escrita à mão. A altura da antena é por predefinição calculada a partir da altitude do nó ("Do nó") e pode ser definida à mão (2, 5, 10, 20, 30 m). Os nós são desenhados como no mapa (um distintivo colorido com o nome curto) com um contorno **verde** quando estão acima da crista à sua frente e **vermelho** quando uma crista os esconde. Arraste para rodar a vista, escolha o alcance do terreno (2, 5, 15, 25, 40, 80 ou 100 km; só carrega terreno) e, à parte, "Nós até" (25, 50, 100, 200, 500 ou 1000 km; 100 km por predefinição; os nós para lá do alcance do terreno continuam a ser desenhados e só são escondidos por colinas dentro do terreno carregado), e toque num nó para abrir os seus detalhes. "Opções" define a altura das antenas dos nós mostrados, o fator de horizonte de rádio (4/3, ou 1 para um horizonte puramente geométrico), o campo de visão (60°–360°), e mostrar apenas os nós à vista e os nomes. Em "Opções" pode também ligar **Edifícios** (desligado por predefinição): o horizonte passa a incluir os edifícios do OpenStreetMap. Descarrega-os uma vez ("Descarregar edifícios", à volta do rádio ligado: todos os edifícios até 15 km, só os altos — oito pisos ou 20 m ou mais — a 25, 50 ou 100 km) e são lidos a partir do dispositivo, por isso abrir o panorama continua rápido; "Apagar edifícios guardados" remove-os. É apenas geometria: um nó à vista pode continuar fora do alcance do rádio, o que quem decide é o perfil de ligação no planeador. O terreno vem da mesma fonte que o planeador (é preciso Internet) e o método vem da vista de Horizonte do MeshRF (GPL-3.0). O ícone da câmara no topo muda para a vista de câmara descrita abaixo, e voltar da câmara regressa ao panorama. Um percurso ou um traceroute abre-se diretamente na vista de câmara. A vista é filtrada pelas mesmas definições de **Filtrar mapa** do mapa. O menu de toque e manter premido da lista de nós, a página de detalhes de um nó, a sua folha de bússola, o seu registo de posições e um mapa de traceroute também abrem a vista. Aberta a partir de um nó, mostra apenas esse nó, mais o percurso ou a rota de onde veio. O panorama roda com o telemóvel (botão **Bússola**; tocar na vista desliga a bússola para que possa olhar à volta com a mão). O botão **Mover** mostra o mesmo mapa do principal (mapa de base, zoom, nós como distintivos coloridos) com uma cruz ao centro: mova-a e largue, e o panorama é redesenhado a partir do novo sítio, em qualquer ponto da área (**Voltar ao meu nó** repõe o local predefinido). O interruptor **Só favoritos** em "Opções" mostra apenas os nós favoritos. Os nós que não comunicam uma posição exata recebem **círculos de precisão**: um círculo no chão no mapa de movimento, uma elipse do tamanho da incerteza no panorama; desligue-os em "Opções". O alcance, as alturas das antenas, o fator de horizonte de rádio e o alcance dos nós ficam lembrados. A vista usa as mesmas cores do resto da aplicação. Em "Opções" há também o **Terreno offline**: o botão "Guardar terreno" guarda no dispositivo o terreno à volta do sítio de onde olha, para todos os alcances até ao escolhido em "Quanto terreno guardar" (2, 5, 15, 25, 40, 80 ou 100 km; 100 km por predefinição) (ocupa entre cerca de dez e algumas dezenas de MB, e o tamanho é mostrado). O terreno guardado funciona sem Internet, e tanto o panorama como o planeador de ligações o usam; "Apagar terreno guardado" remove-o. O aspeto do terreno (cristas suavizadas, névoa nos vales, textura de rocha, florestas, luz quente de sol baixo) depende da definição **Qualidade do panorama** em "Mais opções": _Automática_ (predefinição: começa na melhor e desce sozinha quando a imagem se torna irregular), _Melhor_, _Muito boa_ ou _Boa_ (leve). Uma escolha manual desliga o modo automático. As cristas têm um gradiente de vidro com um contorno claro; a textura de rocha e de floresta (grão e floresta escura nas encostas) é ativada à parte pela definição **Textura de rocha e floresta** (desligada por predefinição).

- **Toque** num nó para abrir a sua página de detalhes, ou num waypoint para abrir a sua informação.
- **Toque e mantenha premido** um nó ou um waypoint para o encontrar. A vista indica quanto rodar e inclinar, o telemóvel dá cliques à medida que se aproxima, e pulsa quando estiver no alvo.
- Um nó cuja incerteza de posição cobre o seu próprio sítio não tem direção útil, por isso vai para o radar no fundo. Aponte o telemóvel para baixo para aumentar o radar.
- As geocercas dos waypoints são desenhadas em contorno, e a vista indica quando está dentro de uma.
- As sessões de [levantamento de sinal](#levantamento-de-sinal) mostradas no mapa são pintadas no chão à sua volta, com as mesmas cores, até cerca de 300 m. Enquanto um levantamento regista, a vista indica-o com a sua contagem de leituras, para que possa percorrer um trajeto e ver a cobertura a preencher-se.

Quando a posição do telemóvel não tem altitude, os alvos ficam ao seu nível e a vista indica que a elevação é aproximada. Sem acesso à câmara, ou quando o telemóvel está demasiado quente, a vista continua como bússola.

## Waypoints

Os waypoints são pontos de interesse partilhados, visíveis para todos na sua rede.

### Criar um waypoint

O seu nó tem de estar ligado — o mapa ignora um toque e manter premido enquanto não estiver, porque guardar um waypoint significa difundi-lo.

1. Toque e mantenha premido o mapa no local desejado.
2. Escreva um nome e uma descrição opcional.
3. Escolha um ícone/emoji para o waypoint.
4. Toque em **Enviar** para o partilhar com a rede.

Os waypoints são sempre difundidos para toda a rede no canal principal. Ao contrário de uma mensagem, um waypoint não pode ser dirigido a um só canal nem enviado como mensagem direta.

### Propriedades do waypoint

| Propriedade | Descrição |
|----------|-------------|
| Nome | Identificador curto (máximo 29 caracteres) |
| Descrição | Descrição opcional mais longa |
| Ícone | Emoji de marcação visual no mapa |
| Bloqueado | Se estiver bloqueado, só o criador o pode editar ou apagar |
| Expiração | Data e hora opcionais de remoção automática |
| Geocerca | Área opcional de alerta de entrada/saída — veja [Geocercas de waypoints](#geocercas-de-waypoints) |

### Expiração do waypoint

Um waypoint fica até ser apagado, a não ser que ligue **Expira** no editor de waypoints. O interruptor define a expiração para daqui a oito horas; altere-a com os seletores **Data** e **Hora**. Quando esse momento passa, o waypoint é removido, o que serve marcadores temporários como pontos de encontro, perigos ou locais de reunião.

Os waypoints expirados são ocultados automaticamente do mapa para não sobrecarregar o ecrã. A contagem para a expiração baseia-se na data e hora absolutas que escolheu, e não numa duração contada desde a criação ou a receção do waypoint.

### Geocercas de waypoints

Qualquer waypoint pode também definir uma **geocerca** — uma área de alerta — para que você ou outros sejam avisados quando um nó entra nela ou sai dela:

1. Defina um **raio da geocerca** a partir dos chips predefinidos (ou **Desligada** para a desativar), ou toque em **Definir área no mapa** e depois no mapa, no ponto onde deve chegar o círculo em volta do pino (raio próprio).
2. Depois de definida uma região, ative **Avisar ao entrar** e/ou **Avisar ao sair**.
3. Opcionalmente, ative **Só favoritos** para limitar os alertas aos nós favoritos.

Como os waypoints (e as respetivas geocercas) são difundidos para toda a rede, só o **criador** é avisado por predefinição. Se outra pessoa lhe partilhar um waypoint com geocerca, a sua vista de detalhes oferece uma opção **Avisar-me das passagens** para também receber alertas de entrada e saída desse waypoint.

### Gerir waypoints

- Toque num waypoint para ver o seu nome, descrição e raio da geocerca. Nas versões **Google Play**, o primeiro toque abre o balão de informação do marcador — toque no balão para abrir o próprio waypoint
- **Os waypoints bloqueados** só podem ser alterados na rede pelo nó que os bloqueou
- Os waypoints desbloqueados podem ser editados por qualquer membro da rede enquanto estiver ligado a um nó — guardar volta a difundir o waypoint
- Confirmar um apagamento remove a sua própria cópia. Para o remover também do mapa de todos os outros, selecione **Apagar para todos** no diálogo de apagar; essa caixa só aparece para um waypoint que pode alterar (desbloqueado, ou bloqueado por si) e só enquanto estiver ligado

## Camadas do mapa

Toque no ícone de camadas no mapa para abrir **Gerir camadas do mapa**. Importa as suas próprias sobreposições nos formatos `.kml`, `.kmz` ou GeoJSON, incluindo sobreposições terrestres KMZ (imagens georreferenciadas, como mapas topográficos ou aéreos exportados), que se estendem até aos limites indicados. Adicione uma escolhendo um ficheiro com **Adicionar camada**, abrindo um ficheiro com a MT_SW, ou partilhando-o para a aplicação a partir de outra aplicação. Um ficheiro aberto ou partilhado desta forma é recusado se tiver mais de 50 MB (10 MB para GeoJSON). **Adicionar camada de rede** pede, em vez disso, um nome e um URL `https://` que aponte para um ficheiro KML ou GeoJSON (`http://` também funciona no Computador, mas no Android só para `localhost`); essa camada tem depois o seu próprio botão de atualização na folha. A folha desloca-se como uma única página, por isso a lista de camadas continua acessível mesmo com uma longa lista de regiões descarregadas. Nas versões **Google Play**, o botão de atualização da barra de ferramentas volta a obter de uma só vez todas as camadas de rede visíveis.

O tamanho de uma camada é limitado para proteger a memória: uma camada GeoJSON com mais de 10 MB e uma KML ou KMZ com mais de 50 MB são recusadas na importação e não são desenhadas, e um ficheiro `.json` que não seja GeoJSON é recusado. Nas versões **Google Play**, uma camada com mais detalhe do que o mapa consegue desenhar fica por desenhar, e uma mensagem indica o nome da camada.

As camadas importadas aparecem numa lista com um interruptor para mostrar/ocultar cada uma e uma opção para a remover. Cada camada — importada ou sobreposição incorporada — tem o seu próprio cursor de opacidade enquanto estiver ligada, para que uma sobreposição possa ser desvanecida em vez de apenas desligada. Isto funciona na versão Google Play, na versão FOSS e no **Computador**, que partilha a mesma loja de camadas e o mesmo seletor de ficheiros.

### Planeador de locais

O **Planeador de locais** estima a cobertura RF de um transmissor e desenha-a no mapa como uma sobreposição codificada por cores. Abra-o a partir do botão do Planeador de locais na barra de ferramentas do mapa, ou a partir da página de detalhes de um nó com **Estimar cobertura** (mostrado apenas para nós com posição conhecida). O formulário tem quatro secções:

- **Local / Transmissor**: nome, latitude e longitude, **Potência TX (W)**, **Frequência (MHz)**, **Altura da antena (m)** e **Ganho da antena (dBi)**. Chips como **Usar a localização atual do nó** e **Usar o centro do mapa** preenchem as coordenadas.
- **Recetor**: **Sensibilidade do recetor (dBm)** e **Altura do recetor (m)**.
- **Opções de simulação**: **Alcance máximo (km)**, de 1 a 150.
- **Apresentação**: **Paleta de cores**.

Toque em **Estimar cobertura** para o executar. A aplicação calcula a estimativa ela própria, usando o modelo de propagação ITU-R P.1812 sobre o terreno Mapterhorn, tanto nas versões Google Play, FOSS e Computador como na aplicação web. O terreno descarrega-se na primeira vez que se estima uma área, por isso esse passo precisa de ligação à rede; se falhar, o formulário volta com uma nota a pedir que verifique a ligação. A estimativa concluída é acrescentada em **Gerir camadas do mapa** como camada de estimativa de cobertura, e o mapa desloca-se até ela.

### Levantamento de sinal

O Planeador de locais prevê a cobertura; o **Levantamento de sinal** mede-a. Ative **Registar** na parte inferior da folha de camadas e depois ande ou conduza com o seu rádio. Cada pacote que o rádio ouve por LoRa é registado com a sua intensidade de sinal (RSSI e SNR) e a localização do seu telemóvel nesse momento. O levantamento apenas escuta: não envia nada para a rede.

![Controlos do levantamento de sinal a registar uma sessão, com a legenda de cores, o interruptor de mapa de calor e duas sessões listadas](../../assets/screenshots/map_signal_survey.png)

Cada vez que liga **Registar** começa uma nova sessão, e desligá-lo termina-a. A sessão desenha-se no mapa à medida que regista: quadrados coloridos ao longo do seu percurso, cada um representando a leitura mais clara feita dentro dele. Os quadrados têm cerca de 50 m à escala da rua e crescem à medida que afasta o zoom, para que um levantamento continue visível à escala da cidade.

- **As cores** avaliam o melhor SNR do quadrado contra a predefinição do modem em que a sessão foi registada, a mesma avaliação usada pelo medidor de sinal: verde é bom, amarelo razoável, laranja mau, e vermelho demasiado fraco para confiar. Veja [Como funciona o medidor de sinal](signal-meter).
- **Toque num quadrado** para ver o seu SNR e RSSI, quantas leituras contém, quantos nós foram ouvidos ali, e quando chegou a última. Linhas partem do quadrado até cada nó ouvido ali diretamente, na cor do sinal desse nó, para ver que nó cobre que rua. Uma linha termina onde o nó comunica a sua posição, com a precisão que partilha; um nó que não partilha posição não recebe linha.
- **Mostrar como mapa de calor** troca os quadrados por um brilho suave nas mesmas cores. Cada cor brilha onde o percurso passou por quadrados dessa avaliação, por isso um sítio onde esteve parado muito tempo não brilha mais do que um por onde apenas passou de carro. Os quadrados não podem ser tocados enquanto o mapa de calor estiver ativo.
- **No [modo de vista de rede em RA](#vista-de-rede-em-ra)** as sessões visíveis são pintadas no chão à sua volta.
- **As sessões** são listadas por baixo do interruptor, das mais recentes para as mais antigas. O olho mostra ou oculta uma sessão no mapa, o botão de descarregar exporta as suas leituras como CSV para um ficheiro que escolher, e o caixote do lixo apaga-a.

O registo fica desligado até o ligar, e mantém-se ligado até o desligar ou a aplicação fechar, por isso continua a usar a localização enquanto a aplicação corre em segundo plano. As leituras são guardadas por rádio. Ficam no seu dispositivo a não ser que as exporte, e estão incluídas numa cópia de segurança da base de dados. Uma leitura é colocada onde está o rádio: pelo próprio GPS do rádio enquanto a sua última correção tiver menos de 15 segundos, caso contrário pela correção do seu telemóvel se tiver menos de 15 segundos e precisão de 50 m, ou se não indicar precisão nenhuma. Um rádio com posição fixa, ou um GPS que indique que está parado, é colocado nessa posição. Para um rádio ligado pela rede, a localização do telemóvel só é usada enquanto o rádio não comunicar posição própria, porque o rádio pode estar noutro sítio. Sem nenhuma das duas, nada é registado; a linha por baixo de **Registar** diz o que falta, com um botão para dar acesso ou abrir as definições de localização. O registo também fica em pausa enquanto nenhum rádio estiver ligado e durante os primeiros 15 segundos após a ligação. O levantamento de sinal funciona no Android, no iPhone/iPad e no computador. Um computador não tem localização própria, por isso usa apenas a posição GPS do rádio ligado; até o rádio comunicar uma, a linha por baixo de **Registar** indica que está a aguardá-la.

## Partilha de posição

### Ativar a partilha de posição

O seu nó partilha a sua posição GPS com base em:
- **Intervalo de difusão** — partilha a posição num temporizador fixo
- **Posição inteligente** — partilha apenas depois de se ter deslocado o suficiente; **Intervalo mínimo** define o intervalo mais curto entre difusões e **Distância mínima** o quanto tem de se deslocar
- **Posição fixa** — publica uma latitude, longitude e altitude que introduz à mão, em vez da leitura do GPS
- **Modo GPS** — **Ativado**, **Desativado** ou **Não presente** neste equipamento; oferecido apenas enquanto a **Posição fixa** estiver desligada

Configure o comportamento da posição em **Definições → Configuração do dispositivo → Posição**; guardar reinicia o nó. Sem ligação, o ecrã abre em modo de leitura, com um aviso para ligar antes de alterar seja o que for. Para a lista completa de campos, veja [Definições — Rádio e utilizador](settings-radio-user).

### Considerações de privacidade

> 🔒 **Privacidade:** A posição é difundida para todos os nós do seu canal. Se não quiser que a sua localização seja partilhada, defina o **Modo GPS** como **Desativado**, ou use uma **Posição fixa** noutro sítio. Para continuar a partilhar uma posição sem se localizar com precisão, edite o canal em **Definições → Canais**, desligue **Localização precisa** e defina o cursor por baixo — o canal publica então uma área aproximada, mostrada como ± uma distância, em vez de um ponto exato. Um canal que não está encriptado de forma segura (uma chave de um byte, a chave predefinida, ou nenhuma chave no canal principal ou num secundário cujo principal seja uma destas) não pode transportar localização precisa: o interruptor fica desativado com "Não disponível num canal que não está encriptado de forma segura", e o cursor para em 15 bits.

## Fontes de mapa

Todas as versões oferecem um seletor de mapa de base na barra de ferramentas do mapa. As versões **Google Play** abrem nos tipos de mapa da própria Google; as versões **FOSS** e **Computador** abrem nos estilos vetoriais do MapLibre. Mais abaixo no seletor de mapa de base, as três oferecem os mesmos mapas de base em raster:

| Mapa de base | Notas |
| --- | --- |
| Normal / Satélite / Terreno / Híbrido | Só Google Play — os tipos de mapa da própria Google |
| Liberty | Predefinido no FOSS e no Computador. Mapa de ruas vetorial |
| Positron | Só FOSS e Computador. Mapa vetorial de baixo contraste; mantém os marcadores dos nós legíveis por cima |
| Dark | Só FOSS e Computador. Mapa vetorial adequado a temas escuros |
| OpenStreetMap | Tiles de ruas em raster clássico |
| OpenTopoMap | Topográfico em raster |
| USGS Topo / USGS Imagery | Apenas cobertura dos EUA |
| Esri Topo / Esri Imagery | Imagens topográficas e de satélite |

As sobreposições podem ser ligadas por cima de qualquer mapa de base, a partir da folha de camadas:

- **Radar meteorológico** — refletividade NOAA NEXRAD (cobertura dos EUA)
- **Sombreado de relevo** — relevo do terreno a partir de uma fonte de tiles em linha, só nas versões **FOSS** e **Computador**; o Google Play desenha o sombreado a partir do terreno offline descarregado. Útil para perceber porque falha uma ligação, já que o alcance do LoRa é limitado pelo terreno

### Adicionar a sua própria fonte de tiles

Qualquer endpoint de tiles XYZ pode ser adicionado como mapa de base, em todas as versões e no computador. Abra **Gerir fontes de tiles personalizadas** no fim do seletor de mapa de base e cole um modelo de URL com `{z}`, `{x}` e `{y}` — mais `{s}` se o fornecedor usar subdomínios rotativos. Por exemplo, um serviço cartográfico nacional:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

No **Android**, o modelo tem de usar `https://`; `http://` simples só funciona para `localhost`.

Os tiles ficam em cache no disco, por isso deslocar o mapa não volta a descarregar o que acabou de ver.

No **Android**, o mesmo ecrã também importa um arquivo `.mbtiles` local para uso totalmente offline.

Nas versões **FOSS**, selecione primeiro um mapa de base vetorial — Liberty, Positron ou Dark — porque um descarregamento é definido em relação a um estilo vetorial e **Iniciar descarregamento** fica desativado sobre um estilo raster. Enquadre no ecrã a área que quer, depois toque em **Iniciar descarregamento** na secção **Gestor de cache** da folha de camadas: isso cria um pacote em pausa que cobre o zoom atual e mais dois níveis de detalhe. Prima play na linha do pacote para descarregar. Enquanto a base de dados offline abre, a secção mostra uma barra de progresso. Se não puder ser aberta, a secção diz **Mapas offline não disponíveis neste dispositivo** e **Iniciar descarregamento** fica desativado. Se a área não puder ser guardada, a secção diz **Não foi possível guardar esta área para uso offline**.

Nas versões **Google Play**, a secção **Gestor offline** da folha de camadas descarrega as suas próprias regiões offline — água, estradas e limites administrativos extraídos do conjunto de dados público de mapa base Protomaps, desenhados diretamente como formas no mapa e não como tiles raster. Enquadre a área que quer, toque em **Iniciar descarregamento** e, quando terminar, ligue **Mostrar no mapa** para a desenhar. O interruptor fica desligado por predefinição, para que um descarregamento nunca tape o mapa ao vivo sem ser pedido. Sem rede, mostra também os nomes dos lugares e das massas de água visíveis. O **Computador** não tem descarregamentos de mapa de base offline, embora o terreno offline descrito a seguir funcione também lá.

### Terreno offline

O sombreado de relevo e as curvas de nível podem também ser descarregados para uso offline, para que uma área descarregada continue a mostrar porque falha uma ligação quando não há rede. Os dados do terreno vêm da Mapterhorn e são creditados no mapa. Nas versões **Google Play**, cada região descarregada na lista **Gestor offline** tem um botão **Descarregar terreno**. O terreno fica associado a essa região e partilha o seu limite de armazenamento, e uma área grande demais para o terreno pede que aproxime o zoom ou escolha uma região mais pequena. Depois de o terreno descarregado, o botão dá lugar aos interruptores **Sombreado de relevo** e **Curvas de nível**, ambos desligados até os ligar. O sombreado desenha-se com força total até um nível de zoom além do terreno mais detalhado descarregado para esse ponto, desvanece para metade da força a dois níveis e desaparece a três; as curvas de nível continuam a desenhar-se.
Nas versões **Google Play**, ligar o **Sombreado de relevo** oferece também **Sombrear vales**, desligado por predefinição, que escurece os vales e as gargantas pela pouca céu que veem, seja qual for a direção para onde estão voltados em relação à luz. Nas versões **FOSS** e **Computador**, a folha de camadas tem uma secção própria, **Terreno offline**: enquadre a área, toque em **Iniciar descarregamento**, e o sombreado e as curvas de nível passam a desenhar-se automaticamente a partir daí, sempre que a área descarregada estiver à vista.

### Modo offline

Aparece uma pastilha com **Offline — a mostrar dados de mapa em cache** sobre o mapa sempre que o dispositivo não tem ligação à rede. Nas versões **Google Play**, se tiver importado um arquivo `.mbtiles` local, o mapa muda automaticamente para ele no momento em que a rede cai — sem nenhum interruptor para lembrar — e volta quando se religar, desde que, entretanto, não tenha escolhido outro mapa de base por si. Nas versões **FOSS**, uma área offline descarregada continua a ser desenhada por si; a pastilha é apenas informativa. O **Computador** descarrega terreno offline mas não pacotes de mapa de base, por isso a pastilha também é apenas informativa aí.

## Tópicos relacionados

- [Nós](nodes) — veja e filtre a sua lista de nós
- [Métricas dos nós](node-metrics) — qualidade do sinal e histórico de posições de nós individuais
- [Descoberta de redes locais](discovery) — traceroute e informação de vizinhos para perceber a topologia da rede
- [Unidades e idioma](units-and-locale) — formatos de exibição de distâncias e coordenadas

## Camada de propagação

As definições das camadas do mapa têm uma secção **Propagação (previsão meteorológica)**: uma camada colorida mostra onde o tempo estende o alcance da sua banda de rádio. Tem uma escolha de tipo, um cursor de transparência, um cursor de horas (uma previsão de 24 horas) e atualização automática. Descrição: [Funcionalidades do MT_SW](mt-sw-features). Dados: Open-Meteo.com (CC BY 4.0). A previsão é descarregada por **áreas**: pode adicionar várias (até 8), mais pequenas, maiores, mais ou menos detalhadas (**Adicionar área para esta vista**, com escolha de detalhe: normal, detalhado, muito detalhado). As áreas podem sobrepor-se; quando isso acontece, desenha-se por cima a que tem a grelha mais fina. Cada área pode ter um nome (um campo de nome ao adicionar; as que não têm nome ficam "Área 1, 2…"), e com várias delas os seus contornos são desenhados no mapa. Cada área é removida separadamente com o seu botão de caixote, e **Atualizar todas as áreas** descarrega todas de uma vez, cada uma dentro dos seus próprios limites. As áreas ficam guardadas no dispositivo; a atualização automática atualiza-as todas em conjunto quando a previsão mais antiga tem algumas horas.
