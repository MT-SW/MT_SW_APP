---
title: Kat ak pwen wout
parent: Gid Itilizatè
nav_order: 6
last_updated: 2026-12-22
description: Gade pozisyon nœud yo sou kat la, kreye ak pataje pwen wout, jere kouch kat yo, Planifikatè sit ak sondaj siyal, epi kontwole pataj pozisyon ak konfidansyalite.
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

# Kat ak pwen wout

Ekran Kat la montre pozisyon jeyografik nœud yo sou mesh ou a, ansanm ak pwen wout ki pataje yo.

Nan aplikasyon web la kat la, kat nœud yo, tras yo, kat traceroute la ak kat dekouvèt la mache sou MapLibre, e [Planifikatè sit](#planifikatè-sit) ak [kouch kat yo](#kouch-kat-la) mache la tou. Fichye ki enpòte ak estimasyon kouvèti dire jiskaske ou rechaje oswa fèmen onglè navigatè a, e fichye `.kmz` pa kapab enpòte. Kat ki pa konekte ak entènèt ak telechajman teren yo sèlman nan aplikasyon Android ak òdinatè.

## Gade kat la

Kat la montre:
- **Pozisyon nœud yo** — mak ki gen koulè pou chak nœud ki rapòte yon kote
- **Pwen wout** — pwen enterè pataje
- **Pozisyon ou** — kote GPS ou ye kounye a

### Mak nœud yo

Chak nœud ki rapòte yon pozisyon parèt kòm yon mak **etikèt nœud** ki montre kout non nœud la. Etikèt la gen koulè idantite pwòp nœud la (yon koulè ki estab ki sòti nan nimewo nœud la) — menm etikèt ki sou lis nœud yo, kidonk yon nœud parèt menm jan pa tout kote. Koulè mak la **pa** montre si nœud la an liy oswa pa an liy. Lè pozisyon yon nœud chanje dirèk, mak li a klinye yon ti kout tan. Lè ou tape yon etikèt, detay nœud la louvri.

### Kontwòl kat la

- **Zoom** — pensèt oswa itilize bouton +/-
- **Deplase** — trennen pou eksplore
- **Sant** — tape bouton kote a pou swiv pozisyon ou
- **Tap nœud** — tape yon mak nœud pou wè detay

Baryè flotan an bay aksè rapid a bousòl la, chwazè tip kat ak kouch yo, filtre nœud yo, Planifikatè sit la, ak swivi kote a. Tape bousòl la pou remete nò anwo, oswa tape bouton kote a pou swiv pozisyon aktyèl ou. Pandan kat la ap swiv ou, bousòl la mete kenbe direksyon an limen oswa etenn, kidonk kat la vire ak telefòn nan. Sou vèsyon **Google Play** yon bouton aktyalize rantre ak yo pandan yon kouch rezo ap parèt; sou **FOSS** ak **Òdinatè**, aktyalize yon kouch rezo nan pwòp liy li nan fèy kouch yo.

![Baryè flotan kat la ak bousòl, filtre, aktyalizasyon ak kontwòl kote](../../assets/screenshots/map_controls_overlay.png)

### Filtre kat la

Tape bouton filt nan baryè flotan an pou louvri **Filtre kat**. **Afichaj** kontwole sa ki desine: **Sèlman favori yo**, **Montre pwen wout yo**, **Montre sèk presizyon yo**, ak yon glisyè ki kache nœud yo pa tande depi lontan. **Wòl nœud yo** se yon chip pou chak wòl aparèy, plis **Tout** pou montre tout wòl; yon chip chwazi vle di wòl sa a parèt. **Nœud yo** redui seleksyon an ankò ak **Kache nœud ki pa an liy**, **Montre sèlman nœud dirèk yo**, **Sèlman siyen**, **Sèlman chifre**, **Ekskli MQTT**, **Montre nœud ignore yo**, ak **Enkli enkoni** — menm règ yo ki nan [bouton filt lis nœud yo](nodes).

Yon pwen sou bouton filt la vle di omwen yon filtre ap kache nœud — verifye li anvan ou konkli mesh la trankil. Etenn **Montre pwen wout yo** kache tout pwen wout, menm pa pa ou. **Montre nœud ignore yo** ajoute yo sou kat la olye de montre sèlman yo — kontrèman ak **Montre sèlman nœud ignore yo** nan lis nœud yo.

## Gade mesh AR

Gade mesh la desine nœud yo ak pwen wout yo sou kamera telefòn nan, chak nan direksyon ak wotè kote li ye, ak distans li ak laj pozisyon li. Li bezwen yon kamera dèyè ak yon kapte oryantasyon, kidonk li parèt sèlman sou telefòn Android ki gen de yo, sou vèsyon Google Play ak FOSS tou. Li pa disponib sou Òdinatè. Lè ou louvri l, li mande aksè kamera epi apre sa lokalizasyon.

Tape bouton gade mesh la (**Louvri gade mesh**) nan mitan bouton kat yo, akote planifikatè a, pou wè tout mesh la. Gade a louvri premye kòm **panorama teren an**: liy ciel tout alantou jan li parèt depi kote nœud ou ye (pozisyon ak wotè li), ak nœud yo plase kont li. Ou chanje kote ak bouton "Soti nan": nœud ou (default), telefòn sa a, nenpòt lòt nœud ki gen yon pozisyon, oswa yon pozisyon ou antre manyèlman. Wotè antèn lan kalkile pa default nan altitid nœud la ("Soti nan nœud") e ou ka mete l manyèlman (2, 5, 10, 20, 30 m). Nœud yo desine tankou sou kat la (yon badj ki gen koulè ak non kout la) ak yon kontou **vèt** lè yo kanpe anwo ti mòn ki devan yo, ak yon kontou **wouj** lè yon ti mòn kache yo. Trennen pou vire gade a, chwazi laj teren an (2, 5, 15, 25, 40, 80 oswa 100 km; li sèlman chaje teren), ak apa, "Nœud jiska" (25, 50, 100, 200, 500 oswa 1000 km; 100 km nan default; nœud ki pi lwen pase laj teren an desine toujou, e yo kache yo sèlman pa mòn andedan teren chaje a), epi tape yon nœud pou louvri detay li. "Opsyon" mete wotè antèn nœud yo ki montre yo, faktè orizon radyo a (4/3, oswa 1 pou yon sèl jeyometrik), chan vizyon an (60°–360°), ak montre sèlman nœud ki nan vi a ak non yo. Nan "Opsyon" ou ka limen tou **Batiman** (etenn nan default): liy ciel la leve pa batiman OpenStreetMap yo. Ou telechaje yo yon sèl fwa ("Telechaje batiman yo", toupre aparèy ou konekte a: tout batiman jiska 15 km, sèlman wo yo — uit etaj oswa 20 m ak plis — nan 25, 50 oswa 100 km) epi yo li yo sou aparèy la, kidonk louvri panorama a rete rapid; "Efase batiman sove yo" retire yo. Se sèlman jewometri: yon nœud ki nan vi ka toujou deyò pòtè radyo a, sa profil lyen nan planifikatè a deside. Teren an sòti nan menm sous ak planifikatè a (entènèt nesesè) ak metòd la sòti nan gade Orizon MeshRF (GPL-3.0). Ikòn kamera anwo a chanje nan gade kamera ki dekri pi ba a, epi retounen soti nan kamera a retounen nan panorama a. Yon tras oswa yon traceroute louvri dirèkteman nan gade kamera a. Gade a filtre ak menm paramèt **Filtre kat** ki sou kat la. Meni tap ak kenbe lis nœud yo, paj detay yon nœud, fèy bousòl li, jounal pozisyon li, ak kat traceroute louvri gade a tou. Lè yo louvri l sou yon nœud, li montre sèlman nœud sa a, plis tras oswa wout ou te soti ladann. Panorama a vire ak telefòn nan (bouton **Bousòl**; tape gade a etenn bousòl la pou ou ka gade ak men ou). Bouton **Deplase** montre menm kat ak kat prensipal la (kouch debaz, zoom, nœud yo kòm badj ki gen koulè) ak yon kwa nan mitan: deplase l epi lage, epi panorama a refèt soti nan nouvo kote a, kote ki nan zòn nan (**Retounen nan nœud mwen** remete kote default la). Swich **Sèlman favori yo** nan "Opsyon" montre sèlman nœud favori yo. Nœud ki pa rapòte yon pozisyon egzak resevwa **sèk presizyon**: yon sèk sou tè sou kat Deplase a, yon oval ki gen gwosè dout la nan panorama a; etenn yo nan "Opsyon". Laj, wotè antèn yo, faktè orizon radyo a ak laj nœud yo sonje. Gade a itilize menm koulè ak rès aplikasyon an. "Opsyon" yo gen tou **Teren san entènèt**: bouton "Sove teren" sove sou aparèy la teren ki antoure kote ou ap gade soti a, pou chak laj jiska sa ki chwazi nan "Konbyen teren pou sove" (2, 5, 15, 25, 40, 80 oswa 100 km; 100 km nan default) (li pran de dizèn a plizyè dizèn MB, e gwosè a parèt). Teren sove a mache san entènèt, e panorama a ak planifikatè lyen an itilize l tou; "Efase teren sove a" retire l. Aparans teren an (kòt ki lis, bram nan vallée, tèks wòch, forè, limyè cho nan solèy ki ba) depann de paramèt **Kalite panorama** nan "Plis opsyon": _Otomatik_ (default: kòmanse ak pi bon an epi desann pou kont li lè imaj la tranble), _Pi bon_, _Trè bon_ oswa _Bon_ (limyè). Yon chwa manyèl etenn mòd otomatik la. Ti mòn yo gen yon degrade vè ak yon kontou limyè; tèks wòch ak forè (grenn ak forè nwa sou kòt yo) limen separeman ak paramèt **Tèks wòch ak forè** (etenn nan default).

- **Tape** yon nœud pou louvri paj detay li, oswa yon pwen wout pou louvri enfòmasyon li.
- **Kenbe dwèt sou** yon nœud oswa yon pwen wout pou jwenn li. Gade a di konbyen pou vire ak enkline, telefòn nan fè tik pandan ou vire pi pre, epi li klinye yon fwa lè ou sou sib la.
- Yon nœud ki gen yon ensètitid pozisyon ki kouvri pwòp kote ou pa gen yon direksyon serye, kidonk li ale sou radar ki anba a. Pwente telefòn nan an ba pou agrandi radar la.
- Jeofans pwen wout yo gen yon kontou, e gade a di lè ou nan yonn.
- Sesyon [sondaj siyal](#sondaj-siyal) ki montre sou kat la pentire sou tè otou ou, nan menm koulè yo, jiska 300 m. Pandan yon sondaj ap anrejistre, gade a di sa ak konte lekti li yo, pou ou ka mache yon wout epi gade kouvèti a ranpli.

Lè pozisyon telefòn ou pa gen altitid, sib yo parèt nan menm nivo ak ou epi gade a di elevasyon an apwoksimatif. San aksè kamera, oswa lè telefòn nan twò cho, gade a kontinye kòm bousòl.

## Pwen wout

Pwen wout yo se pwen enterè pataje, ke tout moun sou mesh ou a ka wè.

### Kreye yon pwen wout

Nœud ou a dwe konekte — kat la inyore yon kenbe dwèt lè li pa konekte, paske sove yon pwen wout vle di difize l.

1. Kenbe dwèt sou kat la nan kote ou vle a.
2. Antre yon non ak yon deskripsyon si ou vle.
3. Chwazi yon ikòn/emoji pou pwen wout la.
4. Tape **Voye** pou pataje l ak mesh la.

Pwen wout yo toujou difize bay tout mesh la sou kanal prensipal la. Kontrèman ak yon mesaj, yon pwen wout pa kapab adrese yon sèl kanal oswa voye kòm mesaj dirèk.

### Pwopriyete pwen wout

| Pwopriyete | Deskripsyon |
|----------|-------------|
| Non | Idantifikatè kout (maksimòm 29 karaktè) |
| Deskripsyon | Deskripsyon opsyonèl ki pi long |
| Ikòn | Emoji mak vizyèl sou kat la |
| Bloke | Si li bloke, se sèlman kreyatè a ki ka modifye oswa efase l |
| Ekspirasyon | Dat ak lè opsyonèl pou retire l otomatikman |
| Jeofans | Zòn opsyonèl pou alèt antre/sòti — gade [Jeofans pwen wout](#jeofans-pwen-wout) |

### Ekspirasyon pwen wout

Yon pwen wout rete jiskaske yo efase l, sòf si ou limen **Ekspire** nan editè pwen wout la. Swich la kòmanse ekspirasyon an uit èdtan pi devan; chanje l ak chwazè **Dat** ak **Lè**. Lè lè sa a pase, pwen wout la retire, sa ki bon pou mak tanpwoblèm tankou pwen randevou, danje, oswa kote pou rankontre.

Pwen wout ki ekspire yo kache otomatikman sou kat la pou yo pa anmèdre ekran an. Kont ekspirasyon an baze sou lè egzak ou chwazi a, pa yon dire depi lè pwen wout la te kreye oswa resevwa.

### Jeofans pwen wout

Nenpòt pwen wout ka defini tou yon **jeofans** — yon zòn alèt — pou ou oswa lòt moun jwenn yon notifikasyon lè yon nœud antre oswa soti nan li:

1. Mete yon **radyis jeofans** ak chip preset yo (oswa **Etenn** pou dezaktive), oswa tape **Mete zòn sou kat** epi tape kat la nan plas kote sèk la ap rive alantou pinèt la (yon radyis pa w).
2. Yon fwa yon rejyon mete, baskile **Avèti lè antre** ak/oswa **Avèti lè soti**.
3. Si ou vle, limen **Sèlman favori yo** pou limite alèt yo a nœud ou favori yo.

Piske pwen wout yo (ak jeofans yo) difize bay tout mesh la, se sèlman **kreyatè a** ki resevwa alèt pa default. Si yon lòt moun pataje yon pwen wout jeofans ak ou, detay li ofri yon opsyon **Avèti m sou travèse yo** pou ou ka resevwa alèt antre/sòti tou.

### Jere pwen wout yo

- Tape yon pwen wout pou wè non li, deskripsyon li ak radyis jeofans li. Sou vèsyon **Google Play** premye tap la louvri bul enfòmasyon mak la — tape bul la pou louvri pwen wout la menm
- **Pwen wout ki bloke** yo ka chanje sèlman sou mesh la pa nœud ki bloke yo
- Pwen wout ki pa bloke yo ka modifye pa nenpòt manm mesh pandan ou konekte ak yon nœud — sove a revwa pwen wout la
- Konfime yon efasman retire pwòp kopi ou. Pou retire l tou sou kat tout lòt moun, chwazi **Efase pou tout moun** nan bwat dyalòg efasman an; bwat sa a parèt sèlman pou yon pwen wout ou kapab modifye (ki pa bloke, oswa ki bloke pa ou) epi sèlman pandan ou konekte

## Kouch kat la

Tape ikòn kouch yo sou kat la pou louvri **Jere kouch kat yo**. Li enpòte pwòp kouch ou yo nan fòma `.kml`, `.kmz` oswa GeoJSON, tou ak kouch sou tè KMZ (imaj ki gen referans jeyografik, tankou tuile topo oswa lè ki sòti nan eksportasyon), ki pandye nan limit yo deklare. Ajoute youn ak chwazi yon fichye ak **Ajoute kouch**, louvri yon fichye ak MT_SW, oswa pataje l nan aplikasyon an soti nan yon lòt aplikasyon. Yon fichye ki louvri oswa pataje konsa refize si li gen plis pase 50 MB (10 MB pou GeoJSON). **Ajoute kouch rezo** pran olye de sa yon non ak yon URL `https://` ki mennen nan yon fichye KML oswa GeoJSON (`http://` mache tou sou Òdinatè, men sou Android sèlman pou `localhost`); kouch sa a gen answit pwòp bouton aktyalize l nan fèy la. Fèy la defile kòm yon sèl paj, kidonk lis kouch yo rete aksesib anba yon lis long rejyon telechaje. Sou vèsyon **Google Play** bouton aktyalize baryè a retelechaje tout kouch rezo vizib yo an menm tan.

Gwosè yon kouch limite pou pwoteje memwa: yon kouch GeoJSON ki gen plis pase 10 MB ak yon KML oswa KMZ ki gen plis pase 50 MB refize lè yo enpòte yo epi yo pa desine, e yon fichye `.json` ki pa GeoJSON refize. Sou vèsyon **Google Play**, yon kouch ki gen plis detay pase kat la gen plas pou desine l pa desine, e yon mesaj rele non kouch la.

Kouch enpòte yo parèt nan yon lis ak yon bouton pou montre/kache chak yonn ak yon opsyon pou retire l. Chak kouch — enpòte oswa ansanm konstwi — gen pwòp glisyè opasite li pandan li limen, kidonk yon kouch ka vin pal olye de sèlman etenn. Sa mache sou vèsyon Google Play, vèsyon FOSS, ak **Òdinatè**, ki pataje menm depo kouch ak menm chwazè fichye a.

### Planifikatè sit

**Planifikatè sit** estime kouvèti RF pou yon transmetè epi desine l sou kat la kòm yon kouch ki gen koulè. Louvri l ak bouton Planifikatè sit nan baryè kat la, oswa soti nan paj detay yon nœud ak **Estime kouvèti** (parèt sèlman pou nœud ki gen yon pozisyon ki konnen). Fòm nan gen kat seksyon:

- **Sit / Transmetè**: non, latitid ak longitid, **Pouvwa TX (W)**, **Frekans (MHz)**, **Wotè antèn (m)**, ak **Gain antèn (dBi)**. Chip tankou **Itilize pozisyon nœud aktyèl la** ak **Itilize sant kat la** ranpli kowòdone yo.
- **Resevwa**: **Sansiblite resevwa (dBm)** ak **Wotè resevwa (m)**.
- **Opsyon simulasyon**: **Laj maksimòm (km)**, soti nan 1 rive 150.
- **Afichaj**: **Palèt koulè**.

Tape **Estime kouvèti** pou kouri l. Aplikasyon an kalkile estimasyon an pwòp li, lè l sèvi ak modèl pwopagasyon ITU-R P.1812 sou teren Mapterhorn, sou Google Play, FOSS, Òdinatè, ak aplikasyon web la menm jan. Teren an telechaje premye fwa yon zòn estime, kidonk etap sa a bezwen koneksyon entènèt; si l echwe, fòm nan retounen ak yon nòt pou verifye koneksyon ou. Estimasyon fini an ajoute anba **Jere kouch kat yo** kòm yon kouch estimasyon kouvèti, epi kat la deplase sou li.

### Sondaj siyal

Planifikatè sit prevwa kouvèti; **Sondaj siyal** mezire l. Limen **Anrejistre** anba fèy kouch yo, epi mache oswa kondwi ak aparèy radyo ou. Chak pakè aparèy la tande sou LoRa anrejistre ak fòs siyal li (RSSI ak SNR) ak pozisyon telefòn ou nan moman sa a. Sondaj la koute sèlman: li pa voye anyen sou mesh la.

![Kontwòl sondaj siyal ki anrejistre yon sesyon, ak lejand koulè a, swich kat chalè a, ak de sesyon ki lis](../../assets/screenshots/map_signal_survey.png)

Chak fwa ou limen **Anrejistre** li kòmanse yon nouvo sesyon, epi etenn li fini l. Sesyon an desine sou kat la pandan l ap anrejistre: kare ki gen koulè sou wout ou, chak reprezante pi bon lekti ki pran andedan l. Kare yo gen anviwon 50 m alò nan nivo lari, epi yo grandi lè ou zoom deyò, kidonk yon sondaj rete vizib nan nivo vil.

- **Koulè** evalye pi bon SNR kare a kont preset modem sesyon an te anrejistre sou li, menm evalyasyon ke metriks siyal la itilize: vèt se bon, jòn pase, oranj move, ak wouj twò fèb pou yon fè konfyans. Gade [Kijan metriks siyal la travay](signal-meter).
- **Tape yon kare** pou SNR ak RSSI li, konbyen lekti li gen, konbyen nœud yo tande la, ak lè dènye a rive. Liy kouri soti nan kare a jiska chak nœud tande la dirèkteman, nan koulè siyal nœud sa a, pou ou ka wè ki nœud kouvri ki lari. Yon liy fini kote nœud la rapòte pozisyon li, nan presizyon li pataje a; yon nœud ki pa pataje pozisyon pa gen liy.
- **Montre kòm kat chalè** ranplase kare yo ak yon lè doukou nan menm koulè yo. Chak koulè klere kote wout la pase nan kare ki gen evalyasyon sa a, kidonk yon kote ou te rete pandan yon tan pa klere pi fò pase yon kote ou te pase ak machin nan. Kare yo pa ka tape pandan kat chalè a montre.
- **Nan [gade mesh AR](#gade-mesh-ar)** sesyon ki vizib yo pentire sou tè otou ou.
- **Sesyon yo** lis anba swich la, pi nouvo an premye. Zye a montre oswa kache yon sesyon sou kat la, bouton telechaje a ekspòte lekti li yo kòm CSV nan yon fichye ou chwazi, epi pòbèl la efase l.

Anrejistreman an etenn jiskaske ou limen l, epi li rete limen jiskaske ou etenn li oswa aplikasyon an fèmen, kidonk li kontinye itilize lokalizasyon pandan aplikasyon an mache nan background. Lekti yo kenbe pa aparèy. Yo rete sou aparèy ou sof si ou ekspòte yo, e yo enkli nan yon sovgad baz done. Yon lekti mete kote aparèy radyo a ye: pa GPS aparèy radyo a pwòp si dènye pozisyon li gen mwens pase 15 segonn, sinon pa pozisyon telefòn ou si sa gen mwens pase 15 segonn e li presi jiska 50 m, oswa li pa rapòte presizyon ditou. Yon aparèy radyo ak yon pozisyon fiks, oswa yon GPS ki rapòte l ap rete tou dwat, mete lekti a nan pozisyon sa a. Pou yon aparèy radyo konekte sou rezo, lokalizasyon telefòn lan sèvi sèlman pandan aparèy radyo a pa rapòte pwòp pozisyon li, paske li ka nan yon lòt kote. Si de yo pa disponib, pa gen anyen ki anrejistre; liy anba **Anrejistre** di sa ki manke, ak yon bouton pou bay aksè oswa louvri paramèt lokalizasyon. Anrejistreman tou kanpe pandan pa gen okenn aparèy radyo konekte ak pandan 15 segonn premye apre koneksyon. Sondaj siyal mache sou Android, iPhone/iPad ak òdinatè. Yon òdinatè pa gen lokalizasyon pwòp li, kidonk li itilize sèlman pozisyon GPS aparèy radyo konekte a; jiska aparèy radyo a rapòte youn, liy anba **Anrejistre** di li ap tann li.

## Pataj pozisyon

### Aktive pataj pozisyon

Nœud ou pataje pozisyon GPS li baze sou:
- **Entèval difizyon** — pataje pozisyon an sou yon minutè fiks
- **Pozisyon entelijan** — pataje sèlman lè ou deplase ase lwen; **Entèval minimòm** mete ti kout pi kout ant difizyon yo ak **Distans minimòm** kijan lwen ou dwe ale
- **Pozisyon fiks** — pibliye yon latitid, longitid ak altitid ou antre manyèlman olye de lekti GPS la
- **Mòd GPS** — **Limen**, **Etenn**, oswa **Pa prezan** sou materyèl sa a; ofri sèlman pandan **Pozisyon fiks** etenn

Konfigire konpòtman pozisyon nan **Paramèt → Konfigirasyon aparèy → Pozisyon**, e sove l rekòmanse nœud la. San koneksyon, ekran an louvri an lekti sèlman, ak yon envit pou konekte anvan ou chanje anyen. Pou lis konplè chan yo, gade [Paramèt — Aparèy ak Itilizatè](settings-radio-user).

### Konsiderasyon konfidansyalite

> 🔒 **Konfidansyalite:** Done pozisyon difize bay tout nœud sou kanal ou an. Si ou pa vle lokalizasyon ou pataje, mete **Mòd GPS** sou **Etenn**, oswa itilize yon **Pozisyon fiks** yon lòt kote. Pou kontinye pataje yon pozisyon san pwen egzak kote ou ye, modifye kanal la nan **Paramèt → Kanal**, etenn **Lokalizasyon presi**, epi mete glisyè ki anba l — kanal la pibliye lè sa a yon zòn apwoksimatif, ki parèt kòm ± yon distans, olye de yon pwen egzak. Yon kanal ki pa chifre an sekirite (yon kle yon-bayt, kle default lan, oswa pa gen kle sou kanal prensipal la oswa sou yon kanal segondè ki gen youn nan sa yo kòm prensipal) pa kapab pote lokalizasyon presi: swich la dezaktive ak "Pa disponib sou yon kanal ki pa chifre an sekirite", e glisyè a sispann nan 15 bit.

## Sous kat yo

Chak vèsyon ofri yon chwazè kat debaz nan baryè kat la. Vèsyon **Google Play** louvri ak tip kat Google pa yo; **FOSS** ak **Òdinatè** louvri ak estil vektè MapLibre yo. Pi ba nan chwazè kat debaz la, twa yo ofri menm kat debaz raster yo:

| Kat debaz | Nòt |
| --- | --- |
| Nòmal / Satelit / Teren / Idrid | Google Play sèlman — tip kat Google pa yo |
| Liberty | Default sou FOSS ak Òdinatè. Kat vektè lari |
| Positron | FOSS ak Òdinatè sèlman. Kat vektè ki gen ti kontras; kenbe mak nœud yo lizib sou li |
| Nwa | FOSS ak Òdinatè sèlman. Kat vektè ki bon pou tèm nwa |
| OpenStreetMap | Tuile lari raster klasik |
| OpenTopoMap | Raster topografik |
| USGS Topo / USGS Imagery | Kouvèti Etazini sèlman |
| Esri Topo / Esri Imagery | Imaj topografik ak satelit |

Ou ka limen oswa etenn kouch sipèpoze sou nenpòt kat debaz, nan fèy kouch yo:

- **Radar tan** — reflektivite NOAA NEXRAD (kouvèti Etazini)
- **Ombraj kolin** — relief teren ki sòti nan yon sous tuile sou entènèt, sou **FOSS** ak **Òdinatè** sèlman; Google
  Play desine ombraj kolin nan teren san entènèt ke ou telechaje. Itil pou konprann poukisa yon lyen
  echwe, paske pòte LoRa limite pa teren an

### Ajoute pwòp sous tuile ou

Nenpòt pwen fen tuile XYZ ka ajoute kòm kat debaz, sou chak vèsyon ak sou òdinatè. Louvri **Jere sous tuile pèsonalize yo** nan pye chwazè kat debaz la epi kole yon modèl URL ki itilize `{z}`, `{x}` ak `{y}` — plis `{s}` si founisè a itilize sou-domèn ki chanje. Pa egzanp yon sèvis kat nasyonal:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Sou **Android** modèl la dwe itilize `https://`; `http://` brit mache sèlman pou `localhost`.

Tuile yo sere sou disk, kidonk deplase kat la pa telechaje ankò sa ou t ap gade a.

Sou **Android**, menm ekran an enpòte tou yon achiv lokal `.mbtiles` pou itilizasyon san entènèt tout bagay.

Sou vèsyon **FOSS**, chwazi yon kat debaz vektè anvan — Liberty, Positron, oswa Nwa — paske yon telechajman defini kont yon stil vektè epi **Kòmanse telechajman** rete dezaktive sou yon raster. Kadre zòn ou vle sou ekran an, epi tape **Kòmanse telechajman** nan seksyon **Jesyon cache** fèy kouch yo: sa kreye yon pakè pause ki kouvri zoom aktyèl la plis de nivo pi fon. Peze bouton lekti sou liy pakè a pou telechaje l. Pandan baz done san entènèt la ap louvri, seksyon an montre yon bann pwogrè. Si li pa kapab louvri, seksyon an di **Kat san entènèt pa disponib sou aparèy sa a** epi **Kòmanse telechajman** rete dezaktive. Si zòn nan pa kapab sove, seksyon an di **Pa t kapab sove zòn sa a pou itilizasyon san entènèt**.

Sou **Google Play**, seksyon **Jesyon san entènèt** fèy kouch yo telechaje pwòp rejyon san entènèt li yo — dlo, wout ak limit administratif ekstrè nan done baz kat piblik Protomaps la, desine dirèkteman kòm fòm kat olye de tuile raster. Kadre zòn ou vle, tape **Kòmanse telechajman**, epi lè l fini limen **Montre sou kat** pou desine l. Swich la etenn pa default, kidonk yon telechajman pa janm kache kat ap viv la san ou pa mande. San rezo li montre tou non kote ak kò dlo ki nan vi a. **Òdinatè** pa gen telechajman kat debaz san entènèt, men teren san entènèt ki dekri pi ba a mache la menm.

### Teren san entènèt

Ombraj kolin ak kontou elevasyon ka telechaje pou itilizasyon san entènèt tou, kidonk yon zòn telechaje toujou montre poukisa yon lyen echwe lè pa gen rezo. Done teren an sòti nan Mapterhorn e yo kredite l sou kat la. Sou **Google Play**, chak rejyon telechaje nan lis **Jesyon san entènèt** gen yon bouton **Telechaje teren**. Teren an mete tèt li nan rejyon sa a epi li pataje limit depo li, epi yon zòn ki twò gwo pou teren mande ou zoom pi pre oswa chwazi yon pi piti rejyon. Yon fwa teren an telechaje, bouton an bay plas a swich **Ombraj kolin** ak **Kontou**, tou de etenn jiskaske ou limen yo. Ombraj kolin desine nan fòs total jiska yon nivo zoom pi lwen pase teren ki pi fon telechaje pou kote sa a, disparèt a mwatye fòs de nivo pi lwen, epi li disparèt nèt a twa nivo; kontou kontinye desine. Sou **Google Play**, limen **Ombraj kolin** ofri tou **Ombre Vallée yo**, etenn pa default, ki fè vallée ak gorj yo pi nwa selon ki kantite syèl yo wè, kèlkeswa ki bò yo fè fas ak limyè a. Sou vèsyon **FOSS** ak **Òdinatè**, fèy kouch yo gen yon seksyon pwòp li **Teren san entènèt**: kadre zòn nan, tape **Kòmanse telechajman**, epi ombraj kolin ak kontou yo desine otomatikman apati lè sa a, chak fwa zòn telechaje a nan ekran an.

### Ale san entènèt

Yon pastil ki di **Deyò entènèt — ap montre done kat sere** parèt sou kat la chak fwa aparèy la pa gen koneksyon rezo. Sou vèsyon **Google Play**, si ou te enpòte yon achiv lokal `.mbtiles`, kat la chanje sou li touswit lè rezo a koupe — pa gen okenn bouton pou sonje — epi li retounen lè ou rekonekte, sa ki mache sèlman si ou pa chwazi yon lòt kat debaz ou menm nan entèval la. Sou vèsyon **FOSS**, yon zòn san entènèt telechaje kontinye desine pou kont li; pastil la sèlman enfòmatif la. **Òdinatè** telechaje teren san entènèt men pa pakè kat debaz, kidonk pastil la enfòmatif la tou.

## Tèm ki gen rapò

- [Nœud](nodes) — gade ak filtre lis nœud ou a
- [Metrik nœud](node-metrics) — kalite siyal ak istwa pozisyon pou nœud endividyèl yo
- [Dekouvèt Mesh lokal](discovery) — traceroute ak enfòmasyon vwazen pou konprann topoloji mesh la
- [Inite ak lokal](units-and-locale) — fòma afichaj distans ak kowòdone

## Kouch pwopagasyon

Paramèt kouch kat yo gen yon seksyon **Pwopagasyon (prevwa tan)**: yon kouch ki gen koulè montre ki kote tan an lonje pòte bann radyo ou an. Li gen yon chwa kalite, yon glisyè transparans, yon glisyè lè (yon prevwa 24 èdtan) ak aktyalizasyon otomatik. Deskripsyon: [Fonksyon MT_SW](mt-sw-features). Done: Open-Meteo.com (CC BY 4.0). Prevwa a telechaje pou **zòn**: ou ka ajoute plizyè (jiska 8), pi piti, pi gwo, pi plis oswa mwens detaye (**Ajoute zòn pou gad sa a**, ak yon chwa detay: nòmal, detaye, trè detaye). Zòn yo ka chevoge; kote yo fè sa, sa ki gen kwadriyaj ki pi fen desine pi wo a. Chak zòn ka gen yon non (yon chan non lè ou ajoute l; ki pa gen non yo rele "Zòn 1, 2…"), e avèk plizyè nan yo, kontou yo desine sou kat la. Chak zòn retire separeman ak bouton poubèl li, epi **Aktyalize tout zòn yo** telechaje yo tout an menm tan, chak nan limit pa l. Zòn yo sove sou aparèy la; aktyalizasyon otomatik mete yo ajou ansanm lè pi ansyen prevwa a gen kèk èdtan.
