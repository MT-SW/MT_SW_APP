---
title: MQTT
parent: Guía de usuario
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT conecta a túa malla coa internet, o que permite comunicarse a longa distancia, máis aló do alcance do radio.

## Visión xeral

O módulo MQTT conecta o teu nodo cun broker MQTT, e permite:
- Que as mensaxes lleguen a nodos de mallas físicas distintas pola internet
- A integración con sistemas de domótica e de vixilancia
- Publicar as posicións dos nodos no mapa público da malla
- Canalizacións de datos propias para rexistro e alertas

## Como funciona

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Un nodo pasarela con acceso a internet (Wi-Fi ou Ethernet) publica as mensaxes da malla nun tema MQTT. As pasarelas remotas subscritas ao mesmo tema inxectan esas mensaxes na súa malla local.

## Configuración

### Activar MQTT

1. Vai a **Axustes → Configuración do módulo → MQTT**.
2. Activa **MQTT activado**.
3. Configura a conexión co broker:

| Axuste | Descrición | Predeterminado |
|---------|-------------|---------|
| **Enderezo** | Nome de host do broker MQTT. Baleiro significa o broker público | mqtt.meshtastic.org |
| **Usuario** | Autenticación no broker | meshdev |
| **Contrasinal** | Autenticación no broker | large4cats |
| **Cifrado activado** | Os paquetes publicados seguen cifrados coa clave do canal | Activado |
| **Saída JSON activada** | Móstrase só para un nodo con firmware anterior ao 2.8, ou mentres o axuste segue activo. Ver [Formatos de mensaxe](#formatos-de-mensaxe) | Desactivado |
| **TLS activado** | Conexión segura co broker | Desactivado |
| **Tema raíz** | Tema base das mensaxes. Admítense letras de calquera escritura. Un campo baleiro usa o predeterminado do firmware | `msh`, que o nodo reescribe como `msh/<REGION>` cando fixas unha rexión mentres usa o broker público |
| **Proxy de cliente MQTT** | Retransmite o MQTT a través da aplicación conectada | Desactivado |
| **Informe ao mapa** | Informa da posición ao mapa público | Desactivado |

Unha raíz que o nodo rexeitaría pon o campo en vermello e bloquea **Gardar**: espazos ou caracteres de control, `+` ou `#`, unha barra final, dúas barras seguidas, ou un último segmento de `2`. O campo admite como máximo 31 bytes (æ, ø e å contan como dous) e ignora o que se escriba despois.

### Estado da conexión e proba de conexión

A parte superior da pantalla de axustes de MQTT mostra o estado da retransmisión que executa esta aplicación:
**Conectado**, **Conectando…**, **Reconectando…**, **Desconectado** ou **Inactivo**. Di
**Inactivo** sempre que a aplicación non retransmite, o que inclúe o caso normal de que un nodo
chegue ao broker pola súa propia Wi-Fi ou Ethernet. A conexión propia do nodo co broker
non se informa aquí.

Cando o broker acepta a conexión pero rexeita unha subscrición, o estado nomea os
temas rexeitados e o motivo do broker: *Conectado, pero o broker rexeitou todos os temas*
cando non se concedeu ningún, ou *Conectado, pero o broker rexeitou* seguido dos temas cando
só algúns. Unha lista de control de acceso do broker adoita ser a causa.

**Probar conexión** comproba o broker antes de que gardes os axustes no nodo, e distingue os modos
de fallo: que o nome de host non se resolva, que a conexión TCP sexa rexeitada, que falle
o TLS, que o intento caduque, ou que o broker rexeite as túas credenciais con un motivo.

No escritorio, un broker cuxo certificado vén dunha autoridade de certificación privada funciona
cando o sistema operativo confía nesa autoridade. Reinicia a aplicación despois de engadila.

Na aplicación web, o navegador só chega a un broker por WebSocket. Con só un enderezo
de broker, incluído o predeterminado `mqtt.meshtastic.org`, **Probar conexión** e **Buscar temas preto de ti** páranse
coa mensaxe «Un navegador só chega a MQTT por WebSocket. Define o enderezo do broker como
o seu URL wss://.», e tamén o estado, cando o **Proxy de cliente MQTT** ten a
aplicación retransmitindo; sen el, o estado segue en **Inactivo**. Isto cubre só o que a
propia aplicación conecta; un nodo que chega ao broker pola súa Wi-Fi non se ve afectado.

### Buscar temas preto de ti

O tema da rexión (`msh/US`) transporta todas as pasarelas da rexión. **Buscar temas preto de ti**,
debaixo do campo de tema raíz, escoita o broker durante un minuto e lista as
raíces máis concretas en uso ao teu redor, co número de nodos escoitados en cada unha.

- **Preto de ti** lista a rexión, despois o país cando o broker o mostra en uso (`msh/EU_868/DE`),
  despois a túa provincia ou estado e a cidade, cos nomes tomados da posición do nodo ou, se non, da
  localización do teléfono ou do computador que usas. Os nomes de lugares veñen do xeocodificador dese dispositivo cando o ten
  (Android), que pode consultalos en liña; a localización en si nunca chega ao broker. As raíces comunitarias cuxos nomes non indican onde están (`msh/US/DMV`)
  aparecen despois cando serven á túa zona, desde un directorio que a aplicación actualiza desde a API de MT_SW.
- **Temas activos** lista todas as demais raíces escoitadas. Primeiro as raíces da túa provincia ou cidade, despois
  as das provincias veciñas, e despois o resto.
- **Tema personalizado** admite calquera raíz que o nodo acepte: ata 31 bytes (as letras como æ, ø e å contan dous),
  sen barra final, sen `+` nin `#`. As suxestións conservan as letras propias do teu lugar, así que
  unha raíz como `msh/EU_868/NO/Østlandet` ofrécese e gárdase tal como está escrita.

O buscador só se subscribe e non publica nada. Escoller un tema enche o campo de
tema raíz, e nada chega ao nodo ata que gardes. Necesita que estea definida a rexión
LoRa. Sen localización, ou no escritorio, lista igualmente a rexión e todas as raíces que escoita.

### Proxy MQTT nesta aplicación

Se o teu nodo non ten acceso propio a internet, pode usar a aplicación como pasarela MQTT. Activa **MQTT activado** e **Proxy de cliente MQTT** na configuración do módulo. A aplicación retransmite entón o tráfico MQTT entre o nodo e o broker pola conexión a internet do teu teléfono ou computador.

O interruptor **Proxy MQTT nesta aplicación**, na parte superior da pantalla de axustes de MQTT, mostra se esta retransmisión está en marcha e permíteche cortala (ou reiniciala) de inmediato, sen editar e volver gardar a configuración MQTT do nodo. Un tema raíz que conteña `+` ou `#` para a retransmisión con **MQTT parado: o tema raíz contén + ou #. Elimínao nos axustes de MQTT.** Quita o carácter, garda os axustes de MQTT e volve activar a retransmisión cando o nodo se reconecte.

En Android, a aplicación mantén o teléfono espertar mentres o relé está conectado ao broker, así as mensaxes seguen pasando coa pantalla apagada. Isto consume máis batería. Desactiva o interruptor cando non precises o relé.

### Broker público predeterminado

A comunidade mantén un broker público en `mqtt.meshtastic.org`. Está pensado para uso xeral e para probas.

Cando esta aplicación retransmite MQTT para o nodo, as conexións a ese broker usan sempre TLS no porto 8883, aínda que **TLS activado** estea desactivado. Esa mellora é da propia aplicación, e o interruptor dío. Un nodo que chega ao broker pola súa propia Wi-Fi ou Ethernet non impón nada: usa **TLS activado** tal como está gardado, así que actívao ti ou o nodo conectarase sen cifrar no porto 1883. Para calquera outro broker, o interruptor decide nos dous casos. Un porto escrito no enderezo, como en `broker.example.com:8884`, consérvase; sen el, TLS usa o porto 8883 e as conexións sen cifrar usan o 1883.

> 🔒 **Privacidade:** as mensaxes do broker público son lexibles por calquera que estea subscrito. Usa sempre o cifrado do canal para as comunicacións privadas.

### Broker privado

Para máis privacidade e control, podes executar o teu propio broker MQTT:
- Mosquitto (lixeiro, de código aberto)
- HiveMQ
- EMQX

Configura o teu nodo para que apunte ao teu broker privado, con as credenciais axeitadas.

## Informe ao mapa

Cando **Informe ao mapa** está activo, o teu nodo publica de forma periódica un informe ao broker. O informe sae sen cifrar, sexan cales sexan as claves dos teus canais, e leva o ID do nodo, o nome longo e curto, unha localización aproximada, o modelo de hardware, a función, a versión do firmware, a rexión LoRa, o preset do módem e o nome do canal principal.

Activalo abre unha tarxeta de consentimento. Activa **Estou de acordo.** e escolle un **Intervalo de publicación no mapa** de unha hora ou máis: a pantalla non gardará ata que o fagas. Un control deslizante, sen etiqueta propia, fixa a precisión da posición de 12 a 15, e a aplicación mostra a precisión resultante como unha distancia ±, para que poidas publicar unha localización aproximada en vez dunha exacta.

Os informes aparecen en [meshmap.net](https://meshmap.net) e en servizos comunitarios de mapas similares.

> 🔒 **Privacidade:** un informe do mapa é lexible por calquera que estea subscrito ao broker. Deixa **Informe ao mapa** desactivado se non queres que se publique a túa localización aproximada.

## Subida vs baixada

| Dirección | Descrición |
|-----------|-------------|
| **Subida** | Mensaxes da malla → broker MQTT |
| **Baixada** | Mensaxes do broker MQTT → malla |

A subida e a baixada son axustes por canal, non axustes do módulo MQTT. Abre **Axustes → Canles**, toca o canal e usa **Subida MQTT activada** e **Baixada MQTT activada**. Cada canal que queiras sacar fóra necesita a subida activada, e cada canal no que queiras inxectar tráfico MQTT necesita a baixada activada.

## Formatos de mensaxe

As pasarelas publican paquetes como protobufs binarios da malla no tema `/2/e/`, que é o que usa a ponte entre nodos da malla.

O firmware 2.7 e anteriores tamén poden publicar JSON lexible no tema `/2/json/` para consumidores de fóra da malla, como paneis e domótica, cando `json_enabled` está activo. O firmware 2.8 eliminou o soporte JSON e ignora o campo. A aplicación mostra **Saída JSON activada** só para un nodo con firmware máis antigo, ou mentres o axuste segue activo, e mentres está activo o proxy MQTT da aplicación subscríbese tamén ao tema `/2/json/` e descodifica esas cargas.

## Cifrado e privacidade

Para entender o modelo de cifrado por capas:

1. **O cifrado do canal** faise na malla *antes* do MQTT. Se o teu canal ten un PSK, a carga MQTT xa vai cifrada: o broker e os subscritores só ven o texto cifrado.
2. **Cifrado activado** (o axuste do módulo) decide que copia do paquete publica a pasarela: non é unha capa extra. Déixao activado e o broker recibe o paquete ainda cifrado coa túa clave de canal. Desactívao e a pasarela publica o paquete descifrado, así que calquera subscrito ao tema le as túas mensaxes en claro. Desactívao só cando es o dono do broker e queres cargas sen cifrar para un panel.
3. **TLS** cifra a propia conexión TCP co broker, evitando a escoita a nivel de rede.

> 🔒 **Seguridade:** o canal público predeterminado ten unha clave coñecida. As mensaxes do canal predeterminado enviadas por MQTT están, na práctica, **sen cifrar** — calquera pode descodificalas. Usa sempre un PSK propio para as comunicacións privadas.

## Boas prácticas

- Usa o cifrado a nivel de canal (PSK) nos canais que se ligan a MQTT
- Non actives MQTT nun nodo sen acceso propio a internet a menos que o **Proxy de cliente MQTT** estea activo (o nodo pon en cola as mensaxes que non pode enviar e desperdicia memoria)
- Usa un broker privado nas instalacións sensibles
- Coida o tempo de antena ao baixar mensaxes de temas MQTT moi concorridos: cada mensaxe baixada consume tempo de antena na túa malla local
- Considera activar só a subida se só necesitas vixiar a túa malla a distancia sen inxectar mensaxes de volta

## Resolución de problemas

### MQTT non conecta

- **Comproba a Wi-Fi** — o nodo pasarela debe ter unha conexión activa a internet (Wi-Fi ou Ethernet). MQTT non funciona pola propia ligazón de radio LoRa.
- **Verifica as credenciais** — con credenciais incorrectas, a maioría dos brokers fallan en silencio — revisa se hai espazos ao final.
- **Cortafogos** — o porto 1883 (MQTT) ou o 8883 (MQTT sobre TLS) ten que ser accesible. Algunhas redes só permiten tráfico web (portos 80 e 443).
- **Resolución DNS** — se usas un nome de host de broker propio, comproba que o nodo o pode resolver. Proba o enderezo IP do broker directamente.

### As mensaxes non cruzan a ponte

- **Comproba os axustes de subida/baixada** — se só está activa a subida, as mensaxes van da malla a MQTT pero non ao revés. Activa a baixada na pasarela receptora.
- **Canal non coincidente** — as dúas pasarelas teñen que compartir o mesmo canal co mesmo PSK. Unha diferenza significa que as mensaxes van cifradas con claves distintas e aparecen como lixo.
- **Tema non coincidente** — as dúas pasarelas teñen que usar exactamente a mesma raíz. No broker público, definir unha rexión reescribe unha raíz predeterminada como `msh/<REGION>` (por exemplo `msh/US`), así que as pasarelas de rexións distintas non se atopan ata que deas a ambas a mesma raíz explícita. O firmware 2.8.0 e anteriores tamén reescriben unha raíz que comeza por `msh` nun broker privado.
- **Ignorar MQTT activado** — nunha rexión con límite de ciclo de traballo, o nodo activa **Ignorar MQTT** (configuración LoRa, **Avanzado**) cando fixas a rexión, e entón descarta todos os paquetes que lle chegaron por MQTT. Desactívao nos nodos receptores, non só na pasarela.
- **Permitir MQTT desactivado** — nun broker público unha pasarela só sube os paquetes doutros nodos cando o nodo que envía ten **Permitir MQTT** (configuración LoRa, **Avanzado**) activado. As túas propias mensaxes cruzan igualmente; as dos teus veciños non, ata que acepten.

## Temas relacionados

- [Axustes — Módulos e administración](settings-module-admin) — referencia da configuración do módulo MQTT
- [Mensaxes e canais](messages-and-channels) — cifrado do canal e configuración do PSK
- [Guía de integración MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentación detallada de MQTT en meshtastic.org
