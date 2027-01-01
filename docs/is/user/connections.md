---
title: Tengingar
parent: Notendahandbók
nav_order: 2
last_updated: 2027-01-01
description: Tengdu símanum, tölvunni eða vafranum við mesh-hnút um Bluetooth, USB, TCP/IP eða WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Tengingar

MT_SW styður margar flutningsaðferðir til að eiga samskipti milli símans eða tölvunnar og hnúts.

## Bluetooth (BLE)

Bluetooth Low Energy er sjálfgefin og algengasta tengiaðferðin á Android.

### Para tæki

1. Kveiktu á hnútnum. Flestir hnútar senda út Bluetooth um leið og þeir ræsast, svo engin paringarstilling þarf að virkja. Hnútar með litaskjá eru afhentir með slökkt á Bluetooth, svo kveiktu fyrst á því í valmynd hnútsins á skjánum.
2. Opnaðu forritið og farðu á flipann **Tengjast**.
3. Ýttu á **Leita að Bluetooth-tækjum**. Hnútar í nágrenninu birtast á listanum.
4. Veldu hnútinn þinn af listanum.
5. Android biður þig um að para. Ef hnúturinn er með skjá sýnir hann sex stafa PIN-númer. Skrifaðu það inn í Android-gluggann. Ef hnúturinn er án skjás er PIN-númerið `123456`.

![Leit að Bluetooth-tækjum, með fundnum hnúti á listanum](../../assets/screenshots/connections_bluetooth_scan.png)

### Tengjast með QR-kóða eða NFC-merki

Sumir hnútar fylgja með tengikóða, prentuðum á miða eða sýndum á skjá hnútsins. Skannaðu hann með myndavél símans, eða opnaðu fljótandi hnappinn á flipanum **Tengjast**, ýttu á **Skanna tengikóða QR** og beindu honum að kóðanum. Sami hnappur tekur líka við tengli sem er límdur inn sem vefslóð. Kóði getur líka komið af NFC-merki: haltu símanum við merki sem geymir tengilinn á forminu `meshtastic://meshtastic/connections`, eða veldu fyrst **Skanna tengikóða NFC** í hnappinum. Forritið spyr hvort tengjast eigi og sýnir vistfang hnútsins, ásamt paringar-PIN-númerinu ef kóðinn geymir það. Ýttu á **Tengjast** og forritið afritar PIN-númerið og parar. Upp að Android 16 setur forritið PIN-númerið inn fyrir þig, og ef Android hafnar því spyr paringarglugginn í staðinn; á Android 17 spyr paringarglugginn og þú límir númerið inn.

Kóði sem er ekki tengikóði fyrir MT_SW, eða með vistfang sem forritið getur ekki notað, sýnir „Þessi kóði er ekki tengikóði fyrir MT_SW.“ og tengist ekki neinu. Netvistfang þarf hýsil og USB-vistfang þarf heiti tengis. PIN-númer í kóðanum sem eru ekki sex tölustafir á bilinu 100000 til 999999 (þannig að ekkert núll er fremst) er hunsað og paringin spyr um það eins og venjulega.

Til að búa til tengikóða fyrir hnútinn sem þú ert tengdur við, pikkaðu á **Prenta merki** á tengikortinu. Það prentar tengimerki á Niimbot D110 eða B1 merkjaprentara, á sama hátt og [tengiliður er prentaður sem nafnmiði](nodes#printing-a-name-tag), með nöfnum hnútsins við hliðina á kóðanum undir SCAN TO CONNECT-borða á öllum lengdum merkja. Neðsta línan segir hvernig skönnun kemur á tengingu (Bluetooth, Wi-Fi eða Ethernet, með „PIN“ þegar kóðinn inniheldur það) og bætir við auðkenni hnútsins þar sem það passar; kort B1 er með auðkenni hnútsins á sér línu og 70 mm merkið segir hvernig skönnun kemur á tengingu undir stutta heitinu, með auðkenni hnútsins í ræmunni neðst. Hnappurinn birtist í Android síma með Bluetooth, fyrir hnút tengdan um Bluetooth eða net; USB-tenging hefur engan kóða til að deila.

> 🔒 **Öryggi:** Þegar hnúturinn er tengdur með Bluetooth og parar með föstu PIN-númeri á bilinu 100000 til 999999, geymir kóðinn það PIN-númer, og hver sem skannar miðann getur parað við hnútinn. Slökktu á **Hafa með paringar-PIN** í prentglugganum til að prenta eingöngu vistfangið. PIN-númerið er aldrei prentað sem texti og forritið setur það aldrei og breytir því aldrei. Hnútur sem er tengdur í gegnum net, eða parar með slembnu PIN-númeri eða engu, fær kóða án PIN-númers.

Til að breyta paringaraðferðinni, eða kveikja á Bluetooth fyrir hnút sem er afhentur með því slökkt, opnaðu **Stillingar → Stillingar tækis → Bluetooth**. Sjá [Stillingar — Tæki og notandi](settings-radio-user). Frekari upplýsingar eru í [Bluetooth-stillingum](https://meshtastic.org/docs/configuration/radio/bluetooth) á meshtastic.org.

Notaðu flutningsvalið, röð hnappa undir tengingarkortinu, til að skipta á milli Bluetooth, Net og USB (aðeins eitt er virkt í einu):

![Tengjaskjárinn með flutningsvalinu sem sýnir Bluetooth, Net og USB](../../assets/screenshots/connections_transport_filters.png)

Á vélbúnaði án Bluetooth LE sleppir valið **Bluetooth**, og á vélbúnaði án USB-hýsils sleppir það **USB**. Þegar **Net** er eini flutningurinn sem eftir er, er valið falið.

> 💡 **Ábending:** Ef hnúturinn þinn birtist ekki, athugaðu hvort hann sé þegar tengdur við annan síma, eða utan drægis.

Skjárinn nefnir allt á hlið forritsins sem hindrar leit, ásamt lagfæringunni:

| Það sem þú sérð | Hvað það þýðir |
|---|---|
| Kort sem biður um **Tæki í nágrenni** | Heimildin hefur ekki verið veitt. **Veita heimild** biður um hana; þegar Android hættir að spyrja verður hnappurinn **Opna stillingar**. |
| **Bluetooth er slökkt** | Millistykkið er óvirkt — kortið opnar Bluetooth-stillingar. |
| **Bluetooth-leit þarf líka staðsetningarþjónustu** | Aðeins Android 11 og eldra: heimildin er veitt en kerfisrofinn fyrir staðsetningu er slökktur. |
| Ekkert kort, og **Engin Bluetooth-tæki fundust** undir fyrirsögninni | Ekkert hér hindrar leitina. Hnúturinn er utan drægis, slökktur eða þegar tengdur annars staðar. |

Skýringin er á kortinu, ekki á leitarhnappnum: ef þú hefur hafnað heimildinni einu sinni, spyr það að ýta á **Leita að Bluetooth-tækjum** Android aftur beint.

### Staða tengingar

Táknið **Tengjast** á leiðarstikunni sýnir stöðu tengingarinnar með lit:

| Tákn | Staða | Lýsing |
|------|-------|-------|
| 🟢 | Tengt | Virkur tengill við hnútinn. Merkið sýnir flutninginn sem er í notkun: Bluetooth, Wi-Fi eða USB |
| 🟠 | Tengist | Er að tengjast, hleður stillingum hnútsins og hnútalistanum, eða tengist aftur eftir rof með niðurtalningu að næstu tilraun |
| 🔴 | Ekki tengt | Engin virk tenging, eða forritið hætti að reyna eftir villu. Ýttu á **Tengjast** til að reyna aftur |
| 🟡 | Tæki í svefni | Hnútur með orkusparnað sleit Bluetooth-tengilinn til að sofa. Forritið bíður eftir að hann vakni og tengist aftur, það er ekki villa |

Þetta eru fjögur ástönd sem forritið notar. „Tæki í svefni“ er eðlilegt við orkusparandi stillingar og krefst engra aðgerða.

Þegar tengst er sýnir stöðuvísir núverandi stöðu tengingarinnar. Ýttu á **Hætta að tengjast** til að hætta við tilraunina:

![Staða tengingar](../../assets/screenshots/connections_connecting.png)

Stöðulínan nefnir skrefið sem er í gangi: tengist tækinu, og svo hleðst stillingin og hnútalistinn. Skref sem tekur minna en hálfa sekúndu er sleppt í staðinn fyrir að blikka. Eftir rof telur það niður að næstu tilraun. **Bíður eftir tengingu** þýðir að annar hluti forritsins notar tenginguna, svo sem uppfærsla á fastbúnaði yfir USB; tengingin byrjar þegar því lýkur. Þegar tilraun mistekst, segir lína undir henni hvers vegna:

| Skilaboð | Hvað á að gera |
|---|---|
| Tæki fannst ekki | Kveiktu á hnútnum og færðu þig nær. |
| Ekki tókst að tengjast | Aftengdu hnútinn frá öðru forriti eða tæki. Annars skaltu færa þig nær, eða gleyma hnútnum í Bluetooth-stillingunum og para aftur. |
| Tækið þarf pörun | Parðu þegar kerfið biður um það, með PIN-númerinu á skjá hnútsins, eða föstu PIN-númeri ef það er stillt. |
| Tækið hafnaði tengingunni | Yfirleitt vantar pörun: reyndu aftur og skrifaðu PIN-númerið inn þegar það er beðið um það. |
| Pörun mistókst | Athugaðu PIN-númerið og paraðu aftur. |
| Tengingin rofnaði | Færðu þig nær. Forritið heldur áfram að reyna. |
| Bluetooth er slökkt | Kveiktu á því. Á Android 11 og eldra nefnir skilaboðin líka staðsetningarþjónustu, sem leit þarf þar. |

Villutexti stýrikerfisins fer í atburðaskrá forritsins, ekki á kortið.

Þegar tenging er komin sýnir tengingarkortið nafn hnútsins og útgáfu fastbúnaðar, styrk merkisins yfir Bluetooth, og LoRa-mótaldsforstillingu og svæði, til dæmis „Long Range - Fast · United States“. Hnútur með sérsniðnar mótaldsstillingar sýnir **Sérsniðið** í stað forstillingar. Ýttu á forstillingarlínuna til að opna LoRa-skjáinn.

Ef enginn hnútur hefur verið valinn ennþá, stendur **Ekkert tæki valið** á tengingarkortinu. Rúða sem hefur ekkert að sýna segir það undir fyrirsögninni, með ábendingu:

| Rúða | Það sem hún sýnir |
|---|---|
| Bluetooth | **Engin Bluetooth-tæki fundust**, og „Gakktu úr skugga um að þú sért innan drægis tækisins.“ Byrjaðu leit úr fyrirsögninni. |
| Net | **Engin netfæki fundust**, og „Gakktu úr skugga um að þú sért tengd/ur sama neti og tækið.“ Sýnt aðeins á meðan ekkert hefur fundist og **Nýleg netfæki** er tómt. **Bæta við tæki handvirkt…** er fyrir neðan. |
| USB | **Engin USB-tæki fundust**, og „Tengdu tæki með USB-gagnastreng til að nota raðtengingu.“ Í vafra stendur **Engin raðtæki bætt við**, sem vísar á **Bæta við raðtæki…**. |

### Úrræðaleit fyrir Bluetooth

- **Hnútur fannst ekki:** Slökktu á Bluetooth og kveiktu aftur á því. Á Android 11 og eldra skaltu líka athuga að staðsetningarþjónustur kerfisins séu kveiktar. Þær útgáfur skila ekki leitarniðurstöðum án þeirra.
- **Bluetooth-leit gat ekki hafist:** Reyndu aftur, og slökktu og kveiktu á Bluetooth ef það endurtekur sig.
- **Tengingin rofnar:** Færðu þig nær hnútnum; athugaðu truflanir.
- **Pörun mistókst, eða pörun kláraðist ekki:** Athugaðu að heimildin **Tæki í nágrenni** sé veitt, og paraðu síðan aftur.
- **Pörun hafnað:** Gleymdu tækinu í Bluetooth-stillingum Android og reyndu aftur.
- **Ekki tókst að koma á stöðugri tengingu eftir endurteknar tilraunir:** Forritið hætti að reyna eftir þrjár misheppnaðar handabandstilraunir. Hnútur sem heldur áfram að mistakast hér hrynur yfirleitt við endurtengingu. Slökktu og kveiktu á hnútnum, og ýttu síðan á hann aftur á flipanum **Tengjast** til að byrja á nýrri tilraun.

## USB-raðtenging

USB-tengingar eru þráðbundinn valkostur, gagnlegur fyrir tölvu eða þegar Bluetooth er ekki í boði.

### Uppsetning

1. Tengdu hnútinn við símann með USB-gagnastreng. Hleðslustrengir bera engar gagnalínur og hnútur á slíkum streng birtist aldrei á listanum.
2. Forritið biður um USB-heimild. Ýttu á **Leyfa**.
3. Tengingin kemst á sjálfkrafa.

> ℹ️ **Athugasemd:** USB-tengingar krefjast OTG-stuðnings í Android-tækjum.

### Úrræðaleit fyrir USB

- **USB-heimild hafnað:** Taktu hnútinn úr sambandi og settu hann aftur í. Android spyr aftur við endurtengingu.
- **Enginn hnútur á listanum:** Athugaðu að strengurinn beri gögn en ekki bara rafmagn, og að síminn styðji OTG.

## TCP/IP (Net)

Sumir mesh-hnútar styðja Wi-Fi/Ethernet, sem gerir TCP-tengingar mögulegar um staðarnetið þitt. Komdu hnútnum fyrst á netið þitt. Tengstu við hann um Bluetooth eða USB, opnaðu **Stillingar → Stillingar tækis → Net**, og undir **Wi-Fi-valkostir** kveiktu á **WiFi virkt** og skrifaðu inn **SSID** og **Lykilorð**. Netskjárinn birtist aðeins fyrir hnúta sem vélbúnaðurinn styður Wi-Fi eða Ethernet fyrir. Þegar hnúturinn hefur vistfang skaltu koma aftur og tengjast honum í gegnum netið.

### Tengjast um netið

1. Gakktu úr skugga um að hnúturinn sé á sama staðarneti og síminn eða tölvan.
2. Á flipanum **Tengjast**, veldu **Net** í flutningsvalinu.
3. Veldu hnútinn á einn af tveimur leiðum:
   - **Leita að netfæki**: kveiktu á þessu til að finna sjálfkrafa hnúta sem auglýsa sig á staðarnetinu (mDNS / `_meshtastic._tcp`). Fundin tæki birtast á listanum; ýttu á eitt til að tengjast.
   - **Bæta við tæki handvirkt…**: skrifaðu inn IP-vistfang hnútsins (eða hýsilheiti) og gátt (sjálfgefið: `4403`), eða `ws://` eða `wss://` vefslóð til að ná til hans um WebSocket (sjá hér að neðan).
4. Áður notuð netvistföng eru munuð undir **Nýleg netfæki** til endurtengingar (ýttu og haltu inni til að fjarlægja eitt).

### WebSocket

Hnútur sem fastbúnaðurinn þjónar WebSocket-símaviðmótinu svarar á `/api/v1/ws`. Útgefinn fastbúnaður þjónar því ekki ennþá. Skrifaðu vistfangið inn sem vefslóð, til dæmis `ws://192.168.1.50` eða `wss://meshtastic.local:9443`. Slóðin er sjálfgefið `/api/v1/ws`, og gáttin fer í vefslóðina, svo gáttarreiturinn er ekki notaður. Hnútar nota sjálfundirritað skírteini sem forritið treystir ekki, svo á Android og tölvu tengstu með `ws://`.

Ef hnúturinn hefur ekkert á `/api/v1/ws`, segir forritið að fastbúnaður hans styðji ekki WebSocket-tengingar ennþá og að uppfæra fastbúnaðinn eða tengjast um TCP. Ef hann hafnar tengingunni af öðrum ástæðum, eða vistfangið hefur aðra slóð, segir forritið að athuga að slóðin sé `/api/v1/ws` og að fastbúnaður hnútsins hafi WebSocket-viðmótið. Forritið hafnar WebSocket-vistfangi á gátt `4403`, TCP-viðmóti hnútsins, og einnig vistfangi þar sem tengiðgerðin passar ekki við gáttina: `ws://` á `443` eða `9443`, gáttunum sem fastbúnaðurinn þjónar TLS á. Vistföng sem eru eingöngu ólík í hástöfum í tengiðgerð eða hýsli, eða í sjálfgefinni gátt (`80` fyrir `ws://`, `443` fyrir `wss://`) eru sama tækið.

Netleit notar mDNS, sem virkar aðeins þegar bæði síminn og hnúturinn eru á sama undirneti. Ef síminn er alls ekki á Wi-Fi, varar forritið við að netleit gæti ekki fundið neitt. Á Android 17 og nýrra þarf forritið **Staðarnets-heimild** til að ná til hnúts á þínu eigin Wi-Fi yfirleitt, ekki bara til að finna hann, svo það virkar ekki að skrifa vistfangið inn handvirkt til að sniðganga hafnaða heimild. Veittu hana af kortinu á Net-rúðunni, eða úr hlutanum **Heimildir** í **Stillingum**. Hnútur á opinberu vistfangi, eða sá sem er náð um VPN, þarf enga heimild.

### Hvenær á að nota TCP

- Hnúturinn er á sama staðarneti
- Prófun með hermdum hnúti
- Umhverfi þar sem Bluetooth hefur truflanir

### Wi-Fi-uppsetning fyrir mPWRD-OS

**Stillingar → Wi-Fi-uppsetning fyrir mPWRD-OS** er sérstakt og þrengra verkfæri. Það sendir Wi-Fi-innskráningargögn um Bluetooth til **mPWRD-OS** tækja eingöngu, með þeirra eigin samskiptareglum. Það stillir ekki Wi-Fi á venjulegum mesh-hnút. Það er í boði á Android, tölvu og vef.

1. Opnaðu skjáinn og bíddu meðan forritið leitar um Bluetooth, og ýttu síðan á tækið þitt á listanum. Hver lína sýnir heiti tækisins og styrk merkisins, ásamt Bluetooth-vistfangi þess þar sem stýrikerfið gefur það upp (Android, og tölva á Linux). Á macOS, iOS og í vafra felur stýrikerfið vistfangið, svo veldu eftir heiti. Ýttu á **Leita aftur** ef tækið er ekki á listanum. Í vafra opnar **Velja tæki** lista vafrans.
2. Tengill sem nefnir tæki með vistfangi sýnir það vistfang og hnappana **Tengjast** og **Hætta við** fyrst. Berðu vistfangið saman við það sem er á tækinu, og ýttu síðan á **Tengjast**. Þar sem stýrikerfið gefur ekki upp vistföng er ekki hægt að nota tengilinn: skjárinn segir það og þú velur tækið sjálf/ur.
3. Ýttu á **Leita að netum**, og veldu síðan net af listanum **Tiltæk net**, eða kveiktu á **Falið net** og skrifaðu heitið inn í **Heiti nets (SSID)**.
4. Skrifaðu **Lykilorð** inn og ýttu á **Nota**.
Þegar tækið tengist netinu sýnir skjárinn **Tæki tengt** með **IP-vistfangi** sínu (**IP ekki tiltækt** ef það gaf það ekki upp), og kortið **Ljúka uppsetningu tækis** með sjálfgefinni innskráningu og hnappnum **Opna SSH-biðlara**. Skráðu þig inn um SSH til að breyta sjálfgefnu notandanafni og lykilorði.

Ef leitin skilar **Engin net fundust** eða mistekst alveg, færðu símann nær tækinu og leitaðu aftur. Ef **Ekki tókst að nota Wi-Fi-stillinguna** birtist, athugaðu lykilorðið og reyndu aftur.

## Eftir fyrstu tengingu

Að vera tengd/ur er ekki það sama og að geta sent.

Hnútur fer frá verksmiðju án LoRa-svæðis stilltu, og hann sendir ekki fyrr en þú stillir það. Í fyrsta skipti sem þú tengist slíkum hnút opnar forritið leiðsagða uppsetningu, og flipinn **Tengjast** sýnir kortið **Stilltu svæðið þitt** sem opnar hana aftur. Uppsetningin byrjar á kynningu (**Næst**, eða **Ekki núna** til að hætta) og leiðir þig í gegnum fjögur val áður en samantekt kemur:

1. **Svæði.** Leitaðu á listanum að svæðinu þar sem þú ert. Forritið stingur upp á því sem passar við tungumála- og svæðisstillingar þínar; staðfestu það eða veldu annað. **Næst** er óvirkt þar til svæði hefur verið valið.
2. **Forstilling.** Mótaldsforstillingin ræður drægi og hraða netsins, og allir á netinu nota sömu. **Vista** skrifar svæðið og forstillinguna saman. Á fastbúnaði eldri en 2.8 endurræsist hnúturinn eftir vistun, og uppsetningin heldur áfram þegar hann tengist aftur.
3. **Heiti.** Skrifaðu inn nöfnin sem aðrir sjá í hnútalistum sínum og á kortum sínum. Á fastbúnaði sem býður það hefur síðan einnig **Stöðuskilaboð**. **Vista** skrifar nöfnin, og **Sleppa** heldur áfram án þess að vista. Leyfishafar sleppa þessari síðu.
4. **Net í nágrenni.** Á hnúti með [Mesh-merkinu](discovery#mesh-beacon) einingunni, kveiktu á **Hlusta eftir merkjum** til að halda boðum frá netum í nágrenninu, og ýttu síðan á **Taka þátt** eða **Bæta við rás** á því neti sem þú hefur heyrt í.

Uppsetningin skrifar aðeins á hnútinn sem þú ert tengd/ur við, og aðeins meðan sú tenging helst. Ef þú lokar uppsetningunni opnar forritið hana ekki aftur fyrir þann hnút af sjálfu sér. Þegar svæðið er stillt birtist kortið ekki lengur. Stillingaskjárinn hefur línu fyrir þitt eigið tæki sem segir **Stilla tæki** þar til svæðið er stillt, og **Breyta stillingum tækis** eftir það.

Þegar svæðið er stillt varar flipinn þig líka við ef hnúturinn getur bara tekið á móti: kort **Sending er óvirk**, sem segir „Þetta tæki getur tekið á móti en mun ekki senda neitt yfir LoRa.“ Ýttu á það til að opna LoRa-skjáinn og kveikja aftur á **Sending virk**. Óstillt svæði stöðvar nú þegar sendingu hnútsins, svo forritið nefnir það fyrst og heldur sendikortinu til baka þar til þú hefur stillt svæði.

Þessi kort birtast aðeins fyrir hnútinn sem þú ert tengd/ur við þegar hann er ekki í stýrðri stillingu og stillingar hans er hægt að breyta.

Frekari upplýsingar eru í [Stillingar — Tæki og notandi](settings-radio-user#lora-config).

### Gegnsæ stilling

Hnútur í gegnsærri stillingu er tækið fyrir annað forrit, eins og meshtasticd. Hann sendir hrá LoRa-ramma til þess forrits og gerir ekkert annað, svo skilaboð, staðsetningar, hnútauppfærslur og fjarstjórnun stjórnanda virka ekki úr forritinu.

Þegar þú tengist hnúti þar sem gegnsæ stilling er kveikt, sýnir forritið tilkynningu með tveimur valkostum:

- **Slökkva** tekur gegnsæju stillinguna af og skilur allar aðrar LoRa-stillingar eftir eins og þær voru. Þetta stöðvar hvern hýsil sem notar hnútinn sem tæki sitt. Forritið tilkynnir árangur þegar hnúturinn staðfestir að stillingin sé slökkt. Ef hnúturinn segir hana enn kveikta, eða svarar ekki, segir tilkynningin það og býður upp á **Reyna aftur**.
- **Hafa kveikt** lokar tilkynningunni. Kortið **Gegnsæ stilling er kveikt** er áfram á flipanum **Tengingar** út tenginguna; ýttu á það til að opna tilkynninguna aftur. Tilkynningin birtist líka næst þegar þú tengist hnútnum.

Meðan gegnsæ stilling er kveikt kemur í stað skrifgluggans skilaboð um að sending sé óvirk, og endursending eða viðbrögð eru hafnað með sömu ástæðu. Svar sem er skrifað í skilaboðatilkynningu er líka hafnað, og tilkynning segir hvers vegna.

Þú getur líka breytt stillingunni á **Stillingar → LoRa**, á kortinu **Ítarlegt**, fyrir hnútinn sem þú ert tengd/ur við. Að slökkva þar er staðfest á sama hátt: tilkynningin les stillinguna til baka og tilkynnir niðurstöðuna. Að kveikja er líka staðfest: vistun klárast þegar hnúturinn tilkynnir að gegnsæ stilling sé kveikt. Fastbúnaður sem styður ekki gegnsæja stillingu hunsar stillinguna, og vistunin segir það þá.

Ef þú skiptir um rásir með tengli eða QR-kóða, eða flytur inn stillingarskrá, helst gegnsæi hamurinn óbreyttur á hnútnum.

## Aðlagandi tilkynningar

Á Android 16 og nýrra er **Stillingar** með línunni **Aðlagandi tilkynningar** rétt fyrir ofan upplýsingahlutann (við hlið tilkynningastýringar forritsins). Hún setur eitt atriði sem þú velur í stöðustikuna og þjónustutilkynninguna:

- **Staða netsins:** allt um hnútinn þinn — tenginguna, hversu margir hnútar eru á netinu, ólesin skilaboð, rafhlöðu, keyrslutíma, álag á rás og loftími, umferð (send, móttekin, gölluð, tvítekin, endursend), hávaðastig og vélbúnaðarálag: örgjörvi (CPU), RAM, flass, PSRAM og styrkur Wi-Fi-merkis (hvað sem hnúturinn gefur upp). Stöðustikan sýnir hnúta á netinu, eins og `5/12`.
- **Fylgstu með hnúti:** valins hnúts rafhlaða, merki, hlutverk, álag á rás og loftími, umferð og álag á örgjörva og minni (það sem hnúturinn sendi síðast), hvenær heyrðist í honum síðast, stökk hans og fjarlægð frá þínum hnúti. Stöðustikan sýnir rafhlöðu hans, eða hversu langt er síðan heyrðist í honum þegar hann gefur ekki upp rafhlöðu. Veldu hnútinn af lista þar sem uppáhald er fyrst, síðan sá sem heyrðist síðast, eða leitaðu að honum eftir heiti.

Ýttu á línuna til að byrja á einni, skipta yfir í hina, eða stöðva. Aðeins ein er í gangi í einu, og hún er slökkt þar til þú byrjar hana. Á upplýsingum hnúts byrjar **Fylgjast með í aðlagandi tilkynningum** að fylgjast beint með þeim hnúti.

Meðan ein er í gangi segir línan hvað hún sýnir og hefur hnappinn **Stöðva**, og þjónustutilkynningin sjálf hefur aðgerðina **Stöðva aðlagandi tilkynningar**. Hvort tveggja lýkur henni og skilur tækið eftir tengt; tilkynningin fer aftur í venjulegt tengiástand sitt og netsstatistík.

Ef tengingin rofnar heldur hún áfram að ganga og sýnir tengistöðuna þar til hnúturinn er kominn aftur. Aftenging, skipti á hnútum, eða eyðing eða hunsun fylgda hnútsins stöðvar hana. Ef línan segir að aðlagandi tilkynningar séu slökktar fyrir forritið, sýnir Android þær sem venjulega tilkynningu þar til þú leyfir þær í kerfisstillingum.

## Hegðun við endurtengingu

Forritið tengist aftur við síðasta valda hnútinn við ræsingu. Þú getur skipt um flutning af flipanum **Tengjast** hvenær sem er.

Hnútur þjónar einni WebSocket-tengingu í einu. Þegar annað forrit tekur hana („Annað forrit tók WebSocket-tengingu þessa tækis“), eða hnúturinn lokar henni vegna skilaboðs sem var of stórt, tengist forritið ekki sjálft aftur, jafnvel þegar netið kemur aftur. Tengstu aftur af flipanum **Tengjast** til að taka hana til baka.

Til að aftengjast, ýttu á aftengingarhnappinn á flipanum **Tengjast**:

![Aftengjast hnútnum](../../assets/screenshots/connections_disconnect.png)

## Flýtistillingarreitur

Á Android geturðu bætt reit **MT_SW_APP** við Flýtistillingar: dragðu niður tilkynningaskjáinn, ýttu á breytingarhnappinn (blýantinn), og dragðu reitinn á sinn stað.

- **Tengt** - reiturinn er kveiktur og sýnir stutt heiti hnútsins þíns. Ýttu á hann til að aftengjast, eins og aftengingarhnappurinn á flipanum **Tengjast**.
- **Tengist** - reiturinn er kveiktur og segir „Tengist“. Ýttu á hann til að hætta við.
- **Ekki tengt** eða **Tæki í svefni** - reiturinn er slökktur. Ýttu á hann til að tengjast aftur við hnútinn sem þú valdir síðast.
- **Ekkert tæki valið** - ýttu á reitinn til að opna flipann **Tengjast** og velja hnút.

Aftenging gleymir valda hnútnum, svo eftir aftengingu opnar reiturinn flipann **Tengjast**. Ef Android leyfir ekki forritinu að tengjast aftur í bakgrunni, opnar reiturinn forritið í staðinn og tengingin hefst þaðan. Á læstum síma biður reiturinn þig fyrst um að opna.

## Tengingar á tölvu

Á tölvu (Linux/macOS/Windows) styður forritið:
- **Bluetooth (BLE)** — um Kable-safnið; virkar á macOS, Linux og Windows
- **USB-raðtenging** — helsta þráðbundna tengiaðferðin
- **TCP/IP** — fyrir hnúta á neti, eða [WebSocket](#websocket) með `ws://` vefslóð

Sjá [Skjáforritið](desktop) fyrir upplýsingar um hvert stýrikerfi og flýtilykla.

## Tengingar í vafra

Vefforritið nær í tæki um Bluetooth- og raðviðmót vafrans sjálfs, og um [WebSocket](#websocket) á netinu, svo það sem er í boði fer eftir vafranum:

| Flutningur | Virkar í |
|---|---|
| Bluetooth | Chrome, Edge og Opera á Windows, macOS, ChromeOS og Android. Chrome á Linux þarf `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-raðtenging | Chrome, Edge og Opera á tölvu. |
| Net | Allir vafrar, til hnúts sem þjónar WebSocket-símaviðmótinu. Vafri getur ekki opnað TCP-tengingu á gátt `4403`. |

Valið sýnir aðeins þá flutninga sem þessi vafri hefur, og kort nefnir hvað vantar og hvaða vafrar hafa það. Firefox og Safari hafa hvorki Bluetooth né raðtengingu, svo þeir bjóða aðeins **Net**.

- **Bluetooth:** **Leita að Bluetooth-tækjum** opnar val vafrans á tækjum. Að velja hnút þar er valið sjálft, og forritið tengist strax. Hnútur sem þarf pörun lætur kerfið biðja um PIN-númer hans, það sem er á skjá hnútsins eða fasta PIN-númerið hans.
- **USB-raðtenging:** vafrinn sýnir aðeins þau tengi sem þú hefur leyft þessari síðu að nota, svo hnútur sem er tengdur birtist ekki sjálfkrafa. **Bæta við raðtæki…** opnar val vafrans á tengjum, síað að USB-raðflögum og borðum sem hnútar nota, og tengist því tengi sem þú velur. **Sýna öll raðtengi…** opnar það ósíað. Þekkt borð birtist með nafni, eins og RAK4631, og önnur tengi eftir flögu eða USB-auðkenni.
- **Net:** **Bæta við tæki handvirkt…** tekur `ws://` eða `wss://` vefslóð, eða einfaldan hýsil. Einfaldur hýsill á gátt `443` eða `9443`, gáttunum sem fastbúnaðurinn þjónar TLS á, tengist með `wss://`, og á gátt `80` með `ws://`; á annarri gátt notar hann `wss://` þegar síðan sjálf var opnuð um `https://`, og `ws://` annars. Á meshtasticd notaðu gátt `9443`: venjulega `HTTPPort` hlustar aðeins á hnútinn sjálfan nema `HTTPBindAll` sé stillt. IPv6-vistfang fer í hornklofa, til dæmis `[fd00::1]`. Það er engin netleit í vafra. `wss://` vistfang þarf að samþykkja skírteini hnútsins fyrst: opnaðu `https://` og vistfang og gátt hnútsins í flipa, til dæmis `https://192.168.1.50:9443`, og samþykktu aðvörunina. Chrome spyr um heimild fyrir staðarnetsaðgang í fyrsta skipti sem síða sem var opnuð um `https://` nær í hnút; sumir vafrar loka á `ws://` vistfang frá slíkri síðu, svo notaðu `wss://` þar. Vafri segir ekki síðunni hvers vegna WebSocket mistókst, svo skilaboð forritsins telja upp hvað á að athuga fyrir vistfangið sem það reyndi.

## Tengd efni

- [Byrjun](onboarding) — uppsetning við fyrstu ræsingu og heimildir
- [Stillingar — Tæki og notandi](settings-radio-user) — Bluetooth-, svæðis- og netstillingar
- [Skilaboð og rásir](messages-and-channels) — sendu fyrstu skilaboðin þegar hnúturinn er tengdur
- [Hnútar](nodes) — sjáðu hverjir aðrir eru á netinu þínu
- [Skjáforritið](desktop) — upplýsingar um tengingar sem eru sérstakar fyrir tölvu
- [Studd tæki](https://meshtastic.org/docs/hardware/devices) — full skrá yfir samhæfa hnúta á meshtastic.org
