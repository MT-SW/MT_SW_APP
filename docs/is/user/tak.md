---
title: TAK-samþætting
parent: Notendahandbók
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-samþætting

MT_SW tengist vistkerfi Team Awareness Kit (TAK), sem gerir mesh-hnútum og TAK-forritum eins og ATAK og WinTAK kleift að vinna saman.

## Yfirlit

TAK-einingin gerir mesh-hnútum kleift að:
- Deila staðsetningargögnum á TAK-samhæfðu CoT-sniði (Cursor on Target)
- Birtast sem liðsmenn á TAK-kortum
- Taka á móti TAK PLI-skilaboðum (Position Location Information)

## Uppsetning

### Forsendur

- ATAK (Android Team Awareness Kit), iTAK eða WinTAK uppsett
- **Device Role** hnútsins þíns (Uppsetning tækis) stillt á **TAK** eða **TAK Tracker** — það er þetta sem gerir að TAK-einingin birtist yfirleitt í uppsetningu eininga
- Fastbúnaður 2.8.0 eða nýrri á hnútnum. Eldri fastbúnaður tekur við TAK-stillingu og geymir hana aldrei, þannig að appið felur TAK-eininguna fyrir neðan þá útgáfu jafnvel þegar hlutverkið er rétt stillt. Sjá [Uppfærslur fastbúnaðar](firmware)

> ⚠️ **Viðvörun:** **Gamla ATAK-viðbótin** er ekki lengur hluti af þessari leið og getur ekki virkað. Hún brúaði í gegnum AIDL-forritaskil milli ferla,
> sem var fjarlægt í appinu 2.8.0; mesh-þjónustan keyrir aðeins innan eins ferlis. Ekki setja hana upp.
> Samskipti fara um eigin staðbundna TAK-þjón appsins ásamt Mesh to CoT Converter, sem lýst er í næstu köflum,
> með venjulegu ATAK í sama síma eða WinTAK í sömu tölvu.

### Stillingar

Farðu í **Stillingar → Uppsetning einingar → TAK (ATAK)**. Stillingar einingarinnar eru TAK-auðkenni þitt — það er enginn sérstakur kveikirofi hér, því stillingin **Device Role** í Uppsetningu tækis er það sem kveikir á TAK. Hnúturinn þinn sendir þetta auðkenni út, og það birtist á TAK-kortum.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Role | Hlutverk þitt innan teymisins: Team Member, Team Lead, HQ, Sniper, Medic, Forward Observer, RTO eða K9 | Default (Team Member) |
| Team | Liðslitur þinn á TAK-kortinu, einn af 14 stöðluðum TAK-liðslitum svo sem Blue, Red, Cyan eða Green | Default (Cyan) |

TAK-kallmerkið þitt er ekki sérstök stilling. Fastbúnaðurinn notar langt nafn hnútsins þíns.

Liðslitir eru staðlaðir TAK-liðslitir, svo samræmdu þig við TAK-teymið þitt til að nota sömu liðsskiptingu.

### Staðbundinn TAK-þjónn

Appið getur einnig keyrt **staðbundinn TAK-þjón** svo ATAK á **sama síma**, WinTAK í sömu tölvu og keyrir skjáborðsappið, eða ATAK/iTAK á sama iPhone eða iPad geti tengst beint án fjarlægs TAK-þjóns. Þjónninn bindur sig aðeins við localhost (`127.0.0.1:8089`) og notar TLS með gagnkvæmri skírteinaauðkenningu (mTLS), þannig að ekki er hægt að ná til hans frá öðrum tækjum á netinu.

Opnaðu **Stillingar → Advanced → TAK Server**. Þetta eru stillingar appsins sem eru geymdar í þessum síma, og þess vegna eru þær við hliðina á **Firmware Update** og **Debug Panel** en ekki undir uppsetningu TAK-einingarinnar — og þess vegna þurfa þær hvorki TAK-hlutverk né fastbúnað 2.8.0. Á Android 17 og nýrri biður kveiking á þjóninum um staðarnetsheimildina sem hann þarf til að opna tengi sitt, og útskýrir fyrst af hverju ef þú hafnaðir henni einu sinni. Ef Android biður ekki aftur slekkur appið á þjóninum aftur og býðst til að opna stillingar appsins:

![Stillingar staðbundins TAK-þjóns með kveikirofa og útflutningsmöguleika](../../assets/screenshots/tak_server_enabled.png)

- **Enable Local TAK Server** — ræsir mTLS-þjóninn sem er aðeins á lykkjunni á tengi **8089** fyrir ATAK-tengingar úr sama tæki. **Mesh to CoT Converter**, **TAK Mesh Channel**, **Export** og **Regenerate Certificates** birtast aðeins meðan hann er kveiktur.
- **Status** — undir rofanum: *Off*, *Starting TAK Server*, *Listening on 127.0.0.1:8089 — waiting for ATAK*, fjöldi staðbundinna viðskiptavinatenginga, *TAK Server is not running* eða *Unable to start TAK Server. Turn it off and on to retry.* Ef viðskiptavini er hafnað því skírteini hans tilheyrir ekki þessari uppsetningu birtist aðvörun undir stöðunni; fluttu gagnapakkann út aftur og fluttu hann inn í ATAK.
- **Mesh to CoT Converter** — slökkt sjálfgefið. Þegar þjónninn keyrir býr þessi stilling til CoT-tengilið fyrir hvern hnút í gagnagrunni hnútanna þinna, þannig að venjulegir mesh-hnútar birtast á ATAK-kortinu sem tengiliðir. **Þetta kom í stað sýnileika hnúta í gömlu viðbótinni** — án þess sjást aðeins hnútar með TAK-hlutverk. Þegar tengdi hnúturinn keyrir fastbúnað eldri en 2.8.0 og rofinn er kveiktur birtist tilkynning undir honum sem segir að aðeins staðsetning og spjallskilaboð brúist yfir í ATAK.
- **TAK Mesh Channel** — velur hvaða mesh-rás sendir út TAK-umferð fer um (sjálfgefið: aðalrásin, vísitala 0). Innkomin TAK-umferð er tekin við frá hvaða rás sem er. Samsvarar sambærilegri stillingu á iOS og í eldri ATAK-viðbótinni.
- **Export TAK Data Package** — býr til `.zip`-gagnapakka sem ATAK getur flutt inn til að tengjast þessum þjóni. Deilitáknið á efstu stikunni gerir það sama. Skírteinin í pakkanum eru einstök fyrir þessa uppsetningu.
- **Regenerate Certificates** — gefur út nýtt auðkenni þjóns og viðskiptavinar eftir að þú hefur staðfest. Allir pakkar sem þú hefur áður flutt út hætta að virka, svo fluttu þá út aftur og fluttu þá inn í ATAK.
## TAK-hlutverk

Hnútar sem eru stilltir með TAK-tengdum hlutverkum haga sér öðruvísi en venjulegir viðskiptavinir:

| Hlutverk | Lýsing |
|------|-------------|
| **TAK** | Fyrir hnút sem er paraður við ATAK-tæki. Slekkur á mörgum venjubundnum útsendingum til að greiða fyrir CoT-pakkastraumnum. |
| **TAK Tracker** | Sendir TAK PLI sjálfkrafa, með bilinu sem staðsetningarstillingin setur, og slekkur á mörgum venjubundnum útsendingum. Hentar staðsetningarvitum án eftirlits, svo sem farartækjum og búnaði. |

> 💡 **Ábending:** Notaðu **TAK Tracker** fyrir tæki sem þurfa aðeins að tilkynna staðsetningu (til dæmis hnútur festur í farartæki). Notaðu **TAK** fyrir tæki þar sem notendur taka virkan þátt í TAK-aðgerðum.

### CoT-snið (Cursor on Target)

TAK-skilaboð nota Cursor on Target XML-sniðið — herstaðal til að deila gögnum um aðstæður. MT_SW breytir sínum innri protobuf-skilaboðum í CoT-snið þegar brúað er yfir í TAK-kerfi, þannig að engin handvirk sniðbreyting þarf.

## Vírsnið (V1 / V2)

MT_SW styður tvö TAK-vírsnið, sem eru valin sjálfkrafa út frá fastbúnaði tengda hnútsins — engin handvirk uppsetning þarf:

| Snið | Samhæfni | Eiginleikar |
|--------|--------------|----------|
| V1 (eldra) | Fastbúnaður 2.7.x og eldri | Hrá protobuf-kóðun á tengi 72. Styður aðeins staðsetningardeilingu (PLI) og spjall (GeoChat) — form, merki, leiðir og aðrar gerðir CoT-atburða falla niður |
| V2 (núverandi) | Fastbúnaður 2.8.0+ | Þjöppuð kóðun með zstd á tengi 78. Bætir við formum, merkjum, leiðum, flugvélum, casevac, neyðartilvikum og verkefnum sem CoT-gerðum, ofan á allt sem V1 styður |

Hnútur endurvarpar enn eldri V1-pökkum frá eldri hnútum jafnvel þegar hann keyrir V2 sjálfur, þannig að mesh-net með blönduðum fastbúnaði halda áfram að virka.

## Notkun með ATAK

Þegar þetta er stillt:
- birtast mesh-hnútar sem merki á ATAK-kortinu með kallmerkjamerkimiðum
- Spjallskilaboð geta brúast milli mesh-nets og TAK-neta
- Staðsetningaruppfærslur flæða í báðar áttir milli MT_SW og TAK
- TAK Tracker-hnútar senda PLI sjálfkrafa — staðsetningar þeirra birtast á ATAK-kortum án nokkurrar uppsetningar á ATAK-hliðinni
- Á Android eru leiðir sem berast af mesh-netinu einnig vistaðar sem gagnapakki (`.zip`) í **Downloads**; fluttu hann inn í ATAK til að bæta leiðinni við. Leið sem sendandinn þurfti að stytta er vistuð með „(incomplete)“ í nafninu, og leið með punkt utan gildra hnita eða með fleiri en 64 punkta er ekki vistuð. Uppfærsla á sömu leið skrifar yfir skrána hennar í stað þess að bæta við afriti. Eftir að appið er sett upp aftur vistar fyrsta uppfærsla á leið eitt endurnefnt afrit, og síðari uppfærslur skrifa yfir það. Á Android 9 og eldri fer skráin í möppu appsins sjálfs undir `Android/data` í staðinn. Skjáborðsappið vistar ekki leiðarskrár

> ℹ️ **Athugið:** TAK-samþætting krefst sérstakra hnútahlutverka. Venjulegir viðskiptavinahnútar taka ekki sjálfkrafa þátt í TAK-aðgerðum — þó birtast þeir enn á ATAK-kortinu sem tengiliðir ef **Mesh to CoT Converter** er virkt.

## Úrræðaleit

| Vandamál | Orsök | Lausn |
|---------|-------|-------|
| Hnútur birtist ekki á ATAK-kortinu | Rangt Device Role-stilling, eða Mesh to CoT Converter er slökkt | Stilltu **Device Role** hnútsins á TAK eða TAK Tracker. Til að venjulegir hnútar (án TAK-hlutverks) birtist skaltu einnig virkja **Mesh to CoT Converter** undir **Stillingar → Advanced → TAK Server** |
| Staðsetningaruppfærslur eru gamlar | GPS-merki týnt eða bil of langt | Athugaðu GPS-stöðuna; minnkaðu bil staðsetningarútsendinga í Position Config |
| ATAK sýnir „disconnected“ | Staðbundni TAK-þjónninn er slökktur, eða ATAK er beint annað | Athugaðu hvort **Enable Local TAK Server** sé kveikt, og að ATAK tengist `127.0.0.1:8089` — fluttu útflutta gagnapakkann inn aftur ef þú ert í vafa |
| Form, merki eða leiðir brúast ekki | Sendandi hnúturinn er á eldra V1 (fastbúnaður 2.7.x eða eldri) | Uppfærðu fastbúnað sendandi hnútsins í 2.8.0+ fyrir V2-vírsniðið |
| CoT-gögn flæða ekki | Rásarmisræmi | Allir TAK-hnútar verða að vera á sömu rás með samsvarandi dulkóðun |

## Öryggisatriði

> 🔒 **Friðhelgi:** TAK-gögn deila staðsetningu þinni og kallmerkjaupplýsingum. TAK-einingin fylgir
> sömu rásardulkóðun og önnur mesh-skilaboð — í viðkvæmu umhverfi skaltu nota rás með
> lykli sem er ekki sjálfgefinn.

## Tengd efni

- [Stillingar — Einingar og stjórnun](settings-module-admin) — uppsetning TAK-einingar
- [Hnútar](nodes) — TAK- og TAK Tracker-hlutverk á hnútalistanum
- [Kort og vegpunktar](map-and-waypoints) — staðsetningar hnúta á kortinu
