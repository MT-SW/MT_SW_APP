---
title: Stillingar — Einingar og stjórnun
parent: Notendahandbók
nav_order: 8
last_updated: 2026-12-27
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Stillingar — Einingar og stjórnun

Stilltu valfrjálsar eiginleikaeiningar og framkvæmdu stjórnun tækis. Einingar auka getu MT_SW með sérhæfðum virkni — hverja er hægt að kveikja eða slökkva á sjálfstætt.

Virkjaðu aðeins þær einingar sem þú notar. Að slökkva á ónotuðum einingum dregur úr loftnotkun, sparar rafhlöðu og einfaldar uppsetninguna. Eining sem þú átt von á getur vantað af þremur ástæðum: hlutverk hnútsins þíns virkjar hana ekki, fastbúnaðurinn þinn er eldri en útgáfan sem bætti henni við, eða fastbúnaðarútgáfan útilokar hana fyrir þennan vélbúnað.

Stillingar einingar nota kortaútlit með rofum, fellivalmyndum, textareitum og sleðum:

![Rofastilling í kveiktri stöðu](../../assets/screenshots/settings_switch.png)

![Fellivalmyndarstilling, opin til að sýna listann yfir valkosti](../../assets/screenshots/settings_dropdown.png)

![Textareitastilling með slegnu inn gildi](../../assets/screenshots/settings_text_field.png)

![Stillingakort einingar með heiti sínu og hópuðum stýringum](../../assets/screenshots/settings_titled_card.png)

## Uppsetning einingar

Allar einingar eru undir **Stillingar → Uppsetning einingar**.

Ef þú vistar skjá einingar endurræsist hnúturinn: hnappurinn segir **Save & restart**, og hnúturinn er óaðgengilegur í nokkrar sekúndur á eftir. External Notification og Mesh Beacon eru undantekningar: hnappurinn þeirra segir **Save**. External Notification getur samt endurræst hnútinn við sumar breytingar, en breyting á Mesh Beacon tekur gildi án endurræsingar.

### MQTT-eining

Brúar skilaboð mesh-netsins til og frá MQTT-miðlara til að tengjast internetinu. Þannig víkkar þú mesh-netið út fyrir drægni LoRa eða tengir það við heimilissjálfvirkni.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Address | Vistfang MQTT-miðlara | `mqtt.meshtastic.org` |
| Encryption Enabled | Birta pakka sem eru enn dulkóðaðir með rásarlyklinum | Kveikt |
| JSON Output Enabled | Birta og lesa MQTT-skilaboð sem JSON. Birtist aðeins fyrir hnút á fastbúnaði eldri en 2.8, sem fjarlægði JSON-stuðning, eða meðan stillingin er enn kveikt | Slökkt |
| Map Reporting | Birta staðsetningu á opinbera kortið — sjá kortið um kortatilkynningar hér á eftir | Slökkt |
| MQTT Client Proxy | Láta tengda appið bera MQTT-umferð hnútsins, í stað þess að hnúturinn nái sjálfur til miðlarans | Slökkt |
| MQTT Enabled | Kveikja á MQTT-brúnni | Slökkt |
| MQTT proxy in this app | Hlutinn í appinu af **MQTT Client Proxy**: hvort þetta app er sá endurvarpi. Sýnir hvort endurvarpinn keyrir og er aðeins hægt að kveikja á honum meðan **MQTT Enabled** og **MQTT Client Proxy** eru bæði kveikt. Sjá [MQTT](mqtt) | — |
| Password | Auðkenningarlykilorð | Lykilorð opna miðlarans |
| Root Topic | Grunnslóð MQTT-efnis | `msh` |
| TLS Enabled | Nota örugga tengingu | Slökkt |
| Username | Auðkenningarnotandanafn | Notandanafn opna miðlarans |

Þegar þú kveikir á **Map Reporting** birtist samþykkiskort með fyrirsögninni *Consent to Share Unencrypted Node Data
via MQTT*, með rofanum **I agree.** undir. Restin af kortinu er ekki sýnileg á skjánum
fyrr en þú samþykkir:

| Stilling | Lýsing |
|---------|-------------|
| I agree. | Skýrt samþykki fyrir því að senda gögn hnútsins þíns, þar á meðal áætlaða staðsetningu, ódulkóðað. Kortatilkynningar byrja ekki án þess |
| Map Publish Interval | Hversu oft á að tilkynna. Fellivalmynd með föstum bilum frá 1 klukkustund til 72 klukkustunda — styttra er ekki í boði |
| Precision slider | Sleðinn hefur engan eigin merkimiða. Hann stillir hversu gróflega staðsetning þín er birt, frá 12 til 15; línan fyrir neðan sýnir *±* og fjarlægðina sem af því leiðir, í þínum eigin einingum |

Sjá [MQTT](mqtt) fyrir ítarlega notkunarleiðbeiningu, þar á meðal dulkóðun, friðhelgi og uppsetningu miðlara.

### Raðeining

Virkjar raðtengisamskipti fyrir ytri tengingar tækja (GPS-einingar, skynjarar eða sérsmíðaður vélbúnaður). Þegar hún er virk getur raðtengi hnútsins sent og tekið á móti protobuf- eða textagögnum, sem gerir ytri örstýringum eða tölvum kleift að eiga samskipti við mesh-netið.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Baud | Hraði tengisins, frá **110 Baud** til **921600 Baud** | Default |
| Echo | Endurvarpa pökkunum sem þú sendir til baka um raðtengið | Slökkt |
| Mode | Hvaða samskiptareglu tengið talar: **Default**, **Simple**, **Protobufs**, **Text Message**, **NMEA Positions** eða **CalTopo**, auk `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` og `LOGTEXT` undir heitum fastbúnaðarins | Default |
| Override Console Serial Port | Taka yfir tengið sem villuleitarstjórnborðið notar venjulega | Slökkt |
| Receive data (rxd) GPIO pin / Transmit data (txd) GPIO pin | GPIO-pinnar fyrir raðtenginguna | 0 |
| Serial Enabled | Kveikja á raðsamskiptum | Slökkt |
| Timeout | Hversu lengi á að bíða áður en móttekin gögn eru meðhöndluð sem heill pakki. 0 notar 250 ms | 0 |

### External Notification-eining

Stjórnar summara, ljósdíóðu eða titringsviðvörunum á vélbúnaði hnútsins. Gagnlegt fyrir tæki sem þurfa að gefa líkamlegt merki þegar skilaboð berast — sérstaklega gagnlegt fyrir uppsetningar án eftirlits eða utandyra.

Það eru tvær óháðar kveikjur — innkomin **skilaboð**, og móttekið **bjöllu**-tákn —
og hvor um sig getur stjórnað ljósdíóðunni, summaranum og titringsmótornum sjálfstætt, sem gefur sex rofa. Fastbúnaðurinn kveikir á einingunni og velur úttökin á vélbúnaði sem hefur summara, titringsmótor eða tilkynningaljósdíóðu; annars eru allar stillingar slökktar í upphafi.

| Stilling | Lýsing |
|---------|-------------|
| Active | Hvort ljósdíóðupinninn er virkur hár eða lágur. Birtist þegar **Output pin GPIO** er stillt |
| Alert when receiving a bell / Alert GPIO buzzer when receiving a bell / Alert GPIO vibra motor when receiving a bell | Hvaða úttök fara í gang við móttekið bjöllutákn |
| Alert when receiving a message / Alert GPIO buzzer when receiving a message / Vibra Motor Alert | Hvaða úttök fara í gang við innkomin skilaboð |
| External Notification Enabled | Aðalrofi einingarinnar |
| GPIO Output Duration | Hversu lengi ein viðvörun varir |
| Nag Timeout | Halda áfram að endurtaka viðvörunina í þennan tíma þar til hún er staðfest. **Unset** slekkur á endurtekningu |
| Output pin GPIO | Pinninn sem ljósdíóðan er tengd við |
| Output pin buzzer GPIO | Pinninn sem summarinn er tengdur við |
| Output pin vibra GPIO | Pinninn sem titringsmótorinn er tengdur við |
| Ringtone | Tónninn sem spilaður er á PWM-summara, á RTTTL-sniði. Hægt er að flytja hann inn úr skrá |
| Use I2S As Buzzer | Senda viðvörunina í staðinn um I2S-hljóðúttak |
| Use PWM Buzzer | Stýra summaranum með PWM, sem leyfir tóna í stað einnar tónhæðar. Birtist þegar **Output pin buzzer GPIO** er stillt |

### Store & Forward-eining

Geymir skilaboð fyrir hnúta sem voru tímabundið án nettengingar og spilar þau svo aftur þegar þeir tengjast aftur. Nauðsynlegt fyrir mesh-net þar sem hnútar fara reglulega inn og út úr drægni — tryggir að skilaboð týnist ekki í stuttum rofum. Þjónn þarf ESP32 með PSRAM eða Linux-hnút með `meshtasticd`. Hnútur í hlutverkinu Router eða Router Late virkar sem þjónn jafnvel þótt þjónsstillingin sé slökkt.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| History Return Max | Flest geymd skilaboð sem skilað er í hverri beiðni. 0 notar 25 | 0 |
| History Return Window | Hversu langt aftur í tímann, í mínútum, geymd skilaboð eru send. 0 notar 240 | 0 |
| Number of records | Flest skilaboð til að geyma. 0 notar þrjá fjórðu af lausu PSRAM | 0 |
| Send Heartbeat | Kynna reglulega að þessi hnútur sé geymslu- og endursendingarþjónn | Slökkt |
| Server | Virka sem geymslu- og endursendingarþjónn fyrir mesh-netið | Slökkt |
| Store and Forward Enabled | Kveikja á geymslu og endursendingu | Slökkt |

### Range Test-eining

Sjálfvirkt drægniprófunartæki til að meta gæði tengingar milli hnúta. Þegar hún er virk sendir hnúturinn reglulega prófunarskilaboð með hækkandi teljara. Móttökuhnútur skráir þessi skilaboð, sem gerir þér kleift að ganga eða aka í burtu og greina síðar í hvaða fjarlægð skilaboðin hættu að berast.

Range Test virkar aðeins á tryggðri aðalrás. Svo lengi sem aðalrásin notar enn sjálfgefna rásarlykilinn eru stjórntækin fyrir bil og CSV óvirk — þú getur samt slökkt á einingu sem er þegar kveikt — og vistun slekkur á einingunni með valdi ef rásin hefur orðið opinber aftur.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Range Test Enabled | Kveikja á drægniprófun | Slökkt |
| Save | Skrá móttekin prófunargögn sem CSV á eigin skráakerfi hnútsins. Aðeins ESP32-hnútar | Slökkt |
| Sender Interval | Tími á milli prófunarsendinga, valinn úr fellivalmynd með föstum bilum. **Unset** hættir sendingu | Unset |

### Telemetry-eining

Stjórnar hvaða fjarmælingagögn hnúturinn þinn deilir á mesh-netinu. Fjarmælingar ná yfir heilsu tækisins (rafhlöðu, keyrslutíma) og umhverfisgögn skynjara (hitastig, raka, þrýsting).

Hver af fjórum mælingahópum hefur sinn eigin kveikirofa og sitt eigið bil, þannig að þú getur tilkynnt heilsu rafhlöðu oft og skynjara sjaldan. Bilin eru frá 30 mínútum upp í 72 klukkustundir.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Air Quality Metrics Enabled | Tilkynna gögn frá ryk- og CO₂-skynjara | Slökkt |
| Air Quality Metrics Interval | Hversu oft á að tilkynna þau | — |
| Broadcast Device Metrics | Senda mælingar tækisins á mesh-netið. Þegar slökkt er fara þær aðeins til tengdra viðskiptavina. Birtist aðeins á fastbúnaði 2.7.13 og nýrri | Slökkt |
| Device Metrics Interval | Hversu oft á að tilkynna rafhlöðu, keyrslutíma og nýtingu rásar | — |
| Display Fahrenheit | Nota °F á skjá tækisins. Þetta er aðeins skjár hnútsins — appið fylgir staðstillingu símans þíns, sjá [Mælieiningar og staðstilling](units-and-locale) | Slökkt |
| Environment Metrics Enabled | Tilkynna tengda umhverfisskynjara | Slökkt |
| Environment Metrics Interval | Hversu oft á að tilkynna þá | — |
| Power Measurement Enabled | Tilkynna spennu- og straummælingar fyrir hverja rás | Slökkt |
| Power Metrics Interval | Hversu oft á að tilkynna þær | — |
| Power Screen | Sýna aflmælingar einnig á skjá tækisins | Slökkt |
| Show air quality on device screen | Sýna loftgæðamælingar einnig á skjá tækisins. Birtist fyrir fastbúnað 2.7.18 og nýrri | Slökkt |
| Show environment on device screen | Sýna umhverfismælingar einnig á skjá tækisins | Slökkt |

Sjá [Telemetry og skynjarar](telemetry-and-sensors) fyrir studda skynjara og ráðleggingar um uppsetningu.

### Canned Message-eining

Fyrirfram stilltur skilaboð sem eru aðgengileg af líkamlegu hnöppunum á hnútnum (fyrir hnúta með snúningsskynjara, talnaborð eða sambærilegan innsláttarvélbúnað). Skilgreindu lista yfir skilaboð til skjótrar sendingar sem hægt er að senda án þess að sími sé tengdur — tilvalið í vettvangsnotkun.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Clockwise Rotary Event / Counterclockwise Rotary Event / Encoder Press Event | Hvaða lykilatburð hver aðgerð snúningsskynjarans framkallar: **None**, **Up**, **Down**, **Left**, **Right**, **Select**, **Back** eða **Cancel** | None |
| Messages | Listi yfir skilaboð, aðskilin með nýjum línum | Tómt |
| Pin A / Pin B / Press Pin | Pinnarnir þrír sem snúningsskynjarinn er tengdur við | 0 |
| Rotary Encoder | Nota snúningsskynjara sem innsláttartæki | Slökkt |
| Send Bell | Senda bjöllutákn með skilaboðunum, svo External Notification-eining móttökuhnútsins geti hljómað | Slökkt |
| Up/Down/Select Input | Einfaldara sérstakt innsláttarkerfi sem notar upp/niður/veldu-hnappa í stað skynjara | Slökkt |

Sumar plötur með innbyggðum skynjurum eða tökkum koma með innsláttarstillingarnar fylltar út. Tveir eldri reitir, **Canned message enabled** og **Allow input source**, birtast aðeins fyrir hnút á fastbúnaði eldri en 2.7, eða meðan þeir halda enn gildi.

### Audio-eining

Codec2-hljóðstuðningur fyrir raddsamskipti með lítilli bandbreidd yfir mesh-netið. Þetta er **tilraunaeiginleiki** sem þjappar rödd niður í mjög litla gagnapakka með Codec2-kóðaranum. Hann þarf sérstakan vélbúnað, I2S-hljóðnema og hátalara, og raddgæðin eru lág.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Bitrate | Codec2-bitahraði, frá **450 bps** til **3200 bps**. Lægri hraði notar minni bandbreidd og gefur lakara hljóð | Default |
| Codec2 Enabled | Kveikja á hljóðeiningunni | Slökkt |
| I2S Clock Pin | GPIO-pinni fyrir I2S-bitaklukkuna | 0 |
| I2S Data In Pin | GPIO-pinni fyrir I2S-gögn inn | 0 |
| I2S Data Out Pin | GPIO-pinni fyrir I2S-gögn út | 0 |
| I2S Word Select Pin | GPIO-pinni fyrir I2S-orðaval | 0 |
| PTT Pin | GPIO-pinni fyrir ýttu-og-talaðu-hnappinn. 0 notar GPIO 39 | 0 |

### Remote Hardware-eining

GPIO-stýring yfir mesh-netið. Gerir fjarhnút kleift að lesa eða skrifa GPIO-pinna á öðrum hnút — gagnlegt til að virkja rofa, lesa takka eða stýra ytri vélbúnaði úr fjarska.

> ⚠️ **Viðvörun:** Ef þú kveikir á **Allow undefined pin access** fá fjarhnútar aðgang að öllum GPIO-pinnum, sem gæti truflað eigin vélbúnað hnútsins. Kveiktu á því aðeins á sérstökum GPIO-hnútum.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Allow undefined pin access | Leyfa aðgang að hvaða GPIO-pinna sem er (öryggisáhætta) | Slökkt |
| Available pins | Allt að 4 GPIO-pinnar sem þessi hnútur birtir fyrir lestur/skrif úr fjarska | Enginn |
| Remote Hardware enabled | Kveikja á fjaraðgangi að GPIO | Slökkt |

### Neighbor Info-eining

Sendir upplýsingar um nágranna sem heyrast beint, sem gerir kleift að kortleggja uppbyggingu mesh-netsins. Hver virkur hnútur deilir reglulega lista yfir hina hnútana sem hann heyrir í og gæði merkis þeirra.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Neighbor Info Enabled | Kveikja á útsendingu upplýsinga um nágranna | Slökkt |
| Transmit over LoRa | Senda upplýsingar um nágranna einnig yfir LoRa, ekki aðeins MQTT og tengda appið. Ekki í boði á rás sem notar sjálfgefinn lykil og heiti | Slökkt |
| Update Interval | Hversu oft nágrannalistinn er sendur út, í sekúndum. Lágmark 4 klukkustundir | 0 (sjálfgefið fyrir fastbúnað) |

Sjá [Staðbundin uppgötvun mesh-nets](discovery) til að sjá hvernig nota má gögn um nágranna til að kanna uppbyggingu mesh-netsins.

### Ambient Lighting-eining

Stjórnar innbyggðum NeoPixel- eða öðrum RGB-ljósdíóðum með ákveðnu vistfangi á studdum vélbúnaði. Má nota sem sjónræna stöðuvísa, tilkynningaljós eða skreytiáhrif.

Veldu litinn með röðinni **Preset colors** á litasýninu eða með sleðunum **Red**, **Green** og **Blue**.
**Advanced** opnar talnareiti fyrir sömu þrjú gildi.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Current | Straumur ljósdíóðu, 0 til 31 | 10 |
| LED State | Kveikja eða slökkva á ljósdíóðunni | Slökkt |
| Red / Green / Blue | Einstök litarásagildi, 0 til 255 | Leidd af númeri hnútsins |

### Detection Sensor-eining

Breytir hnútnum þínum í viðvörunarkerfi fyrir hreyfi- eða hurðarskynjara. Þegar GPIO-pinni greinir breytingu á stöðu (hreyfing greind, hurð opnuð) sendir hnúturinn viðvörunarskilaboð yfir mesh-netið.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Detection Sensor Enabled | Kveikja á greiningarskynjaranum. Hann þarf einnig að vera kveiktur fyrir hnúta sem taka á móti viðvörunum hans eða birta skrá hans á línuriti | Slökkt |
| GPIO Pin to monitor | GPIO-pinni tengdur skynjaranum. 0 slekkur á einingunni | 0 |
| Minimum time between detection broadcasts | Lágmarkstími milli viðvörunarsendinga | 0, sem fastbúnaðurinn túlkar sem 1 klukkustund (12 klukkustundir á Router-hlutverkum) |
| Name | Sérsniðið heiti þessa skynjara, notað í skilaboðunum hans | Tómt |
| Send Bell | Hafa bjöllutákn með í viðvörunum | Slökkt |
| State Broadcast Interval | Hversu oft á að senda stöðu skynjarans, hvort sem nokkuð greindist eða ekki. **Unset** sendir aðeins við greiningu | Unset |
| Trigger Type | Hvernig staða pinnans tengist greiningaratburði: **High**, **Low**, **Rising Edge**, **Falling Edge**, **Either Edge High** eða **Either Edge Low** | High |
| Use Internal Pull-up | Virkja innbyggt pull-up viðnám pinnans | Slökkt |

### Paxcounter-eining

Fólksteljari sem notar Wi-Fi- og BLE-rannsóknarbeiðnir. Telur nálæg tæki með því að hlusta óvirkt eftir rannsóknarbeiðnum sem símar og fartölvur senda þegar þau leita að netum. Aðeins í boði á ESP32-tækjum. Talningar eru áætlaðar, því ein manneskja getur borið nokkur tæki, þannig að einingin hentar til að áætla umferð gangandi fólks við upphafsstaði gönguleiða eða viðburðastaði.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| BLE Threshold (dBm) | Sama mörk fyrir BLE-auglýsingar | 0, sem fastbúnaðurinn túlkar sem −80 dBm |
| PAX Counter Enabled | Kveikja á fólkstalningu. Wi-Fi og Bluetooth verða bæði að vera slökkt á hnútnum til að hún virki | Slökkt |
| Update Interval | Hversu oft á að tilkynna talningar | — |
| WiFi Threshold (dBm) | Hunsa Wi-Fi-rannsóknir sem eru veikari en þetta, svo fjarlæg tæki séu ekki talin | 0, sem fastbúnaðurinn túlkar sem −80 dBm |

### Status Message-eining

Stöðuskilaboðin hafa enga skjá í einingum. Þau eru breytt með restinni af auðkenni hnútsins, á
[Stillingar — Tæki og notandi](settings-radio-user#notandasnið).

### Mesh Beacon-eining

Sendir boð um mesh-netið þitt og tekur á móti boðum frá öðrum. Atriðið birtist aðeins á hnútum sem keyra fastbúnað 2.8.0 eða nýrri. Sjá [Staðbundin uppgötvun mesh-nets](discovery) til að fá alla skrefin.

### TAK-eining

Samþætting við Team Awareness Kit fyrir samvinnu við ATAK og WinTAK. Atriðið er merkt
**TAK (ATAK)**. Tvennt verður að vera satt áður en það birtist á listanum yfir einingar: hnúturinn keyrir fastbúnað 2.8.0 eða nýrri, og **Device Role** hans undir **Stillingar → Uppsetning tækis → Device** er stillt á **TAK** eða **TAK Tracker**. Sjá [TAK-samþætting](tak) fyrir ítarlega uppsetningu og notkun.

## Stjórnun

### Fjarstjórnun

Fjarstjórnun breytir stillingum annars hnúts yfir mesh-netið. Markhnúturinn verður að skrá almenna lykilinn þinn sem eina af **Admin Key**-færslum sínum, stilltum á skjánum **Stillingar → Security** hans.

1. Ýttu á markhnútinn á hnútalistanum til að opna upplýsingaskjá hans.
2. Á kortinu **Administration** ýttu á **Remote Administration**. Appið kemur fyrst á lotu við hnútinn, og sýnir *Establishing remote session…*, og opnar síðan **Stillingar** hans.
3. Breyttu uppsetningunni.
4. Ýttu á **Save** eða **Save & restart**. Breytingarnar eru sendar yfir mesh-netið.

### Aðgerðir tækis

**Stillingar → Stjórnun** geymir aðgerðir sem eru gerðar einu sinni, hver á bak við staðfestingarglugga sem nefnir hnútinn sem þær ná til:

| Aðgerð | Hvað hún gerir |
|---|---|
| Set time | Sendir klukku símans þíns á hnútinn |
| Reboot | Endurræsir hnútinn |
| Reboot into DFU mode | Endurræsir nRF52-hnút í ræsihleðsluna sína, þar sem hann helst utan mesh-netsins þar til nýr fastbúnaður er settur inn eða hann er endurstilltur. Á ræsihleðslu 2.6.0 og nýrri ræsir hann uppsettan fastbúnað eftir 6 mínútur án uppfærsluvirkni. Birtist aðeins fyrir nRF52-hnúta |
| Shutdown | Slekkur á hnútnum |
| Factory reset | Skilar öllum stillingum í verksmiðjustillingar |
| NodeDB reset | Hreinsar gagnagrunn hnúta. Þessi gluggi hefur rofann **Preserve Favorites?** |

> ⚠️ **Viðvörun:** Factory reset eyðir öllum stillingum, rásum og lyklum og er ekki hægt að afturkalla. Áður en þú endurstillir skaltu nota **Export configuration** til að vista stillingar hnútsins og **Backup Keys** á Security-skjánum til að vista lyklana, svo þú getir sett hvort tveggja aftur inn á eftir.

### Öryggisafrit og endurheimt

**Stillingar → Backup & Restore** skrifar alla uppsetningu tengda hnútsins í skrá með
**Export configuration**, og les vistaða skrá aftur inn með **Import configuration**.
Stillingar Traffic Management eru fluttar út en ekki settar í gildi við innflutning. Fluttu út fyrir verksmiðjuendurstillingu, eða til að afrita uppsetningu eins hnúts yfir á annan. Kaflinn birtist aðeins fyrir þinn eigin hnút, ekki í fjarstjórnun.

Sami kafli tekur öryggisafrit af gögnum appsins sjálfs fyrir hnút: skilaboðum hans og hnútum eins og þau eru geymd í appinu, en ekki stillingum hnútsins.

- **Back up app data** vistar þessi gögn í skrá sem er nefnd eftir hnútnum og dagsetningunni. Það inniheldur einnig gönguferðir með myndum, vistaðar niðurstöður skipuleggjarans, tækjasögu, vistuð útbreiðslusvæði, innflutt kortalög og samtöl og minni aðstoðarmannsins. Endurheimt bætir þeim við og eyðir ekki hinum (listi yfir niðurstöður skipuleggjarans og saga sama tækis eru teknar úr afritinu). Sótt kort, landslag, byggingar og módel eru ekki í afritinu.
- **Restore app data** skiptir skilaboðum og hnútum appsins fyrir þann hnút út fyrir öryggisafrit, eftir staðfestingu. Það tekur aðeins við óskemmdu öryggisafriti sem gert var af appi með sömu gagnagrunnsútgáfu. Endurheimtin tekur gildi eftir að þú endurræsir appið og tengist þeim hnúti aftur.

Hvort tveggja aftengir fyrst hnútinn, eftir að spurt hefur verið, og vinnur með gögn hnútsins sem var tengdur. Án tengds hnúts vinna þau með þann hnút sem síðast var tengdur. Þau eru óvirk, með línunni *Connect to a radio first. There is no app data to back up or restore yet.*, þar til appið hefur geymt gögn fyrir einhvern hnút.

### Ítarlegt

**Stillingar → Advanced** geymir verkfærin sem lesa eða endurskrifa staðbundið ástand, og eru einnig aðeins sýnd fyrir þinn eigin hnút: **Firmware Update** á vélbúnaði sem styður OTA, **Clean Node Database**, **TAK Server**, **Local Mesh Discovery** og **Debug Panel**.

#### Clean Node Database

Snyrtir hnúta úr gagnagrunni hnúta — bæði úr afriti appsins *og* úr gagnagrunni hnútsins sjálfs, þannig að þetta er ekki aðeins hreinsun á birtingu. Síurnar tvær sameinast í stað þess að vinna hvor í sínu lagi; skjárinn orðar það sem *Selections are additive*.

- **Clean up nodes last seen older than N days** — alltaf beitt. Sleðinn nær frá 7 dögum upp í 365 og byrjar í 30; ef **Clean up only unknown nodes** er kveikt lækkar neðri mörkin í 0.
- **Clean up only unknown nodes** — þrengir sömu hreinsun við hnúta sem hafa aldrei sent notandaupplýsingar sínar. Aldurstakmarkið gildir enn ofan á það.
  staðfestingu. Hann tekur við óskemmdu afriti úr þessari útgáfu forritsins eða eldri, en ekki
  úr útgáfu með nýrri gagnagrunni.
Skjárinn listar hnútana sem bíða eyðingar þegar þú breytir síunum. **Clean Now** framkvæmir hreinsunina, eftir eina staðfestingu enn, og ekki er hægt að afturkalla hana. Uppáhaldshnútar, hunsaðir hnútar og hnútar með almennan lykil sem heyrst hefur í síðustu sjö daga eru aldrei fjarlægðir, hvað sem síurnar segja — þess vegna getur listinn yfir biðraðar hnúta verið styttri en þú býst við.

#### Debug Panel

Opnar flipana **Packets** og **App logs** til að skoða, sía og flytja út greiningarúttak. Sjá [Villuleitarskrár](debug-logs) fyrir alla leiðsögnina.

### Stillingar appsins

Kaflinn **App** á skjánum **Stillingar** stillir appið frekar en hnútinn, og birtist aðeins þegar þinn eigin hnútur er valinn. Hann geymir, í röð:

- **Allow analytics and crash reporting.** — velja eða hafna greiningu og hrunskýrslum. Aðeins í Google Play-útgáfunni.
- **Provide phone location to mesh** — deila staðsetningu þessa síma þegar hnúturinn hefur enga GPS-staðsetningu.
  Það þarf nákvæma staðsetningu: ef áætluð staðsetning er leyfð biður kveikja á þessu um nákvæma staðsetningu.
  Meðan síminn liggur kyrr hvílir GPS-ið sitt: eftir þrjár staðsetningar í röð á sama svæði, með þeirri nákvæmni sem hnúturinn þinn deilir staðsetningu sinni með, hættir appið að biðja um staðsetningu þar til síminn hreyfist, og hnúturinn heldur áfram að senda síðustu staðsetningu. GPS helst kveikt þegar engin rás deilir staðsetningu, með fullri nákvæmni, á Lost and Found-hlutverkinu, eða á síma án hreyfiskynjara.
- **Compact encoding for Cyrillic** — hvernig líkir stafir í heitum eru meðhöndlaðir.
- **Language**, **Theme** og **Units**. Auk ljóss, dökks og kvikra þema hefur **Theme** tvö **black and white**-þemu (ljóst: hvítur bakgrunnur og dökkur texti, dökkt: svartur bakgrunnur og ljós texti). Í þeim er allt innra byrði appsins í gráum tónum, þar með talin merki, línurit, litir hnúta og kortið. Gluggar og valmyndir geta enn sýnt nokkra liti. **Units** er metrakerfi, breskt/bandarískt eða fylgir kerfinu, og er
  færslan sem [Mælieiningar og staðstilling](units-and-locale) vísar þér á.
- **Show full message timestamps**.
- **Takmörk skyndiminnis tækjagagnagrunns**, sem ákveður hve margir gagnagrunnar útvarpa haldast á þessu tæki. Umfram takmörkin er gagnagrunni þess útvarps sem var síðast notað eytt, þar með töldum skilaboðum.
- **Flytja út rangetest-pakka**, **Flytja út alla pakka** og **Flytja út hnútagagnagrunn**. Pakkaskrárnar tvær enda á dálkunum **link**, **connected** og **replay**: hvernig útvarpið var tengt, hvenær sú tenging hófst og hvort útvarpið heyrði pakkann áður en forritið tengdist. Þeir eru tómir í línum sem skráðar voru í útgáfu fyrir 2.8.7.
- **Node Layout** — hversu mikil smáatriði hver röð á hnútalistanum sýnir.
- **Wi-Fi Provisioning for mPWRD-OS** — sjá [Tengingar](connections).
- **Message Filter** — felur innkomin skilaboð sem innihalda orð sem þú skráir. Án skráðra orða gerir hún ekkert.
- **System AI** — birtist aðeins þar sem aðgerðir appsins eru í boði; sjá [Aðgerðir appsins](app-functions).

Kaflinn **Permissions** er fyrir ofan **App**, svo notandi sem sleppti heimild í upphafsuppsetningunni geti farið aftur í hana. **Information** er fyrir neðan, með **Show Introduction**, **App Notifications**, **System Settings**, **About**, útgáfu appsins og **Chirpy Hop**, hlaupaleiknum. **Help & Documentation** lokar skjánum.

### Um appið

**Stillingar → About** geymir sjálfsmynd appsins sjálfs en ekki hnútsins, í þremur köflum:

- **What is MT_SW?** — stutt lýsing á verkefninu.
- **Apps** — opnast með **Need Hardware?**, snúningsrennu vinsælla tækja sem tengist þangað sem hægt er að kaupa eitt. Einnig er listuð GitHub-geymslan, útgáfa appsins sem keyrir, og **Acknowledgements** (sjá næsta kafla).
- **Project information** — tenglar á vefsíðuna, á þessi skjöl og á GNU GPL v3-leyfið sem appið er gefið út undir.

Fóturinn lýsir höfundarrétti og að appið sé frjáls hugbúnaður án ábyrgðar, sem þú mátt endurdreifa undir sama leyfi.

### Þakkir

Þessi kafli, sem er opnaður frá **About**, listar allt opið hugbúnaðarsafn sem appið inniheldur, með leyfi þess, búið til við smíði með AboutLibraries.

### Úrræðaleit á fjarstjórnun

- **"Could not reach node — try again or move closer."** Markhnúturinn gæti verið utan drægni eða án nettengingar, eða hann skráir ekki almenna lykilinn þinn sem stjórnunarlykil. Athugaðu **Admin Key**-færslurnar á markhnútnum.
- **"Connect to a radio to administer remote nodes."** Þinn eigin hnútur er ekki tengdur. Tengdu hann aftur af skjánum [Tengingar](connections).
- **Breytingar taka ekki gildi** — sumar stillingar þurfa endurræsingu til að taka gildi. Prófaðu aðgerðina Reboot eftir að þú vistar.

## Tengd efni

- [Stillingar — Tæki og notandi](settings-radio-user) — grunnstillingar hnútsins og notandasnið
- [Viðmiðunarhandbók um einingar](https://meshtastic.org/docs/configuration/module) — ítarleg skjöl um einingar á meshtastic.org
- [Algengar spurningar](https://meshtastic.org/docs/faq/) — algengar spurningar á meshtastic.org
