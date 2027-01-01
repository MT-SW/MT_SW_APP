---
title: Stillingar — Tæki og notandi
parent: Notendahandbók
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Stillingar — Tæki og notandi

Stilltu auðkenni notanda hnútsins, svæði og LoRa-breytur, hegðun staðsetningar og rafmagns, nettengingu og Bluetooth-tengingu, og öryggisstillingar.

## Hvernig þessir skjáir virka

Allt hér er á skjánum **Stillingar**. **User**, **LoRa**, **Channels** og **Security** eru
skráð þar beint, undir **Configuration**. **Device**, **Position**, **Power**, **Network**,
**Display** og **Bluetooth** eru einu þrepi neðar, undir **Stillingar → Uppsetning tækis**.
**Network** birtist aðeins á hnútum með Wi-Fi eða Ethernet, og **Bluetooth** aðeins á hnútum með Bluetooth.

Reiturinn **Leita í stillingum** efst á skjánum **Stillingar** finnur stillingu eftir nafni hennar, lýsingu eða tengdu orði, til dæmis *ttl* fyrir **Hop Limit**. Ef þú velur niðurstöðu opnast skjárinn sem geymir stillinguna, skrunar að henni og lýsir hana upp í smá stund. Meðan þú stjórnar fjarhnút sleppa niðurstöðurnar stillingum forritsins í þessum síma.

Án tengds hnúts opnast skjárnir samt og sýna stillingarnar sem síðast voru lesnar af þínum eigin hnút,
undir línunni *Tengdu tæki til að breyta þessum stillingum.* Stýringarnar eru óvirkar þar til hnútur tengist.

Stillingar nota venjulegar stillingarstýringar — fellivalmyndir, rofa og sleða:

| Stýring | Skjámynd |
|---------|------------|
| Fellivalmynd | ![Fellivalmyndarstilling, opin til að sýna listann yfir valkosti](../../assets/screenshots/settings_dropdown.png) |
| Rofi | ![Rofastilling í kveiktri stöðu](../../assets/screenshots/settings_switch.png) |
| Sleði | ![Sleðastilling með núverandi tölugildi sýnt](../../assets/screenshots/settings_slider.png) |

## Stillingar notanda

### Notandasnið

Á **Stillingar → User**. Skjárinn sýnir einnig lesvarða reitina **Node ID** og **Hardware model**.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Licensed amateur radio (Ham) | Kveiktu ef þú ert með leyfi til áhugamannafjarskipta. Kveikingin fer fram á bak við staðfestingarglugga, því leyfisskyldur hamur fjarlægir dulkóðunarlykla rásarinnar og sendir alla umferð sem ódulkóðaðan texta. Á fastbúnaði sem undirritar pakka bætir samantektin við að undirritaður NodeInfo tengi kallmerkið þitt við lykil hnútsins án þess að sanna að þú hafir leyfið, og að undirritun greini breytingar en geri umferð ekki einkamál né stöðvi endursendingu. Á þínum eigin hnút breytir þetta **Long Name** í **Call sign** (allt að 7 stafir) og bætir við sérstöku, valfrjálsu **Long Name** sem er bætt aftan við kallmerkið. Í fjarstjórnun helst reiturinn **Long Name** | Slökkt |
| Long Name | Nafnið sem hnúturinn þinn sendir út. Allt að 24 bæti á fastbúnaði 2.8 eða nýrri, og 39 á eldri fastbúnaði. Til að endurnefna annan hnút aðeins á þessu tæki, sjá [Birtingarnöfn](nodes#birtingarnöfn) | Stillt af fastbúnaðinum |
| Short Name | Allt að fjórir stafir | Stillt af fastbúnaðinum |
| Status Message | Stuttur, opinber frjáls texti um stöðu sem aðrir hnútar birta ásamt þínum hnút, allt að 80 bæti, hreinsaður með **✕** í reitnum. Hnúturinn sendir hann út á mesh-netið þegar þú breytir honum og aftur á 12 klukkustunda fresti. Krefst fastbúnaðar 2.7.20 eða nýrri, og er annars ekki til staðar | Tómt |
| Unmessageable | Merkir hnútinn sem óvaktaðan eða innviði, hnút sem enginn ætti að reyna að senda skilaboð til. Þetta app sýnir það með tákni á hnútalistanum. Fastbúnaður 2.6.9 eða nýrri þarf til að breyta því | Slökkt |

### Notkun breytinga

Fóturinn birtist um leið og þú breytir einhverju. **Discard** hendir breytingunni, og hinn hnappurinn skrifar hana á hnútinn: hann heitir **Save & restart** á þeim skjám sem fastbúnaðurinn notar með endurræsingu — Position, Network, Bluetooth, Security og flestir einingaskjáir — og **Save** alls staðar annars staðar.

Stöðuskilaboðin eru vistuð með sama **Save**, en þau endurræsa aldrei hnútinn — og, eins og annað á þessum skjá, er hægt að breyta þeim á fjarhnút sem þú stjórnar. Fyrir þinn eigin hnút er flýtileið meðan hann er tengdur: haltu inni hnútnum þínum í [hnútalistanum](nodes.md) og veldu
**Update status**. Eldri fastbúnaður og ótengdur hnútur hafa enga flýtileið — reiturinn sjálfur er enn leiðin inn.

## Device Config

Á **Stillingar → Uppsetning tækis → Device**. Þessar stillingar ákvarða hlutverk hnútsins á mesh-netinu og staðbundna hegðun vélbúnaðarins.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Button GPIO / Buzzer GPIO | Ítarlegt: á hvaða pinna notendahnappurinn og PWM-summarinn eru tengdir | 0 (sjálfgefið fyrir borðið) |
| Device Role | Hegðun hnúts: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** eða **Lost and Found**. Lýsing á völdu hlutverki birtist undir reitnum. Ef þú velur **Router** eða **Router Late** opnast gluggi þar sem þú staðfestir að þú hafir lesið leiðbeiningar um hlutverk tækis áður en **Accept** verður virkur | Client |
| Disable LED Heartbeat | Stjórnar blikkandi stöðuljósdíóðunni. Þrátt fyrir heitið er rofinn kveiktur meðan ljósdíóðan blikkar | Kveikt (LED blikkar) |
| Double Tap as Button | Meðhöndla tvísmell á studdum hröðunarmæli sem ýtingu á hnapp | Slökkt |
| Node Info Broadcast Interval | Hversu oft hnúturinn kynnir sig aftur. Fellivalmynd með föstum bilum: **Unset**, síðan 3 til 72 klukkustundir | 3 klukkustundir |
| Rebroadcast Mode | Hvaða pakka hnúturinn endurvarpar: **All**, **All Skip Decoding**, **Local Only**, **Known Only**, **None** eða **Core Portnums Only**. Lýsing á völdum ham birtist undir reitnum. **None** er ekki leyft með Router-hlutverkunum | All |
| Time Zone | POSIX-tímabeltisstrengur fyrir dagsetningar á skjá hnútsins og í skrá hans. **Use this device's time zone** fyllir hann inn úr símanum eða tölvunni sem keyrir appið, og **✕** hreinsar hann | Tómt |
| Triple Click Ad Hoc Ping | Senda staðsetningu á aðalrásina þegar ýtt er þrisvar á notendahnappinn | Kveikt |

## LoRa Config

Á **Stillingar → LoRa**. Þessar stillingar ákvarða hvar og hvernig hnúturinn sendir. Svæði, forstilling og handvirkar mótaldsstillingar eru á kortinu **Options**. Hitt er undir **Advanced**.

> ⚠️ **Mikilvægt:** Notkun án rétts svæðis getur brotið gegn staðbundnum reglum um fjarskipti. Sjá [leiðbeiningar um stillingu svæðis](https://meshtastic.org/docs/getting-started/initial-config) á meshtastic.org til að fá nánari upplýsingar.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Bandwidth (kHz) | Aðeins handvirkur hamur: bandbreidd rásarinnar í kHz, slegin inn beint. Á 2.4 GHz svæðinu býður appið í staðinn lista yfir bandbreiddir sem hnúturinn þinn styður, með **Default (812.5 kHz)** efst. Geymt gildi sem er ekki á þeim lista birtist sem *Unsupported* og hindrar vistun þar til þú velur studda bandbreidd | Frá forstillingu |
| Coding Rate | Aðeins handvirkur hamur: 5 til 8, nefnarinn í 4/n. Meiri afturvirkni kostar loftíma | Frá forstillingu |
| Coding Rate Override | Aðeins forstillingarhamur, fastbúnaður 2.7.18 eða nýrri: hækkar kóðunarhraða forstillingarinnar til að fá meiri villuleiðréttingu, en heldur bandbreidd hennar og dreifingarstuðli. Aðeins hraðar hærri en forstillingin sjálf eru í boði, og forstilling sem er þegar á 4/8 hefur enga. Hnútar á sömu forstillingu heyra enn hver annan, en hver pakki tekur lengri tíma í lofti og notar meira af vinnulotunni. Ef þú skiptir yfir í forstillingu sem uppfyllir yfirskriftina þegar núllstillist hún í sjálfgefið gildi forstillingarinnar | Sjálfgefið fyrir forstillingu |
| Frequency Override | Yfirskrifar reiknaða notkunartíðnina beint, í MHz. Hún leiðréttir ekki reiknaða gildið. Meðan hún er 0 sýnir reiturinn reiknaða tíðni með **Auto** við hliðina | 0 (nota reiknaða) |
| Frequency Slot | Hvaða rauf innan band svæðisins á að nota. Við 0 velur svæðið raufina, venjulega út frá heiti aðalrásarinnar, og reiturinn sýnir þá raufina með **Auto** við hliðina | 0 (sjálfvirkt) |
| Hop Limit | Hversu oft skilaboð mega endurtakast áður en þau hætta að vera send áfram, 0 til 7 | 3 |
| Ignore MQTT | Sleppa pökkum sem bárust um MQTT í stað lofts. Fastbúnaðurinn kveikir þetta sjálfkrafa þegar þú velur svæði með takmörkun á vinnulotu — ESB-böndin, Taíland og Úkraína 433 | Slökkt, þar til þú velur svæði með takmörkun á vinnulotu |
| OK to MQTT | Leyfa að pakkarnir þínir séu sendir áfram á MQTT af gáttum | Slökkt |
| Override Duty Cycle | Hunsar takmörkun svæðisins á vinnulotu. Ólöglegt á flestum svæðum; kveiktu aðeins þar sem leyfið þitt heimilar það | Slökkt |
| PA Fan Disabled | Slökkva á viftu magnarans. Birtist aðeins á vélbúnaði sem hefur hana | Slökkt |
| Presets | Málamiðlun milli hraða og drægni, skráð undir fullu nafni svo sem **Long Range - Fast**. Sjá [Mótaldsforstillingar](#mótaldsforstillingar) | Long Fast. Þegar hnútur á fastbúnaði 2.8 eða nýrri er fyrst stilltur á svæðið United States velur appið Long Turbo |
| Region | Lagalegt svæði fyrir tíðnisvið. Þú verður að stilla þetta áður en sent er. Á fastbúnaði 2.8 eða nýrri býr fyrsta svæðið sem er stillt einnig til auðkennislykil hnútsins og gefur honum nýtt hnútanúmer | Ekki stillt (verður að stilla) |
| RX Boosted Gain | Aukinn móttökuábati á SX126x-útvörpum; kostar örlítinn straum | Kveikt |
| Spread Factor | Aðeins handvirkur hamur: 5 til 12. Hærri dreifing nær lengra en er hægari. Á SX127x (RF95) útvörpum tekur fastbúnaðurinn ekki við 5 eða 6 og notar 11 í staðinn | Frá forstillingu |
| Transmit Enabled | Ef þetta er slökkt verður hnúturinn eingöngu móttakandi | Kveikt |
| Transmit Power | Í dBm. 0 notar hæsta afl sem er löglegt á svæðinu, sem hentar flestum hnútum | 0 (hámark svæðis) |
| Transparent Mode | Gerir hnútinn að hráu LoRa-mótaldi fyrir annað forrit, svo sem meshtasticd. Appið biður þig að staðfesta áður en kveikt er, því skilaboð, staðsetningar, uppfærslur hnúta og fjarstjórnun hætta að virka úr appinu meðan það er kveikt. Þú getur breytt því aðeins á hnútnum sem þú ert tengd(ur) við; fjarhnútur sem hefur það kveikt sýnir það aðeins til lestrar, því fjarstjórnun nær ekki til hnúts í gegnsæjum ham. Fastbúnaður sem styður það ekki hunsar stillinguna, og vistunin segir þér það. Sjá [Gegnsær ham](connections#gegnsæ-stilling) | Slökkt |
| Use Preset | Slökktu á þessu til að stilla **Spread Factor**, **Coding Rate** og **Bandwidth** sjálf(ur) í stað þess að taka þau úr mótaldsforstillingunni | Kveikt |

Listinn yfir forstillingar er einnig síaður eftir því sem lög svæðisins leyfa, þannig að forstilling sem er leyfð á einu svæði birtist ekki á öðru. Ef þú skiptir um svæði getur núverandi forstilling því orðið ólögleg — appið lagar það fyrir þig og skiptir yfir í sjálfgefna forstillingu svæðisins í stað þess að skilja eftir ónothæfa stillingu. Listi svæðanna sjálfur er síaður eftir því sem fastbúnaðurinn styður, þannig að svæðin sem bætast við í 2.8 birtast aðeins á 2.8 eða nýrra, ásamt því svæði sem hnúturinn er þegar stilltur á.

Sum svæði eru úthlutanir fyrir áhugamannafjarskipti þar sem aðeins leyfishafar mega nota forstillingarnar. Á fastbúnaði 2.8 eða nýrri þekkir appið þessi svæði og gerir allan listann **Presets** óvirkan þar til **Licensed amateur radio (Ham)** er kveikt fyrir hnútinn sem þú ert að stilla; textinn undir reitnum segir það meðan hann er óvirkur.

### Mótaldsforstillingar

Forstillingarnar Lite, Narrow, Medium Turbo og Tiny þurfa fastbúnað 2.8 eða nýrri — appið felur þær á eldri hnútum.

Þessi tafla notar stuttu heitin. Fellivalmyndin **Presets** skrifar hvert þeirra út í heild, svo sem **Long Range - Fast**, **Short Range - Turbo** og **Lite - Slow**.

Gildin í **SNR Limit** eru viljandi neikvæð. LoRa getur afkóðað merki *undir* hávaðagólfinu, þannig að því neikvæðari sem mörkin eru, því meira þolir forstillingin veikara og hávaðasamara merki (meiri drægni). Sjá [Hvernig merkismælirinn virkar](signal-meter) til að fá fulla skýringu.

| Forstilling | Drægni | Hraði | SNR Limit | Best fyrir |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21.9 kbps | −7.5 dB | Þétt þéttbýli með sjónlínu; gagnafrek forrit |
| Short Fast | ~3 km | 10.9 kbps | −7.5 dB | Þéttbýlishverfi; hús í nokkurra húsaraða fjarlægð |
| Short Slow | ~5 km | 6.25 kbps | −10 dB | Úthverfi, stutt drægni; miðlungsþétt byggð |
| Medium Fast | ~5 km | 3.52 kbps | −12.5 dB | Úthverfi; miðlungsþétt byggð |
| Medium Slow | ~8 km | 1.95 kbps | −15 dB | Úthverfi/sveit; miðlungs drægni með hægari hraða |
| Long Turbo | ~10 km | 1.34 kbps | −17.5 dB | Svipuð drægni og Long Fast en með 500 kHz bandbreidd; meiri afköst |
| Long Fast | ~10 km | 1.1 kbps | −17.5 dB | **Almenn notkun (sjálfgefið)** — jafnvægi milli drægni og hraða |
| Long Moderate | ~20 km | 0.34 kbps | −17.5 dB | Sveit með landslagi; sjaldgæf notkun |
| Lite Fast | ~5 km | 1.76 kbps | −12.5 dB | ESB 866 MHz SRD-bandið (125 kHz BW); sambærilegt við Medium Fast |
| Lite Slow | ~10 km | 0.98 kbps | −15 dB | ESB 866 MHz SRD-bandið (125 kHz BW); sambærilegt við Long Fast |
| Narrow Fast | ~5 km | 2.28 kbps | −7.5 dB | ESB 868 MHz bandið (62.5 kHz BW); forðast truflun frá öðrum tækjum |
| Narrow Slow | ~10 km | 1.30 kbps | −10 dB | ESB 868 MHz bandið (62.5 kHz BW); sambærilegt við Long Fast |
| Medium Turbo | ~5 km | 7.0 kbps | −12.5 dB | Eins og Medium Fast en með 500 kHz bandbreidd; ekki löglegt á öllum svæðum. Krefst fastbúnaðar 2.8 eða nýrri |
| Tiny Fast | ~10 km | 0.68 kbps | −7.5 dB | Áhugamannabönd sem takmarka notaða bandbreidd; þessar forstillingar nota 15.6 kHz. Krefst fastbúnaðar 2.8 eða nýrri, SX126x eða SX127x útvarps og TCXO upp á ±5 ppm eða betra |
| Tiny Slow | ~20 km | 0.33 kbps | −10 dB | Sömu takmarkanir á böndum og Tiny Fast, lengri drægni. Sömu kröfur um fastbúnað, hnút og TCXO |
| Long Slow | ~30 km | 0.18 kbps | −20 dB | Úrelt. Enn hægt að velja, en gæti verið fjarlægt í síðari útgáfu fastbúnaðar |
| Very Long Slow | ~40+ km | 0.09 kbps | −20 dB | Úrelt. Fastbúnaður 2.6.5 og nýrri styður hana ekki lengur |

#### Að velja mótaldsforstillingu

Mótaldsforstillingin stjórnar grundvallarmálamiðluninni milli **drægni** og **gagnahraða**:

- **Hægari forstillingar** nota meiri dreifingu, sem gerir merki afkóðanleg við veikari merkisstyrk (lægri SNR-mörk). Það þýðir lengri drægni en færri bæti á sekúndu.
- **Hraðari forstillingar** koma fleiri gögnum í hverja sendingu en krefjast sterkara merkis til að vera afkóðaðar.

**Hagnýt ráð:**

- **Þéttbýlt mesh (margir hnútar, stuttar vegalengdir):** Notaðu **Long Fast** (sjálfgefið) eða **Short Fast**. Meiri hraði þýðir minni þröng á loftinu þegar margir hnútar deila rásinni.
- **Dreifbýlt/strjált mesh (fáir hnútar, langar vegalengdir):** Notaðu **Long Moderate**. Drægni skiptir meira máli en hraði þegar hnútar eru langt hvor frá öðrum.
- **Samræmi við reglur ESB 866/868 MHz:** Notaðu **Lite Fast**, **Lite Slow**, **Narrow Fast** eða **Narrow Slow** — þær eru bjartsýnar fyrir SRD-/868 MHz bönd ESB með þrengri bandbreidd.
- **Fastir innviðatenglar:** Notaðu **Short Turbo** eða **Long Turbo** fyrir sérstaka punkt-í-punkt tengla með góðum loftnetum og sjónlínu.
- **Blönduð umhverfi:** Haltu þig við **Long Fast** — það er sjálfgefið val samfélagsins og tryggir samhæfni við aðra á þínu svæði.

Allir hnútar á sömu rás verða að nota sömu mótaldsforstillingu. Hnútar með ósamstæðar forstillingar geta ekki átt samskipti, jafnvel þótt þeir deili sömu tíðni og dulkóðunarlykli.

Drægnisáætlanirnar í töflunni [Mótaldsforstillingar](#mótaldsforstillingar) gera ráð fyrir sléttu landslagi og hóflegum loftnetum. Hæðarkostur (hæðarbrún, þak) eykur virka drægni mikið. Vel staðsettur Router með Long Fast getur oft staðið sig betur en hnútur við jörð með Long Slow.

## Display Config

Á **Stillingar → Uppsetning tækis → Display**. Þessar stillingar stjórna **skjá hnútsins sjálfs**, ekki skjá appsins.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| 12 Hour Clock | Sýna klukku hnútsins á 12 klukkustunda sniði í stað 24 klukkustunda | Slökkt |
| Always point north | Birtist aðeins fyrir hnút á fastbúnaði eldri en 2.7.1, eða meðan stillingin er enn kveikt. Fastbúnaður 2.7.1 og nýrri hunsar hana: gerð áttavitans er valin á hnútnum sjálfum, í valmyndinni **Compass** hans | Slökkt |
| Bold Heading | Teikna texta fyrirsagnar skjásins feitletraðan | Slökkt |
| Carousel Interval | Hversu oft hnúturinn færir sig sjálfkrafa á næsta skjá: **Unset** (aldrei), eða 15 sekúndur til 15 mínútur | Unset |
| Compass Orientation | Snúningsfrávik fyrir áttavitarósina: **0°**, **90°**, **180°** eða **270°**, hvert með **Inverted** afbrigði | 0° |
| Display Mode | Skipulag skjásins: **Default 128x64 screen layout**, **Optimized for 2 color displays**, **Inverted top bar for 2 color displays** eða **TFT Full Color Displays** | Default, eða litur á hnútum með litaskjá |
| Display Units | **Metric** eða **Imperial** á skjá hnútsins | Metric |
| Flip Screen | Snúa skjánum við fyrir öfuga uppsetningu | Slökkt |
| Long Node Names | Sýna full nöfn hnúta á skjá hnútsins í stað stuttra nafna. Birtist fyrir fastbúnað 2.7.13 og nýrri | Slökkt |
| Message Bubbles | Teikna skilaboð á skjá hnútsins sem blöðrur. Birtist fyrir fastbúnað 2.7.19 og nýrri | Kveikt fyrir litaskjá sem er 200 pixlar eða stærri, annars slökkt |
| OLED Type | Yfirskrifar sjálfvirka greiningu OLED-skjásins: **Detect Automatically**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** eða **SH1107 Rotated** | Detect Automatically |
| Screen on for | Hversu lengi skjárinn er upplýstur eftir ýtingu á hnapp eða móttekin skilaboð: 15 sekúndur til 1 klukkustund, eða **Always On** | 10 mínútur |
| Wake Screen on tap or motion | Kveikja á skjánum þegar hnúturinn er snertur eða færður. Krefst hröðunarmælis | Slökkt |

## Position Config

Á **Stillingar → Uppsetning tækis → Position**. Þessar stillingar ákvarða hvaðan staðsetning hnútsins kemur og hversu oft hún er deild.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Broadcast Interval | Lengsti tími sem hnúturinn líður án þess að senda út staðsetningu sína: **Unset**, eða 1 mínúta til 72 klukkustundir | 1 klukkustund |
| Fixed Position | Senda út handslegna **Latitude**, **Longitude** og **Altitude** í stað lifandi GPS-staðsetningar. **Stilla eftir staðsetningu þessa tækis** fyllir þær inn úr símanum eða vafranum sem keyrir appið. Á Android, þegar forritið hefur ekki aðgang að nákvæmri staðsetningu, biður það fyrst um hann og þú velur nákvæma eða áætlaða. Hnappurinn sem stillir fasta staðsetningu eftir staðsetningu þinni virkar nú líka í tölvu. | Slökkt |
| GPS Enable GPIO / GPS Receive GPIO / GPS Transmit GPIO | Ítarlegt: pinnarnir sem GPS-eining sem bætt er við er tengd við. Falið á borðum þar sem framleiðandinn tengdi GPS, nema pinni þegar hafi gildi | 0 |
| GPS Mode | **Enabled**, **Disabled** eða **Not Present**. Falið meðan **Fixed Position** er kveikt | Fer eftir vélbúnaðinum |
| Minimum Distance | Í metrum. Með **Smart Position** kveikt, hversu langt þú þarft að færa þig áður en útsending er talin | 100 m |
| Minimum Interval | Með **Smart Position** kveikt, stysta bilið milli útsendinga þegar fjarlægðin er náð | 5 mínútur |
| Position Flags | Hópur gátreita sem velja hvaða reitir fylgja staðsetningu, svo sem hæð, viðmiðun og nákvæmni, gervitungl í sjónlínu og tímastimpill | **Altitude**, **Altitude is Mean Sea Level**, **Vehicle speed**, **Vehicle heading**, **DOP**, **Number of satellites** |
| Smart Position | Senda út út frá hreyfingu frekar en eingöngu eftir klukkunni | Kveikt |
| Update Interval | Hversu oft hnúturinn biður GPS-ið um staðsetningu. Falið meðan **Fixed Position** er kveikt | 2 mínútur |

## Power Config

Á **Stillingar → Uppsetning tækis → Power**. Þessar stillingar skipta rafhlöðuendingu fyrir aðgengi.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| ADC multiplier override | Kveikja á handvirkri leiðréttingu á spennumælingum rafhlöðu | Slökkt |
| ADC Override | Leiðréttingarstuðullinn sjálfur, sýndur aðeins meðan yfirskriftin er kveikt | — |
| Battery INA_2XX I2C Address | Vistfang ytri aflmælis af INA-gerð, ef hann er settur í | 0 |
| Minimum Wake Time | Stysti tími sem hnúturinn helst vakandi eftir að hann vaknar | 10 sekúndur |
| Power Saving | Sofa eins mikið og hægt er. Á Tracker- og Sensor-hlutverkunum nær þetta einnig til LoRa-útvarpsins. Ekki fyrir hnút sem þú notar með appinu, eða hnút án notendahnapps | Slökkt |
| Shutdown on Power Loss | Hversu löngu eftir að ytra rafmagn er fjarlægt slekkur hnúturinn á sér. **Unset** slekkur á þessu, og gildi undir 30 sekúndum eru hækkuð í 30 | Unset |
| Super Deep Sleep Duration | Hversu lengi dýpsta svefnástandið varir | — |
| Wait for Bluetooth Duration | Hversu lengi beðið er eftir að sími tengist áður en hnúturinn sefur | 1 mínúta |

## Network Config

Á **Stillingar → Uppsetning tækis → Network**, á hnútum með Wi-Fi eða Ethernet. Þegar hnúturinn er
á neti sýnir kortið **Current connections:** efst **Wi-Fi IP:** eða **Ethernet IP:** hans.

> ⚠️ **Viðvörun:** Ef þú kveikir á **WiFi Enabled** eða **Ethernet Enabled** lýkur Bluetooth-tengingunni milli símans þíns og hnútsins. Tengdu aftur yfir netið á eftir af skjánum [Tengingar](connections), eða slökktu aftur á Wi-Fi á skjá hnútsins sjálfs eða yfir USB. Ef þú vistar þennan skjá endurræsist hnúturinn líka alltaf.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Address Mode | **DHCP**, eða **Static** með fjórum vistfangsreitum sem fylgja á eftir | DHCP |
| Ethernet Enabled | Nota snúrutengingu. Birtist aðeins á vélbúnaði sem hefur Ethernet | Slökkt |
| IP / Gateway / Subnet / DNS | Fast vistfang, sýnt aðeins þegar **Address Mode** er **Static** | — |
| NTP Server | Þjónn fyrir tímasamstillingu | `meshtastic.pool.ntp.org` |
| Password | Lykilorð netsins. Birtist aðeins þegar **WiFi Enabled** er kveikt | — |
| Rsyslog Server | Fjarlægur skráningarþjónn | — |
| SSID | Heiti netsins sem tengst er við. Birtist aðeins þegar **WiFi Enabled** er kveikt. **Pick a Wi-Fi network from the list** sýnir 2.4 GHz netin í kringum símann eða tölvuna (núverandi net er efst, lás merkir net með lykilorði). Eftir að þú velur net með lykilorði spyr sérstakur gluggi um það, og eftir **Connect** fær útvarpið netið og lykilorðið í einu og tengist því (eins og **Send**); net án lykilorðs tengist strax. Appið les aldrei vistuð lykilorð símans. **Scan Wi-Fi QR code** fyllir það og **Password** út frá venjulegum Wi-Fi QR-kóða; á Android fyllir það þau á sama hátt ef síminn er lagður að Wi-Fi NFC-merki meðan þessi skjár er opinn, og appið býðst til að opna kerfisstillingar ef NFC er slökkt | — |
| UDP broadcasting | Deila mesh-umferð með öðrum hnútum yfir staðarnetið | Slökkt |
| WiFi Enabled | Tengja hnútinn við Wi-Fi | Slökkt |

![Network Config með slegnu inn föstu IPv4-vistfangi](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth Config

Á **Stillingar → Uppsetning tækis → Bluetooth**, á hnútum með Bluetooth.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Bluetooth Enabled | Kveikja eða slökkva á Bluetooth hnútsins | Kveikt, nema á sumum hnútum með litaskjá |
| Fixed Pin | PIN-númer til pörunar, notað með **Fixed PIN**. Verður að vera sex tölustafir frá 100000 til 999999, svo núll fremst er ekki leyft. Reiturinn verður rauður og **Save** er óvirkt þegar þú hefur breytt PIN-númerinu í ógilt gildi, eða þegar **Pairing Mode** er **Fixed PIN** og PIN-númerið er ógilt | 123456 |
| Pairing Mode | **Random PIN**, **Fixed PIN** eða **No PIN (Just Works)** | **Random PIN** á hnútum með skjá, **Fixed PIN** á hnútum án skjás |

## Security Config

Á **Stillingar → Security**. Skjárinn er skipt í kort: **Packet authenticity**, **Direct Message Key** (lyklapar hnútsins þíns), **Admin Keys**, **Logs** og **Administration**.

| Stilling | Lýsing | Sjálfgefið |
|---------|-------------|---------|
| Admin Key | Almennir lyklar sem mega stjórna þessum hnút í fjarstjórnun, allt að þrír | Enginn |
| Backup Keys | Vista dulkóðað öryggisafrit af lyklum hnútsins í þessum síma. Aðeins fyrir þinn eigin hnút, og ekki í skjáborðsappinu | — |
| Debug Logs | Senda lifandi villuleitarskráningu um raðtengi, og skoða og flytja út skrár hnúta með staðsetningu afmáðri yfir Bluetooth | Slökkt |
| Delete Key Backup | Fjarlægja geymt öryggisafrit lykla úr þessum síma | — |
| Managed Device | Læsir allri Configuration-listanum, ekki aðeins rásum — hver stilling á hnútnum verður lesanleg eingöngu og aðeins stjórnandi getur breytt einhverju. Aðeins hægt að velja þegar **Admin Key** geymir 32 bæta lykil, og vistun án nokkurs 32 bæta stjórnlykils slekkur á því. Appið athugar aðeins lengdina, svo staðfestu að tæki stjórnanda hafi samsvarandi einkalykil áður en þú kveikir á þessu. Ef allir stjórnlyklar tapast er eina leiðin til baka að þurrka hnútinn með [Web Flasher](https://flasher.meshtastic.org) | Slökkt |
| Private Key | Einkalykill hnútsins þíns (meðhöndla af varúð). Afmáður þegar þú skoðar annan hnút í fjarstjórnun — fastbúnaðurinn sendir hann ekki | Búinn til af hnútnum |
| Protection level | Hvernig óundirritum pökkum er meðhöndlað: **Strict — Require authentication**, **Balanced — Prefer authenticated** eða **Compatible — Accept unsigned**. Krefst fastbúnaðar sem styður undirritun pakka; **Strict** biður um staðfestingu | Compatible |
| Public Key | Almenni lykill hnútsins þíns (aðeins til lestrar) | Leiddur af einkalyklinum |
| Regenerate Private Key | Gefur út nýtt lyklapar fyrir þennan hnút, á bak við staðfestingu. Sérhver jafningi sem þekkti gamla lykilinn þinn þarf að læra þann nýja | — |
| Restore Keys | Skrifa öryggisafrit lykla aftur á hnútinn (tiltækt þegar afrit er til) | — |
| Serial Console | Raðstjórnborð yfir Stream API | Kveikt |

### Lockdown Mode

Lokun dulkóðar geymslu tækisins og krefst lykilsetningar fyrir hverja tengingu. Hún krefst
fastbúnaðar sem styður hana; línan birtist ekki annars.

> ⚠️ **Viðvörun:** Ekki er hægt að endurheimta lykilsetninguna. Ef hún tapast þarf að þurrka tækið til að fá aðgang aftur,
> og það eyðir lyklum þess, rásum og stillingum.

Þegar þú kveikir á þessu er beðið um að stilla og staðfesta lykilsetningu, og að staðfesta að **hún læsir villuleitarportinu (SWD) á vélbúnaði þar sem læsingin tekur gildi**. Þessi hluti er ekki hægt að afturkalla úr appinu. Ef lokun er slökkt seinna afkóðar það geymsluna og endurræsir tækið, en portið helst læst. Til að opna það aftur þarf fulla flísþurrkun með villuleitartæki, sem eyðir öllu á tækinu.

Ásamt lykilsetningunni stillir þú mörkin sem ljúka lotu sjálfkrafa:

| Reitur | Hvað hann gerir |
|---|---|
| Boots remaining | Hversu margar ræsingar tækisins ópið ástand lifir af. Byrjar í 50 |
| Hours until expiry | Líftími opins ástands eftir klukkunni |
| Session cap (minutes) | Hámark á spennutíma tækisins í hverri ræsingu fyrir opið ástand. 0, sjálfgefið, þýðir engin takmörk |

Þegar þetta er virkt segir línan *Active — storage encrypted, this connection authenticated* þegar opnað er, eða *Active — enter your passphrase to unlock this connection* þegar ekki er. **Lock Now**
lýkur núverandi lotu samstundis. Endurteknar rangar lykilsetningar eru takmarkaðar með biðtíma áður en þú getur reynt aftur.

## Tengd efni

- [Stillingar — Einingar og stjórnun](settings-module-admin) — valfrjálsar eiginleikaeiningar og stjórnun tækis
- [Merkismælir](signal-meter) — hvernig mótaldsforstillingar hafa áhrif á þröskulda gæða merkis
- [LoRa-uppsetning](https://meshtastic.org/docs/configuration/radio/lora) — ítarleg LoRa-stillingarhandbók á meshtastic.org
- [Upphafleg uppsetning](https://meshtastic.org/docs/getting-started/initial-config) — leiðbeiningar um uppsetningu svæðis á meshtastic.org
