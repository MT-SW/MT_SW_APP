---
title: Mapa e waypoints
parent: Guia do usuário
nav_order: 6
last_updated: 2026-12-22
description: Veja as posições dos nós no mapa, crie e compartilhe waypoints, gerencie camadas do mapa, o Planejador de site e levantamentos de sinal, e controle o compartilhamento de posição e a privacidade.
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

A tela do Mapa mostra as posições geográficas dos nós da sua malha, junto com os waypoints compartilhados.

Na versão web, o mapa, os mapas dos nós, as trilhas, o mapa de traceroute e o mapa de descoberta funcionam com MapLibre, e o [Planejador de site](#planejador-de-site) e as [camadas do mapa](#camadas-do-mapa) também funcionam ali. Arquivos importados e estimativas de cobertura duram até você recarregar ou fechar a aba do navegador, e arquivos `.kmz` não podem ser importados. Mapas offline e downloads de terreno existem apenas nos aplicativos Android e de computador.

## Visão do mapa

O mapa mostra:
- **Posições dos nós** — marcadores coloridos para cada nó que informa localização
- **Waypoints** — pontos de interesse compartilhados
- **Sua posição** — sua localização GPS atual

### Marcadores de nó

Cada nó que informa uma posição aparece como um marcador de **chip de nó** com o nome curto do nó. O chip é colorido pela cor de identidade do próprio nó (uma cor estável derivada do número do nó) — o mesmo chip usado na lista de nós, então um nó tem a mesma aparência em todo lugar. A cor do marcador **não** indica se o nó está online ou offline. Quando a posição de um nó é atualizada ao vivo, o marcador pulsa brevemente. Tocar em um chip abre os detalhes desse nó.

### Controles do mapa

- **Zoom** — pinça ou use os botões +/-
- **Mover** — arraste para explorar
- **Centralizar** — toque no botão de localização para seguir a sua posição
- **Toque no nó** — toque em um marcador de nó para ver os detalhes

A barra de ferramentas flutuante dá acesso rápido à bússola, aos seletores de tipo de mapa e de camadas, aos filtros de nós, ao Planejador de site e ao rastreamento de localização. Toque na bússola para reorientar o mapa com o norte para cima, ou no botão de localização para seguir a sua posição atual. Enquanto o mapa segue você, a bússola liga e desliga o bloqueio de rumo, para que o mapa gire junto com o celular. Nas versões **Google Play**, um botão de atualizar se junta a eles enquanto uma camada de rede está sendo exibida; nas versões **FOSS** e **Computador**, atualize uma camada de rede pela própria linha dela na folha de camadas.

![Barra de ferramentas flutuante do mapa com bússola, filtro, atualizar e localização](../../assets/screenshots/map_controls_overlay.png)

### Filtrar o mapa

Toque no botão de filtro na barra de ferramentas flutuante para abrir **Filtrar mapa**. **Exibição** controla o que é desenhado: **Só favoritos**, **Mostrar waypoints**, **Mostrar círculos de precisão** e um controle deslizante que oculta nós que não foram ouvidos recentemente. **Funções dos nós** é um chip por função de dispositivo, mais **Todos** para mostrar todas as funções; um chip selecionado significa que aquela função é mostrada. **Nós** restringe ainda mais o conjunto com **Ocultar nós offline**, **Mostrar só nós diretos**, **Só assinados**, **Só criptografados**, **Excluir MQTT**, **Mostrar nós ignorados** e **Incluir desconhecidos** — as mesmas regras dos [filtros da lista de nós](nodes).

Um ponto no botão de filtro significa que pelo menos um filtro está ocultando nós — verifique antes de concluir que a malha está silenciosa. Desligar **Mostrar waypoints** oculta todos os waypoints, inclusive os seus. **Mostrar nós ignorados** os acrescenta ao mapa em vez de mostrar apenas eles — ao contrário de **Mostrar apenas nós ignorados** na lista de nós.

## Visão AR da malha

A visão da malha desenha nós e waypoints sobre a câmera do celular, cada um na direção e na altura em que está, com a distância e a idade da posição. Ela precisa de uma câmera traseira e de um sensor de orientação, então aparece somente em celulares Android que tenham os dois, nas versões Google Play e FOSS. Não está disponível no computador. Ao abrir, ela pede acesso à câmera e depois à localização.

Toque no botão da visão da malha (**Abrir visão da malha**) entre os botões do mapa, ao lado do planejador, para ver a malha inteira. A visão abre primeiro como **panorama do terreno**: o horizonte em todas as direções, visto do lugar onde o seu nó está (posição e altura), com os nós posicionados contra ele. Você muda o lugar com o botão "De": o seu nó (o padrão), este celular, qualquer outro nó com posição, ou uma posição digitada à mão. A altura da antena é calculada por padrão a partir da altitude do nó ("Do nó") e pode ser ajustada à mão (2, 5, 10, 20, 30 m). Os nós são desenhados como no mapa (um selo colorido com o nome curto) com um contorno **verde** quando estão acima da crista à frente deles e **vermelho** quando uma crista os esconde. Arraste para girar a visão, escolha o alcance do terreno (2, 5, 15, 25, 40, 80 ou 100 km; ele só carrega o terreno) e, em separado, "Nós até" (25, 50, 100, 200, 500 ou 1000 km; 100 km por padrão; nós além do alcance do terreno continuam desenhados e só são escondidos por colinas dentro do terreno carregado), e toque em um nó para abrir os detalhes. "Opções" define a altura das antenas dos nós mostrados, o fator de horizonte de rádio (4/3, ou 1 para um puramente geométrico), o campo de visão (60°–360°), e mostrar apenas os nós à vista e os nomes. Em "Opções" você também pode ligar **Edifícios** (desligado por padrão): a linha do horizonte é elevada pelos edifícios do OpenStreetMap. Você os baixa uma vez ("Baixar edifícios", em torno do rádio conectado: todos os edifícios até 15 km, só os altos — oito andares ou 20 m ou mais — em 25, 50 ou 100 km) e eles são lidos do aparelho, então abrir o panorama continua rápido; "Apagar edifícios salvos" os remove. É apenas geometria: um nó à vista ainda pode estar fora do alcance de rádio, o que é decidido pelo perfil de enlace no planejador. O terreno vem da mesma fonte do planejador (é preciso internet) e o método vem da visão Horizon do MeshRF (GPL-3.0). O ícone de câmera no topo alterna para a visão da câmera descrita abaixo, e voltar da câmera retorna ao panorama. Uma trilha ou um traceroute abre direto na visão da câmera. A visão é filtrada pelas mesmas configurações de **Filtrar mapa** do mapa. O menu de toque e segure da lista de nós, a página de detalhes de um nó, a sua folha de bússola, o seu registro de posições e um mapa de traceroute também abrem a visão. Aberta a partir de um nó, ela mostra só esse nó, além da trilha ou rota de onde você veio. O panorama gira com o celular (o botão **Bússola**; tocar na visão desliga a bússola para você olhar em volta com a mão). O botão **Mover** mostra o mesmo mapa do principal (mapa base, zoom, nós como selos coloridos) com uma cruz no meio: mova-a e solte, e o panorama é redesenhado a partir do novo lugar, em qualquer ponto da área (**Voltar ao meu nó** restaura o lugar padrão). A chave **Só favoritos** em "Opções" mostra apenas os nós favoritos. Nós que não informam posição exata recebem **círculos de precisão**: um círculo no solo no mapa de movimento, uma elipse do tamanho da dúvida no panorama; desligue-os em "Opções". O alcance, as alturas das antenas, o fator de horizonte de rádio e o alcance dos nós são lembrados. A visão usa as mesmas cores do resto do aplicativo. Em "Opções" também há **Terreno offline**: o botão "Salvar terreno" salva no aparelho o terreno ao redor do lugar de onde você olha, para cada alcance até o escolhido em "Quanto terreno salvar" (2, 5, 15, 25, 40, 80 ou 100 km; 100 km por padrão) (ocupa de cerca de dez a algumas dezenas de MB, e o tamanho é mostrado). O terreno salvo funciona sem internet, e o panorama e o planejador de enlace o usam; "Apagar terreno salvo" o remove. A aparência do terreno (cristas suavizadas, névoa de vale, textura de rocha, florestas, luz quente de sol baixo) depende da configuração **Qualidade do panorama** em "Mais opções": _Automática_ (padrão: começa no melhor e reduz sozinha quando a imagem trava), _Melhor_, _Muito boa_ ou _Boa_ (leve). Uma escolha manual desliga o modo automático. As cristas têm um gradiente de vidro com contorno claro; a textura de rocha e floresta (grão e mata escura nas encostas) é ativada separadamente pela configuração **Textura de rocha e floresta** (desligada por padrão).

- **Toque** em um nó para abrir a página de detalhes, ou em um waypoint para abrir as suas informações.
- **Toque e segure** um nó ou waypoint para encontrá-lo. A visão diz quanto girar e inclinar, o celular emite cliques conforme você se aproxima, e pulsa uma vez quando você está no alvo.
- Um nó cuja incerteza de posição cobre o seu próprio ponto não tem direção útil, então vai para o radar na parte de baixo. Aponte o celular para baixo para ampliar o radar.
- Cercas geográficas de waypoints aparecem com contorno, e a visão avisa quando você está dentro de uma.
- As sessões de [levantamento de sinal](#levantamento-de-sinal) mostradas no mapa são pintadas no chão ao seu redor, nas mesmas cores, até cerca de 300 m. Enquanto um levantamento grava, a visão informa isso com a contagem de leituras, para que você possa caminhar por uma rota e ver a cobertura ser preenchida.

Quando a posição do celular não tem altitude, os alvos ficam no nível de você e a visão informa que a elevação é aproximada. Sem acesso à câmera, ou enquanto o celular está quente demais, a visão continua como uma bússola.

## Waypoints

Waypoints são pontos de interesse compartilhados, visíveis para todos na sua malha.

### Criar um waypoint

O seu nó precisa estar conectado — o mapa ignora um toque e segure enquanto ele não estiver, porque salvar um waypoint significa transmiti-lo.

1. Toque e segure o mapa no local desejado.
2. Digite um nome e uma descrição opcional.
3. Escolha um ícone/emoji para o waypoint.
4. Toque em **Enviar** para compartilhar com a malha.

Waypoints são sempre transmitidos para a malha inteira no canal principal. Diferente de uma mensagem, um waypoint não pode ser endereçado a um canal nem enviado como mensagem direta.

### Propriedades do waypoint

| Propriedade | Descrição |
|----------|-------------|
| Nome | Identificador curto (máximo de 29 caracteres) |
| Descrição | Descrição longa opcional |
| Ícone | Emoji de marcação visual no mapa |
| Bloqueado | Se bloqueado, só o criador pode editar ou apagar |
| Validade | Data e hora opcionais de remoção automática |
| Cerca geográfica | Área opcional de alerta de entrada/saída — veja [Cercas geográficas de waypoints](#cercas-geográficas-de-waypoints) |

### Validade do waypoint

Um waypoint permanece até ser apagado, a menos que você ative **Expira** no editor de waypoints. A chave começa a validade oito horas à frente; altere-a com os seletores **Data** e **Hora**. Quando esse horário passa, o waypoint é removido, o que serve para marcadores temporários, como pontos de encontro, perigos ou locais de reunião.

Waypoints expirados são ocultados automaticamente do mapa para não poluir a tela. A contagem regressiva da validade é baseada na hora absoluta que você escolheu, não em uma duração contada a partir da criação ou do recebimento do waypoint.

### Cercas geográficas de waypoints

Qualquer waypoint pode também definir uma **cerca geográfica** — uma área de alerta — para que você ou outras pessoas sejam avisados quando um nó entra nela ou sai dela:

1. Defina um **raio da cerca** pelos chips predefinidos (ou **Desligado** para desativar), ou toque em **Definir área no mapa** e depois no mapa, no ponto onde deve chegar o círculo ao redor do pino (raio próprio).
2. Quando uma região estiver definida, ative **Avisar ao entrar** e/ou **Avisar ao sair**.
3. Opcionalmente, ative **Só favoritos** para limitar os alertas aos seus nós favoritos.

Como waypoints (e suas cercas) são transmitidos para a malha inteira, só o **criador** é avisado por padrão. Se outra pessoa compartilhar com você um waypoint com cerca, a visão de detalhes oferece uma opção **Me avisar sobre cruzamentos** para que você também receba alertas de entrada/saída nele.

### Gerenciar waypoints

- Toque em um waypoint para ver o nome, a descrição e o raio da cerca. Nas versões **Google Play**, o primeiro toque abre o balão de informações do marcador — toque no balão para abrir o próprio waypoint
- **Waypoints bloqueados** só podem ser alterados na malha pelo nó que os bloqueou
- Waypoints desbloqueados podem ser editados por qualquer membro da malha enquanto estiver conectado a um nó — salvar retransmite o waypoint
- Confirmar uma exclusão remove a sua própria cópia. Para removê-lo também do mapa de todos os outros, marque **Apagar para todos** no diálogo de exclusão; essa caixa aparece apenas para um waypoint que você pode alterar (desbloqueado, ou bloqueado por você) e somente enquanto você estiver conectado

## Camadas do mapa

Toque no ícone de camadas no mapa para abrir **Gerenciar camadas do mapa**. Ali você importa as suas próprias sobreposições nos formatos `.kml`, `.kmz` ou GeoJSON, incluindo sobreposições de solo KMZ (imagens georreferenciadas, como mapas topográficos ou aéreos exportados), que são desenhadas nos limites indicados. Adicione uma escolhendo um arquivo com **Adicionar camada**, abrindo um arquivo com o MT_SW ou compartilhando-o com o aplicativo a partir de outro aplicativo. Um arquivo aberto ou compartilhado dessa forma é recusado se tiver mais de 50 MB (10 MB para GeoJSON). **Adicionar camada de rede** pede um nome e uma URL `https://` que aponte para um arquivo KML ou GeoJSON (`http://` também funciona no computador, mas no Android só para `localhost`); essa camada então tem seu próprio botão de atualizar na folha. A folha rola como uma única página, então a lista de camadas continua acessível mesmo com uma longa lista de regiões baixadas. Nas versões **Google Play**, o botão de atualizar da barra de ferramentas baixa de novo todas as camadas de rede visíveis de uma vez.

O tamanho de uma camada é limitado para proteger a memória: uma camada GeoJSON acima de 10 MB e uma KML ou KMZ acima de 50 MB são recusadas na importação e não são desenhadas, e um arquivo `.json` que não seja GeoJSON é recusado. Nas versões **Google Play**, uma camada com mais detalhes do que o mapa tem espaço para desenhar fica sem desenhar, e uma mensagem informa o nome da camada.

As camadas importadas aparecem com uma chave para mostrar/ocultar cada uma e uma opção para removê-la. Cada camada — importada ou sobreposição embutida — tem seu próprio controle deslizante de opacidade enquanto estiver ligada, então uma sobreposição pode ser esmaecida em vez de apenas desligada. Isso funciona na versão Google Play, na versão FOSS e no **Computador**, que compartilha o mesmo armazenamento de camadas e o mesmo seletor de arquivos.

### Planejador de site

O **Planejador de site** estima a cobertura de RF para um transmissor e a desenha no mapa como uma sobreposição colorida. Abra-o pelo botão do Planejador de site na barra de ferramentas do mapa, ou pela página de detalhes de um nó com **Estimar cobertura** (mostrado somente para nós com posição conhecida). O formulário tem quatro seções:

- **Site / Transmissor**: nome, latitude e longitude, **Potência do TX (W)**, **Frequência (MHz)**, **Altura da antena (m)** e **Ganho da antena (dBi)**. Chips como **Usar localização atual do nó** e **Usar centro do mapa** preenchem as coordenadas.
- **Receptor**: **Sensibilidade do receptor (dBm)** e **Altura do receptor (m)**.
- **Opções de simulação**: **Alcance máximo (km)**, de 1 a 150.
- **Exibição**: **Paleta de cores**.

Toque em **Estimar cobertura** para executá-la. O aplicativo faz a estimativa sozinho, usando o modelo de propagação ITU-R P.1812 sobre o terreno do Mapterhorn, nas versões Google Play, FOSS, computador e aplicativo web. O terreno é baixado na primeira vez que uma área é estimada, então essa etapa precisa de conexão de rede; se falhar, o formulário volta com um aviso para verificar a sua conexão. A estimativa pronta é adicionada em **Gerenciar camadas do mapa** como uma camada de estimativa de cobertura, e o mapa vai até ela.

### Levantamento de sinal

O Planejador de site prevê a cobertura; o **Levantamento de sinal** a mede. Ligue **Gravar** na parte de baixo da folha de camadas e então caminhe ou dirija com o seu rádio. Cada pacote que o rádio ouve por LoRa é registrado com a sua intensidade de sinal (RSSI e SNR) e a localização do seu celular naquele momento. O levantamento apenas escuta: ele não envia nada para a malha.

![Controles do levantamento de sinal gravando uma sessão, com a legenda de cores, a chave de mapa de calor e duas sessões listadas](../../assets/screenshots/map_signal_survey.png)

Cada vez que você liga **Gravar** começa uma nova sessão, e desligar a encerra. A sessão é desenhada no mapa enquanto grava: quadrados coloridos ao longo da sua rota, cada um representando a leitura mais clara feita dentro dele. Os quadrados têm cerca de 50 m de lado na escala de rua e crescem conforme você afasta o zoom, para que um levantamento continue visível na escala da cidade.

- **As cores** avaliam o melhor SNR do quadrado em relação à predefinição do modem em que a sessão foi gravada, a mesma avaliação usada pelo medidor de sinal: verde é bom, amarelo razoável, laranja ruim e vermelho fraco demais para confiar. Veja [Como funciona o medidor de sinal](signal-meter).
- **Toque em um quadrado** para ver o seu SNR e RSSI, quantas leituras ele contém, quantos nós foram ouvidos ali e quando chegou a última. Linhas vão do quadrado até cada nó ouvido ali diretamente, na cor do sinal daquele nó, para que você veja qual nó cobre cada rua. Uma linha termina onde o nó informa a sua posição, na precisão que ele compartilha; um nó que não compartilha posição não recebe linha.
- **Mostrar como mapa de calor** troca os quadrados por um brilho suave nas mesmas cores. Cada cor brilha onde a rota passou por quadrados dessa avaliação, então um ponto onde você ficou parado por um tempo não brilha mais do que um por onde apenas passou de carro. Os quadrados não podem ser tocados enquanto o mapa de calor está exibido.
- **Em [visão AR da malha](#visão-ar-da-malha)** as sessões visíveis são pintadas no chão ao seu redor.
- **As sessões** são listadas abaixo da chave, as mais recentes primeiro. O olho mostra ou oculta uma sessão no mapa, o botão de download exporta as suas leituras como CSV para um arquivo que você escolhe, e a lixeira a apaga.

A gravação fica desligada até você ligá-la, e continua ligada até você desligá-la ou o aplicativo ser fechado, então continua usando a localização enquanto o aplicativo roda em segundo plano. As leituras são guardadas por rádio. Elas ficam no seu aparelho a menos que você as exporte, e são incluídas em um backup do banco de dados. Uma leitura é colocada onde o rádio está: pelo próprio GPS do rádio enquanto a última posição dele tem menos de 15 segundos, senão pela posição do seu celular, se ela tiver menos de 15 segundos e precisão de 50 m, ou se não informar precisão alguma. Um rádio com posição fixa, ou um GPS que informa que está parado, é colocado nessa posição. Para um rádio conectado pela rede, a localização do celular só é usada enquanto o rádio não informa posição própria, já que o rádio pode estar em outro lugar. Sem nenhuma das duas, nada é registrado; a linha abaixo de **Gravar** diz o que está faltando, com um botão para conceder acesso ou abrir as configurações de localização. A gravação também fica pausada enquanto nenhum rádio está conectado e nos primeiros 15 segundos após a conexão. O levantamento de sinal funciona no Android, no iPhone/iPad e no computador. Um computador não tem localização própria, então usa somente a posição GPS do rádio conectado; até o rádio informar uma, a linha abaixo de **Gravar** diz que está aguardando.

## Compartilhamento de posição

### Ativar o compartilhamento de posição

O seu nó compartilha a posição GPS com base em:
- **Intervalo de transmissão** — compartilha a posição em um temporizador fixo
- **Posição inteligente** — compartilha somente depois que você se move o suficiente; **Intervalo mínimo** define o menor intervalo entre transmissões e **Distância mínima** quanto você precisa se mover
- **Posição fixa** — publica uma latitude, longitude e altitude que você digita à mão, em vez da leitura do GPS
- **Modo GPS** — **Ativado**, **Desativado** ou **Não presente** neste hardware; oferecido somente enquanto **Posição fixa** está desligada

Configure o comportamento da posição em **Configurações → Configuração do dispositivo → Posição**; salvar reinicia o nó. Sem conexão, a tela abre somente para leitura, com um aviso para conectar antes de alterar qualquer coisa. Para a lista completa de campos, veja [Configurações — Rádio e usuário](settings-radio-user).

### Considerações de privacidade

> 🔒 **Privacidade:** Os dados de posição são transmitidos para todos os nós do seu canal. Se você não quer que sua localização seja compartilhada, defina **Modo GPS** como **Desativado**, ou use uma **Posição fixa** em outro lugar. Para continuar compartilhando uma posição sem marcar um ponto exato, edite o canal em **Configurações → Canais**, desligue **Localização precisa** e ajuste o controle deslizante abaixo dela — o canal então publica uma área aproximada, mostrada como ± uma distância, em vez de um ponto exato. Um canal que não está criptografado com segurança (uma chave de um byte, a chave padrão, ou nenhuma chave no canal principal ou em um secundário cujo principal seja um desses) não pode transportar localização precisa: a chave fica desativada com "Não disponível em canal que não está criptografado com segurança", e o controle deslizante para em 15 bits.

## Fontes de mapa

Todas as versões oferecem um seletor de mapa base na barra de ferramentas do mapa. As versões **Google Play** abrem nos tipos de mapa do próprio Google; as versões **FOSS** e **Computador** abrem nos estilos vetoriais do MapLibre. Mais abaixo no seletor de mapa base, todas as três oferecem os mesmos mapas base raster:

| Mapa base | Observações |
| --- | --- |
| Normal / Satélite / Terreno / Híbrido | Somente Google Play — os tipos de mapa do próprio Google |
| Liberty | Padrão no FOSS e no Computador. Mapa vetorial de ruas |
| Positron | Somente FOSS e Computador. Mapa vetorial de baixo contraste; mantém os marcadores de nó legíveis por cima |
| Dark | Somente FOSS e Computador. Mapa vetorial adequado a temas escuros |
| OpenStreetMap | Blocos raster clássicos de ruas |
| OpenTopoMap | Raster topográfico |
| USGS Topo / USGS Imagery | Somente cobertura dos EUA |
| Esri Topo / Esri Imagery | Imagens topográficas e de satélite |

As sobreposições podem ser ligadas sobre qualquer mapa base, pela folha de camadas:

- **Radar meteorológico** — refletividade NOAA NEXRAD (cobertura dos EUA)
- **Sombreamento de relevo** — relevo do terreno a partir de uma fonte de blocos online, somente nas versões **FOSS** e **Computador**; o Google Play desenha o sombreamento a partir do terreno offline baixado. Útil para entender por que um enlace falha, já que o alcance do LoRa é limitado pelo terreno

### Adicionar a sua própria fonte de blocos

Qualquer endpoint de blocos XYZ pode ser adicionado como mapa base, em todas as versões e no computador. Abra **Gerenciar fontes de blocos personalizadas**, no fim do seletor de mapa base, e cole um modelo de URL usando `{z}`, `{x}` e `{y}` — além de `{s}` se o provedor usar subdomínios rotativos. Por exemplo, um serviço nacional de mapas:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

No **Android** o modelo precisa usar `https://`; `http://` simples funciona apenas para `localhost`.

Os blocos ficam guardados em cache no disco, então mover o mapa não baixa de novo o que você acabou de ver.

No **Android**, a mesma tela também importa um arquivo `.mbtiles` local para uso totalmente offline.

Nas versões **FOSS**, selecione primeiro um mapa base vetorial — Liberty, Positron ou Dark —, já que um download é definido sobre um estilo vetorial e **Iniciar download** fica desativado sobre um raster. Enquadre a área que você quer na tela e toque em **Iniciar download** na seção **Gerenciador de cache** da folha de camadas: isso cria um pacote pausado cobrindo o zoom atual mais dois níveis mais fundo. Toque em play na linha do pacote para baixar. Enquanto o banco offline abre, a seção mostra uma barra de progresso. Se ele não puder ser aberto, a seção diz **Mapas offline não estão disponíveis neste dispositivo** e **Iniciar download** fica desativado. Se a área não puder ser salva, a seção diz **Não foi possível salvar esta área para uso offline**.

No **Google Play**, a seção **Gerenciador offline** da folha de camadas baixa suas próprias regiões offline — água, estradas e limites administrativos extraídos do conjunto público de dados de mapa base da Protomaps, desenhados diretamente como formas no mapa, e não como blocos raster. Enquadre a área que quer, toque em **Iniciar download** e, quando terminar, ligue **Mostrar no mapa** para desenhá-la. A chave começa desligada, então um download nunca cobre o mapa ao vivo sem você pedir. Sem rede, ele também informa os lugares e corpos d'água na tela. O **Computador** não tem downloads de mapa base offline, embora o terreno offline descrito a seguir funcione ali.

### Terreno offline

Sombreamento de relevo e curvas de nível podem ser baixados para uso offline também, então uma área baixada ainda mostra por que um enlace falha quando não há rede. Os dados de terreno vêm do Mapterhorn e são creditados no mapa. No **Google Play**, cada região baixada na lista do **Gerenciador offline** tem um botão **Baixar terreno**. O terreno fica ligado àquela região e compartilha o limite de armazenamento dela, e uma área grande demais para o terreno pede que você aproxime o zoom ou escolha uma região menor. Depois que o terreno é baixado, o botão dá lugar às chaves **Sombreamento de relevo** e **Curvas de nível**, ambas desligadas até você ligá-las. O sombreamento é desenhado com força total até um nível de zoom além do terreno mais detalhado baixado para aquele ponto, esmaece pela metade dois níveis além e some no terceiro; as curvas de nível continuam sendo desenhadas. No **Google Play**, ligar **Sombreamento de relevo** também oferece **Sombrear vales**, desligado por padrão, que escurece vales e gargantas conforme o pouco céu que eles veem, qualquer que seja a direção para a luz. Nas versões **FOSS** e **Computador**, a folha de camadas tem uma seção própria de **Terreno offline**: enquadre a área, toque em **Iniciar download**, e o sombreamento e as curvas de nível passam a ser desenhados automaticamente a partir daí, sempre que a área baixada estiver na tela.

### Ficar offline

Uma pílula com o texto **Offline — mostrando dados de mapa em cache** aparece sobre o mapa sempre que o aparelho não tem conexão de rede. Nas versões **Google Play**, se você importou um arquivo `.mbtiles` local, o mapa passa a usá-lo automaticamente no instante em que a rede cai — sem chave para lembrar — e volta ao normal quando você reconecta, desde que, nesse meio-tempo, você não tenha escolhido outro mapa base. Nas versões **FOSS**, uma área offline baixada continua sendo exibida sozinha; a pílula é apenas informativa ali. O **Computador** baixa terreno offline, mas não pacotes de mapa base, então a pílula também é apenas informativa ali.

## Tópicos relacionados

- [Nós](nodes) — veja e filtre sua lista de nós
- [Métricas do nó](node-metrics) — qualidade de sinal e histórico de posição de nós individuais
- [Descoberta de malha local](discovery) — traceroute e informações de vizinhos para entender a topologia da malha
- [Unidades e idioma](units-and-locale) — formatos de exibição de distância e coordenadas

## Camada de propagação

As configurações de camadas do mapa têm uma seção **Propagação (previsão do tempo)**: uma camada colorida mostra onde o clima estende o alcance da sua faixa de rádio. Ela tem uma escolha de tipo, um controle de transparência, um controle de hora (uma previsão de 24 horas) e atualização automática. Descrição: [Funções do MT_SW](mt-sw-features). Dados: Open-Meteo.com (CC BY 4.0). A previsão é baixada por **áreas**: você pode adicionar várias (até 8), menores, maiores, com mais ou menos detalhe (**Adicionar área para esta visão**, com escolha de detalhe: normal, detalhado, muito detalhado). As áreas podem se sobrepor; onde se sobrepõem, a de grade mais fina é desenhada por cima. Cada área pode receber um nome (um campo de nome ao adicionar; as sem nome são "Área 1, 2…"), e com várias delas os contornos são desenhados no mapa. Cada área é removida separadamente pelo seu botão de lixeira, e **Atualizar todas as áreas** baixa todas de uma vez, cada uma dentro dos próprios limites. As áreas são salvas no aparelho; a atualização automática as atualiza todas juntas quando a previsão mais antiga tem algumas horas.
