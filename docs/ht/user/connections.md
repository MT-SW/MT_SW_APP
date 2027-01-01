---
title: Koneksyon
parent: Gid Itilizatè
nav_order: 2
last_updated: 2027-01-01
description: Konekte telefòn, òdinatè oswa navigatè ou ak yon nœud mesh pa Bluetooth, USB, TCP/IP oswa WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Koneksyon

MT_SW sipòte plizyè metòd transpò pou kominike ant telefòn oswa òdinatè ou ak yon nœud.

## Bluetooth (BLE)

Bluetooth Low Energy se metòd koneksyon default ak pi komen sou Android.

### Jimele yon aparèy

1. Limen nœud ou a. Pifò nœud yo anonse sou Bluetooth touswit yo fin demare, kidonk pa gen mòd jimelaj pou antre. Nœud ki gen ekran koulè yo livre ak Bluetooth etenn, kidonk limen l anvan nan meni sou ekran nœud la.
2. Louvri aplikasyon an epi ale nan onglet **Konekte**.
3. Tape **Chèche aparèy Bluetooth**. Nœud mesh ki toupre yo parèt nan lis la.
4. Chwazi nœud ou a nan lis la.
5. Android mande ou jimele. Si nœud ou a gen yon ekran, li montre yon PIN sis chif. Tape l nan fenèt Android la. Si nœud ou a pa gen ekran, PIN an se `123456`.

![Ap chache aparèy Bluetooth, ak yon nœud jwenn nan lis la](../../assets/screenshots/connections_bluetooth_scan.png)

### Konekte ak yon kòd QR oswa yon etikèt NFC

Gen kèk nœud ki vini ak yon kòd koneksyon, enprime sou yon etikèt oswa montre sou ekran nœud la. Eskane l ak kamera telefòn ou, oswa louvri bouton flotan an sou onglet **Konekte**, tape **Eskane kòd QR koneksyon** epi pwente l sou kòd la. Menm bouton an aksepte lyen ki kole kòm URL. Yon kòd ka vini tou nan yon etikèt NFC: mete telefòn ou sou etikèt ki gen lyen `meshtastic://meshtastic/connections` la, oswa chwazi **Eskane kòd koneksyon NFC** nan bouton an anvan. Aplikasyon an mande si li dwe konekte epi montre adrès nœud la, ansanm ak PIN jimelaj li si kòd la gen youn. Tape **Konekte** epi aplikasyon an kopye PIN an epi jimele. Jiska Android 16, aplikasyon an antre PIN an pou ou, e si Android refize sa, fenèt jimelaj la mande l olye de sa; sou Android 17, fenèt jimelaj la mande l, epi ou kole l. Opsyon MT_SW: si ou mete meni enpòte nan baryè anwo a (Paramèt, Fonksyon MT_SW), menm meni sa a se bouton plis anwo onglet **Konekte** olye de bouton flotan an. Sou iPhone/iPad meni an eskane ak kamera (iOS mande pèmisyon kamera) oswa pran lyen an kòm URL; etikèt NFC pa disponib la.

Yon kòd eskane ki pa yon kòd koneksyon mesh, oswa ki gen yon adrès aplikasyon an pa ka itilize, montre "Kod sa a pa yon kòd koneksyon mesh." epi li pa konekte ak anyen. Yon adrès rezo bezwen yon host, e yon adrès USB bezwen yon non pò. Yon PIN nan kòd la ki pa sis chif soti 100000 rive 999999 (kidonk pa gen zewo devan) inyore, epi jimelaj mande l jan li konn fè.

Pou kreye yon kòd koneksyon pou nœud ou konekte a, tape **Enprime etikèt** sou kat koneksyon an. Li enprime yon etikèt koneksyon sou yon enprimant etikèt Niimbot D110 oswa B1, menm jan yon [kontak enprime kòm yon badj non](nodes#printing-a-name-tag), ak non nœud la akote kòd la anba yon bann SCAN TO CONNECT sou tout longè etikèt. Liy anba a di kijan eskanaj la etabli koneksyon an (Bluetooth, Wi-Fi oswa Ethernet, ak « PIN » lè kòd la gen yon PIN) e li ajoute ID nœud la kote li ka antre; kat B1 la gen ID nœud la sou yon liy pa li, e etikèt 70 mm li a di kijan eskanaj la etabli koneksyon anba non kout la, ak ID nœud la nan bann ki nan fon an. Bouton an parèt sou yon telefòn Android ki gen Bluetooth, pou yon nœud konekte sou Bluetooth oswa rezo; yon koneksyon USB pa gen kòd pou pataje.

> 🔒 **Sekirite:** Lè nœud la konekte pa Bluetooth epi li jimele ak yon PIN fiks soti 100000 rive 999999, kòd la pote PIN sa a, epi nenpòt moun ki eskane etikèt la ka jimele ak nœud la. Etenn **Mete PIN jimelaj la** nan fèy enprime a pou enprime adrès sèlman. PIN an pa janm enprime kòm tèks, e aplikasyon an pa janm mete l oswa chanje l. Yon nœud ki konekte sou rezo, oswa ki jimele ak yon PIN o aza oswa pa gen PIN, jwenn yon kòd san PIN.

Pou chanje metòd jimelaj la, oswa limen Bluetooth pou yon nœud ki livre ak li etenn, louvri **Paramèt → Konfigirasyon aparèy → Bluetooth**. Gade [Paramèt — Aparèy ak Itilizatè](settings-radio-user). Pou plis enfòmasyon, gade [konfigirasyon Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) sou meshtastic.org.

Sèvi ak chwazè transpò a — yon ranje bouton segmante anba kat koneksyon an — pou switch ant transpò Bluetooth, Rezo ak USB (yonn sèlman aktif an menm tan):

![Ekran koneksyon ak chwazè transpò a ki montre Bluetooth, Rezo ak USB](../../assets/screenshots/connections_transport_filters.png)

Sou materyèl ki pa gen Bluetooth LE, chwazè a retire **Bluetooth**, e sou materyèl ki pa gen host USB, li retire **USB**. Lè **Rezo** se sèl transpò ki rete, chwazè a kache.

> 💡 **Konsèy:** Si nœud ou a pa parèt, verifye si li pa konekte deja ak yon lòt telefòn, oswa si li pa twò lwen.

Ekran an montre non nenpòt bagay nan bò aplikasyon an ki bloke yon chèche, ak solisyon an ankò:

| Sa ou wè | Sa li vle di |
|---|---|
| Yon kat ki mande **Aparèy ki toupre** | Pèmisyon an pa bay. **Bay pèmisyon** mande l; lè Android sispann mande, bouton an vin **Louvri paramèt**. |
| **Bluetooth etenn** | Adaptè a dezaktive — kat la louvri paramèt Bluetooth yo. |
| **Chèche Bluetooth bezwen sèvis lokalizasyon tou** | Android 11 ak pi ansyen sèlman: pèmisyon an ansanm men baskil lokalizasyon sistèm nan etenn. |
| Pa gen kat, e **Pa wè okenn aparèy Bluetooth** anba tèt la | Pa gen anyen sou bò sa a ki bloke chèche a. Nœud la lwen, etenn, oswa deja konekte nan yon lòt kote. |

Eksplikasyon an nan kat sa a, pa nan kontwòl chèche a: tape **Chèche aparèy Bluetooth** apre ou fin refize yon fwa, Android mande ankò dirèkteman.

### Stati koneksyon

Ikòn onglet **Konekte** nan baryè navigasyon an montre eta koneksyon an pa koulè:

| Ikòn | Eta | Deskripsyon |
|------|-----|-------------|
| 🟢 | Konekte | Lyen aktif ak nœud la. Badj la montre transpò ki sèvi: Bluetooth, Wi-Fi oswa USB |
| 🟠 | Ap konekte | Ap konekte, ap chaje konfigirasyon nœud la ak lis nœud yo, oswa ap rekonekte apre yon koupe ak yon kontwa jiska tantativ pwochen an |
| 🔴 | Dekonekte | Pa gen koneksyon aktif, oswa aplikasyon an sispann eseye apre yon echèk. Tape **Konekte** pou eseye ankò |
| 🟡 | Aparèy dòmi | Yon nœud ki ekonomize enèji koupe lyen Bluetooth li pou l dòmi. Aplikasyon an ap tann li leve epi rekonekte, li pa echwe |

Sa yo se kat eta aplikasyon an modle. "Aparèy dòmi" nòmal sou konfigirasyon ki ekonomize enèji epi li pa bezwen okenn aksyon.

Lè l ap konekte, yon endikatè montre eta koneksyon aktyèl la — tape **Sispann konekte** pou abandone tantativ la:

![Stati ap konekte](../../assets/screenshots/connections_connecting.png)

Liy stati a di ki etap ap fèt: ap konekte ak aparèy la, epi apre sa ap chaje konfigirasyon li ak lis nœud li. Yon etap ki dire mwens pase demi segonn saute, li pa klinye. Apre yon koupe, li kontwe jiska tantativ pwochen an. **Ap tann pou konekte** vle di yon lòt pati nan aplikasyon an ap itilize koneksyon an, tankou yon mizajou firmware sou USB; koneksyon an kòmanse lè sa fini. Lè yon tantativ echwe, yon liy anba l di poukisa:

| Mesaj | Sa pou fè |
|---|---|
| Aparèy pa jwenn | Limen nœud la epi pwoche pi pre. |
| Pa t kapab konekte | Dekonekte nœud la de nenpòt lòt aplikasyon oswa aparèy. Sinon pwoche pi pre, oswa bliye nœud la nan paramèt Bluetooth ou epi jimele ankò. |
| Aparèy la bezwen jimelaj | Jimele lè sistèm nan mande, ak PIN ki sou ekran nœud la, oswa ak PIN fiks li si yon PIN fiks mete. |
| Aparèy la koupe koneksyon an | Anjeneral se yon jimelaj ki manke: eseye ankò epi antre PIN an lè li mande. |
| Jimelaj echwe | Verifye PIN an epi jimele ankò. |
| Koneksyon an koupe | Pwoche pi pre. Aplikasyon an kontinye eseye. |
| Bluetooth etenn | Limen l. Sou Android 11 ak pi ansyen, mesaj la mansyone tou sèvis lokalizasyon, ke chèche a bezwen la. |

Mesaj erè pwòp platfòm lan ale nan jounal aplikasyon an, pa nan kat la.

Yon fwa konekte, kat koneksyon an montre non nœud la ak vèsyon firmware li, fòs siyal li sou Bluetooth, ak preset modem LoRa ak rejyon li, pa egzanp "Long Range - Fast · United States". Yon nœud ki sou paramèt modem pèsonalize montre **Pèsonalize** olye de preset la. Tape liy preset la pou louvri ekran LoRa a.

Si ou poko chwazi yon nœud, kat koneksyon an di **Pa gen aparèy chwazi**. Yon panno ki pa gen anyen pou montre di sa anba tèt li, ak yon konsèy:

| Panno | Sa li montre |
|---|---|
| Bluetooth | **Pa wè okenn aparèy Bluetooth**, ak "Asire ou ke ou toupre aparèy la." Kòmanse yon chèche nan tèt la. |
| Rezo | **Pa wè okenn aparèy rezo**, ak "Asire ou ke ou konekte nan menm rezo ak aparèy la." Li montre sèlman lè pa gen anyen ki dekouvri ankò e **Dènye aparèy rezo** vid. **Ajoute aparèy manyèlman…** rete anba li. |
| USB | **Pa detekte okenn aparèy USB**, ak "Konekte yon aparèy ak yon kab done USB pou itilize seri." Nan navigatè, **Pa gen aparèy seri ajoute**, ki vize **Ajoute aparèy seri…**. |

### Rezoud pwoblèm Bluetooth

- **Nœud pa jwenn:** Etenn Bluetooth epi limen l ankò. Sou Android 11 ak pi ansyen, verifye tou si sèvis lokalizasyon sistèm nan limen. Vèsyon sa yo pa retounen rezilta chèche san yo.
- **Chèche Bluetooth pa t kapab kòmanse:** Eseye ankò, epi etenn Bluetooth epi limen l si li repete.
- **Koneksyon an koupe:** Pwoche pi pre nœud la; gade si gen entèferans.
- **Jimelaj echwe, oswa jimelaj pa t fini:** Verifye si pèmisyon **Aparèy ki toupre** bay, epi jimele ankò.
- **Jimelaj refize:** Bliye aparèy la nan paramèt Bluetooth Android epi eseye ankò.
- **Pa t kapab etabli yon koneksyon ki estab apre plizyè tantativ:** Aplikasyon an sispann eseye apre twa echèk nan shake men. Yon nœud ki kontinye echwe isit la anjeneral ap plante lè l rekonekte. Etenn nœud la epi tape l ankò sou onglet **Konekte** pou kòmanse yon nouvo tantativ.

## Seri USB

Koneksyon USB bay yon altènatif ak fil, itil pou òdinatè oswa lè Bluetooth pa disponib.

### Konfigirasyon

1. Konekte nœud ou a ak telefòn ou ak yon kab done USB. Kab ki sèlman pou chaje pa gen liy done, epi yon nœud sou yon kab konsa pa janm parèt nan lis la.
2. Aplikasyon an mande pèmisyon USB. Tape **Pèmèt**.
3. Koneksyon an etabli otomatikman.

> ℹ️ **Nòt:** Koneksyon USB mande sipò OTG sou aparèy Android yo.

### Rezoud pwoblèm USB

- **Pèmisyon USB refize:** Debranche nœud la epi rebranche l. Android mande ankò lè l rekonekte.
- **Pa gen nœud nan lis la:** Verifye si kab la pote done e pa sèlman kouran, epi si telefòn nan sipòte OTG.

## TCP/IP (Rezo)

Gen kèk nœud mesh ki sipòte koneksyon Wi-Fi/Ethernet, sa ki pèmèt koneksyon ki baze sou TCP sou rezo lokal ou. Premyèman mete nœud la sou rezo ou a. Konekte ak li pa Bluetooth oswa USB, louvri **Paramèt → Konfigirasyon aparèy → Rezo**, epi anba **Opsyon Wi-Fi** limen **WiFi aktive** epi antre **SSID** ak **Modpas**. Ekran Rezo a parèt sèlman pou nœud ki gen materyèl ki sipòte Wi-Fi oswa Ethernet. Lè nœud la gen yon adrès, retounen epi konekte ak li pa rezo.

### Konekte sou Rezo

1. Asire ou ke nœud la sou menm rezo lokal ak telefòn oswa òdinatè ou.
2. Sou onglet **Konekte**, chwazi **Rezo** nan chwazè transpò a.
3. Chwazi nœud la nan youn nan de fason sa yo:
   - **Chèche aparèy rezo**: limen sa a pou dekouvri otomatikman nœud ki anonse tèt yo sou rezo lokal la (mDNS / `_meshtastic._tcp`). Aparèy yo dekouvri parèt nan lis la; tape youn pou konekte.
   - **Ajoute aparèy manyèlman…**: antre adrès IP nœud la (oswa non host la) ak pò a (default: `4403`), oswa yon URL `ws://` oswa `wss://` pou rive ladan l sou WebSocket (anba a).
4. Adrès rezo ki te itilize deja yo sonje anba **Dènye aparèy rezo** pou rekonèksyon (kenbe dwèt sou youn pou retire l).

### WebSocket

Yon nœud ki firmware li sèvi API telefòn WebSocket la reponn nan `/api/v1/ws`. Firmware ki pibliye a pa sèvi li toujou. Antre adrès li kòm URL, tankou `ws://192.168.1.50` oswa `wss://meshtastic.local:9443`. Chemen an default a se `/api/v1/ws`, e pò a ale nan URL la, kidonk chan pò a pa itilize. Nœud yo itilize yon sètifika ki siyen tèt li ke aplikasyon an pa fè konfyans, kidonk sou Android ak òdinatè konekte ak `ws://`.

Si nœud la pa gen anyen nan `/api/v1/ws`, aplikasyon an di firmware li pa sipòte koneksyon WebSocket ankò epi pou ou mete firmware a ajou oswa konekte pa TCP. Si li refize koneksyon an pou yon lòt rezon, oswa si adrès la gen yon lòt chemen, aplikasyon an di ou verifye si chemen an se `/api/v1/ws` epi si firmware nœud la gen API WebSocket la. Aplikasyon an refize yon adrès WebSocket sou pò `4403`, API TCP nœud la, ak yon adrès ki pa konvni ak pò a: `ws://` sou `443` oswa `9443`, pò firmware sèvi TLS sou yo. Adrès ki diferan sèlman nan lèt majiskil/miniskil nan schème oswa nan host, oswa nan yon pò default (`80` pou `ws://`, `443` pou `wss://`), se menm aparèy.

Dekouvèt rezo itilize mDNS, ki mache sèlman lè telefòn ou ak nœud la sou menm subnet. Si telefòn nan pa sou Wi-Fi ditou, aplikasyon an avèti ke yon chèche rezo ka jwenn pa anyen. Sou Android 17 ak pi resan, aplikasyon an bezwen **Pèmisyon rezo lokal** pou rive nan yon nœud sou pwòp Wi-Fi ou, pa sèlman pou dekouvri l, kidonk antre adrès la ak men pa kontoune yon pèmisyon ki refize. Bay li nan kat ki sou panno Rezo a, oswa nan seksyon **Pèmisyon** nan **Paramèt**. Yon nœud ki sou yon adrès piblik, oswa ki rive pa VPN, pa bezwen pèmisyon.

### Lè pou itilize TCP

- Nœud la sou menm rezo lokal la
- Tès ak yon nœud simile
- Anviwònman kote Bluetooth gen pwoblèm entèferans

### Konfigirasyon Wi-Fi pou mPWRD-OS

**Paramèt → Konfigirasyon Wi-Fi pou mPWRD-OS** se yon zouti separe, pi etwat. Li voye done Wi-Fi pa Bluetooth sou aparèy **mPWRD-OS** sèlman, ak pwòp pwotokòl yo. Li pa konfigire Wi-Fi sou yon nœud mesh òdinè. Li disponib sou Android, òdinatè ak web.

1. Louvri ekran an epi tann pandan aplikasyon an chache sou Bluetooth, epi tape aparèy ou a nan lis la. Chak liy montre non aparèy la ak fòs siyal li, ak adrès Bluetooth li kote platfòm nan bay li (Android, ak òdinatè sou Linux). Sou macOS, iOS ak navigatè a platfòm nan kache adrès la, kidonk chwazi pa non. Tape **Chèche ankò** si aparèy la pa nan lis la. Nan navigatè, **Chwazi aparèy** louvri lis pwòp navigatè a.
2. Yon lyen ki nonmen yon aparèy pa adrès montre adrès sa a ak bouton **Konekte** ak **Anile** anvan. Konpare adrès la ak sa ki sou aparèy la, epi tape **Konekte**. Lè platfòm nan pa bay adrès yo, lyen an pa ka itilize: ekran an di sa, epi ou chwazi aparèy la ou menm.
3. Tape **Chèche rezo yo**, epi chwazi yon rezo nan **Rezo ki disponib**, oswa limen **Rezo kache** epi tape non an nan **Non rezo (SSID)**.
4. Antre **Modpas** epi tape **Aplike**.
Lè aparèy la antre nan rezo a, ekran an montre **Aparèy konekte** ak **Adrès IP** li (**IP pa disponib** lè li pa t bay youn), ak yon kat **Konplete konfigirasyon aparèy** ak koneksyon default ak yon bouton **Louvri kliyan SSH**. Konekte pa SSH pou chanje non itilizatè ak modpas default yo.

Si chèche a di **Pa jwenn okenn rezo** oswa echwe nèt, pwoche telefòn nan pi pre aparèy la epi chèche ankò. Si **Konfigirasyon Wi-Fi an echwe** parèt, verifye modpas la epi eseye ankò.

## Apre premye koneksyon ou

Konekte pa vle di ke ou ka transmèt.

Yon nœud ki sòti nan faktori a pa gen rejyon LoRa mete, e li pa transmèt jiskaske ou mete youn. Premye fwa ou konekte yon nœud konsa, aplikasyon an louvri yon konfigirasyon gide, epi onglet **Konekte** montre yon kat **Mete rejyon ou** ki louvri l ankò. Konfigirasyon an louvri ak yon prezantasyon (**Swivan**, oswa **Pa kounye a** pou kite) epi mennen ou nan kat chwa anvan yon rezime:

1. **Rejyon.** Chèche rejyon ou ye a nan lis la. Aplikasyon an sijere sa ki koresponn ak paramèt lang ak rejyon ou; konfime l oswa chwazi yon lòt. **Swivan** rete pa disponib jiskaske yon rejyon chwazi.
2. **Preset.** Preset modem lan detèmine pòte ak vitès mesh la, epi tout moun sou yon mesh itilize menm sa a. **Sove** ekri rejyon an ak preset la ansanm. Sou firmware ki pi ansyen pase 2.8, nœud la rekòmanse apre sovgad, epi konfigirasyon an kontinye lè l rekonekte.
3. **Non.** Antre non ki pral parèt nan lis nœud yo ak sou kat lòt moun yo. Sou firmware ki ofri li, paj la gen tou yon **Mesaj estati**. **Sove** ekri non yo, e **Sote** kontinye san sove. Operatè ki gen lisans sote paj sa a.
4. **Mesh toupre yo.** Sou yon nœud ki gen modil [Mesh Beacon](discovery#balis-mesh), limen **Koute baliz yo** pou resevwa envitasyon ki soti nan mesh toupre yo, epi tape **Jwenn** oswa **Ajoute kanal** sou youn ou tande.

Konfigirasyon an ekri sèlman nan nœud ou konekte a, e sèlman pandan koneksyon sa a kenbe. Si ou fèmen konfigirasyon an, aplikasyon an pa louvri l ankò pou nœud sa a poukont li. Lè rejyon an fin mete, kat la pa montre ankò. Ekran **Paramèt** a gen yon liy pou pwòp nœud ou ki di **Konfigire aparèy** jiskaske rejyon an mete, epi **Modifye paramèt aparèy** apre sa.

Lè rejyon an fin mete, onglet la avèti ou tou si nœud la se resevwa sèlman: yon kat **Transmisyon dezaktive**, ki di "Aparèy sa a ka resevwa men li p ap voye anyen sou LoRa." Tape l pou louvri ekran LoRa a epi retabli **Transmisyon aktive**. Yon rejyon ki pa mete deja anpeche nœud la transmèt, kidonk aplikasyon an nonmen sa an premye epi kenbe kat transmisyon an jiskaske ou fin mete yon rejyon.

Kat sa yo parèt sèlman pou nœud ou konekte a lè li pa nan mòd jere e paramèt li yo ka modifye.

Pou plis enfòmasyon, gade [Paramèt — Aparèy ak Itilizatè](settings-radio-user#konfig-lora).

### Mòd transparan

Yon nœud nan mòd transparan se aparèy la pou yon lòt pwogram, tankou meshtasticd. Li pase kad LoRa brit bay pwogram sa a epi li pa fè anyen lòt, kidonk mesaj, pozisyon, mizajou nœud ak administrasyon alwen pa mache nan aplikasyon an.

Lè ou konekte ak yon nœud ki gen mòd transparan limen, aplikasyon an montre yon avi ak de chwa:

- **Etenn** efase mòd transparan epi kite tout lòt paramèt LoRa jan yo te ye. Sa sispann nenpòt òt ki itilize nœud la kòm aparèy li. Aplikasyon an rapòte siksè lè nœud la konfime paramèt la etenn. Si nœud la toujou di l limen, oswa li pa reponn, avi a di sa epi ofri **Eseye ankò**.
- **Kite limen** fèmen avi a. Yon kat **Mòd transparan limen** rete sou onglet **Koneksyon** pandan tout koneksyon an; tape l pou louvri avi a ankò. Avi a tou retounen chak fwa ou konekte ak nœud la ankò.

Pandan mòd transparan limen, zòn kreyasyon mesaj la ranplase ak yon liy ki di ke voye a etenn, epi yon re-voye oswa yon reyaksyon refize ak menm rezon an. Yon repons ki tape nan yon notifikasyon mesaj refize tou, epi yon notifikasyon di poukisa.

Ou ka chanje paramèt sa a tou nan **Paramèt → LoRa**, nan kat **Avanse**, pou nœud ou konekte a. Etenn li la konfime menm jan an: avi a li paramèt la epi rapòte rezilta a. Limen l tou konfime: anrejistreman an fini lè nœud la rapòte mòd transparan limen. Firmware ki pa sipòte mòd transparan inyore paramèt la, epi anrejistreman an di sa.

Ranplase kanal ou yo ak yon lyen oswa kòd QR, oswa enpòte yon fichye konfigirasyon, kite mòd transparan an jan li ye sou nœud la.

## Notifikasyon adaptatif

Sou Android 16 ak pi resan, **Paramèt** gen yon liy **Notifikasyon adaptatif** tou dessus seksyon enfòmasyon an (akote jesyon notifikasyon aplikasyon an). Li mete yon sèl bagay ou chwazi nan baryè estati a ak nan notifikasyon sèvis la:

- **Estati mesh:** tout bagay sou nœud ou — koneksyon an, konbyen nœud ki an liy, mesaj ki pa li, batri, tan depi limen, chaj kanal ak tan lè, trafik (voye, resevwa, move, doub, relè), nivo bri ak chaj materyèl la: pwosesè (CPU), RAM, flash, PSRAM ak fòs siyal Wi-Fi (sa nœud la rapòte). Baryè estati a montre nœud ki an liy, tankou `5/12`.
- **Swiv yon nœud:** batri, siyal, wòl, chaj kanal ak tan lè, trafik ak chaj pwosesè ak memwa nœud chwazi a (sa li voye dènyèman), ki lè yo tande l dènyèman, saut li yo ak distans li nan nœud ou. Baryè estati a montre batri li, oswa konbyen tan depi yo tande l lè li pa rapòte batri. Chwazi nœud la nan yon lis ki mete favori yo an premye, epi apre sa sa ki tande dènyèman, oswa chèche l pa non.

Tape liy lan pou kòmanse yon, chanje pou lòt la, oswa sispann. Se yon sèl ki mache an menm tan, epi li etenn jiskaske ou kòmanse l. Sou detay yon nœud, **Swiv nan notifikasyon adaptatif** kòmanse swiv nœud sa a dirèkteman.

Pandan youn ap mache, liy lan di sa l ap montre epi li gen yon bouton **Sispann**, epi aksyon sèvis notifikasyon an gen tou yon aksyon **Sispann notifikasyon adaptatif**. Youn oswa lòt fini l epi kite aparèy la konekte; notifikasyon an retounen nan eta koneksyon òdinè li ak estatistik mesh yo.

Yon lyen ki koupe kenbe l ap mache epi montre eta koneksyon an jiskaske nœud la retounen. Dekonekte, chanje nœud, oswa efase oswa ignore nœud swiv la, sispann li. Si liy lan di notifikasyon adaptatif etenn pou aplikasyon an, Android montre li kòm yon notifikasyon òdinè jiskaske ou pèmèt yo nan paramèt sistèm nan.

## Konpòtman rekonèksyon

Aplikasyon an rekonekte ak dènye nœud ou chwazi a lè l kòmanse. Ou ka chanje transpò nan onglet **Konekte** nenpòt lè.

Yon nœud sèvi yon sèl koneksyon WebSocket an menm tan. Lè yon lòt aplikasyon pran li ("Yon lòt aplikasyon pran koneksyon WebSocket aparèy sa a"), oswa nœud la fèmen l sou yon mesaj ki twò gwo, aplikasyon an pa rekonekte poukont li, menm lè rezo a retounen. Konekte ankò soti nan onglet **Konekte** pou repran li.

Pou dekonekte, tape bouton dekonekte sou onglet **Konekte**:

![Dekonekte de nœud la](../../assets/screenshots/connections_disconnect.png)

## Tuile paramèt rapid

Sou Android ou ka ajoute yon tuile **MT_SW_APP** nan Paramèt rapid: tire panèl notifikasyon an anba, tape bouton modifye (kreyon an), epi trennen tuile a nan plas li.

- **Konekte** - tuile a aktif epi montre kout non nœud ou an. Tape l pou dekonekte, menm jan ak bouton dekonekte sou onglet **Konekte**.
- **Ap konekte** - tuile a aktif epi li di "Ap konekte". Tape l pou anile.
- **Dekonekte** oswa **Aparèy dòmi** - tuile a etenn. Tape l pou rekonekte ak nœud ou te chwazi dènyèman.
- **Pa gen aparèy chwazi** - tape tuile a pou louvri onglet **Konekte** epi chwazi yon nœud.

Dekonekte bliye nœud ki chwazi a, kidonk apre yon dekonekte tuile a louvri onglet **Konekte**. Si Android pa pèmèt aplikasyon an rekonekte nan background, tuile a louvri aplikasyon an olye de sa epi koneksyon an kòmanse de la. Sou yon telefòn ki bloke, tuile a mande ou debloke l anvan.

## Koneksyon òdinatè

Sou òdinatè (Linux/macOS/Windows), aplikasyon an sipòte:
- **Bluetooth (BLE)** — pa bibliyotèk Kable; mache sou macOS, Linux ak Windows
- **USB Serial** — prensipal koneksyon ak fil la
- **TCP/IP** — pou nœud ki konekte ak rezo, oswa [WebSocket](#websocket) ak yon URL `ws://`

Gade [Aplikasyon òdinatè a](desktop) pou detay ki espesifik a platfòm yo ak rakourci klavye yo.

## Koneksyon navigatè

Aplikasyon web la rive jwenn yon aparèy pa API Bluetooth ak seri navigatè a, ak sou rezo pa [WebSocket](#websocket), kidonk sa li ofri depann de navigatè a:

| Transpò | Mache nan |
|---|---|
| Bluetooth | Chrome, Edge ak Opera sou Windows, macOS, ChromeOS ak Android. Chrome sou Linux bezwen `chrome://flags/#enable-experimental-web-platform-features`. |
| USB seri | Chrome, Edge ak Opera sou yon òdinatè. |
| Rezo | Chak navigatè, pou yon nœud ki sèvi API telefòn WebSocket la. Yon navigatè pa ka louvri koneksyon TCP sou pò `4403`. |

Chwazè a montre sèlman transpò navigatè sa a genyen, epi yon kat di kisa ki manke ak ki navigatè ki gen li. Firefox ak Safari pa gen ni Bluetooth ni seri, kidonk yo ofri sèlman **Rezo**.

- **Bluetooth:** **Chèche aparèy Bluetooth** louvri chwazè aparèy navigatè a. Chwazi yon nœud la a se seleksyon an, epi aplikasyon an konekte touswit. Yon nœud ki bezwen jimelaj fè sistèm nan mande PIN li, sa ki sou ekran nœud la oswa PIN fiks li.
- **USB seri:** navigatè a montre sèlman pò ou pèmèt sit sa a itilize, kidonk yon nœud ki branche pa parèt poukont li. **Ajoute aparèy seri…** louvri chwazè pò navigatè a, filtre pou chip ak kat USB seri ke nœud mesh yo itilize, epi konekte ak pò ou chwazi a. **Montre tout pò seri…** louvri li san filtre. Yon kat ki konnen parèt ak non li, tankou RAK4631, epi lòt pò parèt ak chip oswa ID USB yo.
- **Rezo:** **Ajoute aparèy manyèlman…** pran yon URL `ws://` oswa `wss://`, oswa yon host san prefiks. Yon host san prefiks sou pò `443` oswa `9443`, pò firmware sèvi TLS sou yo, konekte ak `wss://`, e sou pò `80` ak `ws://`; sou nenpòt lòt pò li itilize `wss://` si paj la menm te louvri sou `https://`, e `ws://` sinon. Sou meshtasticd itilize pò `9443`: pò `HTTPPort` li ki senp koute sèlman sou nœud la menm sof si `HTTPBindAll` mete. Yon adrès IPv6 mete nan krochè, tankou `[fd00::1]`. Pa gen chèche rezo nan navigatè. Yon adrès `wss://` bezwen sètifika nœud la aksepte davans: louvri `https://` ak adrès ak pò nœud la nan yon onglet, tankou `https://192.168.1.50:9443`, epi aksepte avètisman an. Chrome mande pèmisyon pou aksè rezo lokal la premye fwa yon paj louvri sou `https://` rive jwenn yon nœud; gen kèk navigatè ki bloke yon adrès `ws://` sou paj sa a, kidonk itilize `wss://` la. Yon navigatè pa di paj la poukisa yon WebSocket echwe, kidonk mesaj aplikasyon an bay lis sa pou verifye pou adrès li eseye a.

## Tèm ki gen rapò

- [Kòmanse](onboarding) — konfigirasyon premye lansman ak pèmisyon yo
- [Paramèt — Aparèy ak Itilizatè](settings-radio-user) — konfigirasyon Bluetooth, rejyon ak rezo
- [Mesaj ak kanal](messages-and-channels) — voye premye mesaj ou lè nœud la konekte
- [Nœud](nodes) — wè ki lòt moun ki sou mesh ou a
- [Aplikasyon òdinatè](desktop) — detay koneksyon espesifik a òdinatè a
- [Aparèy ki sipòte](https://meshtastic.org/docs/hardware/devices) — lis konplè nœud ki konpatib sou meshtastic.org
