---
title: Entegrasyon TAK
parent: Gid Itilizatè
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Entegrasyon TAK

MT_SW antre nan ekosistèm Team Awareness Kit (TAK), sa ki pèmèt node mesh yo travay ansanm ak aplikasyon TAK tankou ATAK ak WinTAK.

## Apèsi

Modil TAK la pèmèt node mesh yo:
- Pataje done pozisyon nan fòma CoT (Cursor on Target) ki konpatib ak TAK
- Parèt kòm manm ekip sou ekran kat TAK yo
- Resevwa mesaj TAK PLI (Position Location Information)

## Konfigirasyon

### Kondisyon nesesè yo

- ATAK (Android Team Awareness Kit), iTAK, oswa WinTAK enstale
- **Wòl Aparèy** node ou a (Konfigirasyon aparèy) mete sou **TAK** oswa **TAK Tracker**
  — sa se sa ki fè modil TAK la parèt nan Konfigirasyon modil nan
- Mikwojisyèl 2.8.0 oswa pi resan sou node a. Ansyen mikwojisyèl aksepte yon ekri konfigirasyon TAK
  men pa janm sere l, kidonk aplikasyon an kache antre modil TAK la pou vèsyon ki pi ba pase sa a
  menm lè wòl la byen mete. Gade [Mizajou mikwojisyèl](firmware)

> ⚠️ **Avètisman:** **Ansyen plugin ATAK la** pa fè pati chemen sa a ankò epi li pa ka
> mache. Li te konekte atravè API AIDL ant pwosè a, ki te retire nan aplikasyon 2.8.0; sèvis mesh la
> mache sèlman nan pwosè a menm. Pa enstale l. Entewoperabilite fèt atravè pwòp sèvè TAK lokal aplikasyon an ak Konvètè Mesh nan CoT, ki dekri nan seksyon ki vini annapre yo,
> ak ATAK estanda sou menm telefòn nan oswa WinTAK sou menm òdinatè a.

### Konfigirasyon

Ale nan **Paramèt → Konfigirasyon modil → TAK (ATAK)**. Paramèt pwòp modil la se idantite TAK ou — pa gen yon bouton separe pou limen isit la, paske paramèt **Wòl Aparèy** nan Konfigirasyon aparèy la se sa ki limen TAK. Node ou a difize idantite sa a, ki parèt sou kat TAK yo.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Wòl | Wòl operasyonèl ou nan ekip la: Manm Ekip, Chèf Ekip, QG, Tirè, Medsen, Obsèvatè Avanse, RTO, oswa K9 | Defo (Manm Ekip) |
| Ekip | Koulè ekip ou sou kat TAK la, youn nan 14 koulè ekip TAK estanda tankou Ble, Wouj, Syan, oswa Vèt | Defo (Syan) |

Non apèl TAK ou a pa yon paramèt separe. Mikwojisyèl la itilize long non node ou a.

Koulè ekip yo se koulè ekip TAK estanda yo, kidonk kowòdone ak ekip TAK ou a pou itilize menm asiyasyon ekip yo.

### Sèvè TAK lokal

Aplikasyon an ka lanse yon **sèvè TAK lokal** tou, pou ATAK sou **menm telefòn nan**, WinTAK sou menm òdinatè ki fè aplikasyon òdinatè a mache, oswa ATAK/iTAK sou menm iPhone oswa iPad la, ka konekte dirèkteman san yon sèvè TAK aleka. Sèvè a mare sèlman nan localhost (`127.0.0.1:8089`) epi li itilize TLS ak otantifikasyon sètifika mityèl (mTLS), kidonk aparèy ki sou rezo a pa ka rive l.

Louvri **Paramèt → Avanse → Sèvè TAK**. Sa yo se paramèt aplikasyon ki sere sou telefòn sa a, sa ki fè yo chita akote **Mizajou mikwojisyèl** ak **Panèl Debug** olye yo anba konfigirasyon modil TAK la — e sa ki fè yo pa bezwen ni wòl TAK ni mikwojisyèl 2.8.0. Sou Android 17 ak pi resan, lè ou limen sèvè a li mande pèmisyon rezo lokal la li bezwen pou ouvè soket li, epi li eksplike poukisa davans si ou te refize yon fwa. Si Android pa mande ankò, aplikasyon an etenn sèvè a epi li ofri louvri paramèt aplikasyon yo:

![Paramèt Sèvè TAK lokal ak bouton aktive ak opsyon ekspòte](../../assets/screenshots/tak_server_enabled.png)

- **Aktive Sèvè TAK lokal** — kòmanse sèvè mTLS sèlman boukle a sou pò **8089** pou koneksyon ATAK soti nan menm aparèy la. **Konvètè Mesh nan CoT**, **Kanal Mesh TAK**, **Ekspòte** ak **Rejenere Sètifika** parèt sèlman pandan li limen.
- **Estati** — anba bouton an: *Etenn*, *Ap kòmanse Sèvè TAK*, *Ap koute sou 127.0.0.1:8089 — ap tann ATAK*, kantite koneksyon kliyan lokal yo, *Sèvè TAK pa ap mache*, oswa *Pa ka kòmanse Sèvè TAK. Etenn li epi limen l ankò pou eseye ankò.* Si yon kliyan refize paske sètifika li pa sòti nan enstalasyon sa a, yon avètisman parèt anba estati a; ekspòte pake done a ankò epi enpòte l nan ATAK.
- **Konvètè Mesh nan CoT** — etenn pa defo. Lè sèvè a mache, sa a kreye yon kontak CoT pou chak node nan baz done node ou yo,
  kidonk node mesh òdinè yo parèt sou kat ATAK la kòm kontak.
  **Sa se sa ki ranplase vizibilite node ansyen plugin lan**
  — san l, sèlman node wòl TAK yo parèt. Lè node konekte a fè mache mikwojisyèl ki pi ansyen pase 2.8.0
  epi bouton an limen,
  yon avi anba l di ke se sèlman pozisyon ak mesaj chat ki pase nan ATAK.
- **Kanal Mesh TAK** — chwazi ki kanal mesh trafik TAK ki sòti an voye sou li (defo: kanal prensipal la, endèks 0). Trafik TAK ki rive aksepte soti nan nenpòt kanal. Li korespon ak paramèt ekivalan sou iOS ak nan ansyen plugin ATAK la.
- **Ekspòte pake done TAK** — kreye yon pake done `.zip` ATAK ka enpòte pou konekte ak sèvè sa a. Ikòn pataj nan tèt ekran an fè menm bagay la. Sètifika ki nan pake a inik pou enstalasyon sa a.
- **Rejenere Sètifika** — bay yon nouvo idantite sèvè ak kliyan apre ou konfime. Chak pake ou te ekspòte anvan an sispann mache, kidonk ekspòte l ankò epi enpòte l nan ATAK.
## Wòl TAK yo

Node ki konfigire ak wòl ki gen rapò ak TAK konpòte yo diferan de kliyan estanda yo:

| Wòl | Deskripsyon |
|------|-------------|
| **TAK** | Pou yon node ki ap travay ak yon aparèy ATAK. Etenn anpil difizyon òdinè pou favorize flux pake CoT la. |
| **TAK Tracker** | Difize PLI TAK otomatikman, nan entèval ki mete nan konfigirasyon pozisyon an, epi etenn anpil difizyon òdinè. Adapte pou balis pozisyon san sipèvizyon tankou machin ak ekipman. |

> 💡 **Konsèy:** Itilize **TAK Tracker** pou aparèy ki sèlman bezwen rapòte pozisyon (pou egzanp yon node ki mete nan yon machin). Itilize **TAK** pou aparèy kote itilizatè yo aktivman patisipe nan operasyon TAK yo.

### Fòma CoT (Cursor on Target)

Mesaj TAK yo itilize fòma XML Cursor on Target — yon estanda militè pou pataje done konsyans sitiyasyon. MT_SW konvèti mesaj protobuf entèn li yo nan fòma CoT lè l konekte ak sistèm TAK yo, kidonk pa gen okenn konvèsyon fòma manyèl ki nesesè.

## Fòma fil (V1 / V2)

MT_SW sipòte de fòma fil TAK, chwazi otomatikman dapre mikwojisyèl node konekte a — pa gen okenn konfigirasyon manyèl ki nesesè:

| Fòma | Konpatibilite | Fonksyon |
|--------|--------------|----------|
| V1 (Ansyen) | Mikwojisyèl 2.7.x oswa pi ansyen | Kodaj protobuf brit sou pò 72. Sipòte pataj pozisyon (PLI) ak chat (GeoChat) sèlman — fòm, makè, wout, ak lòt evènman CoT ki tape yo tonbe |
| V2 (Aktyèl) | Mikwojisyèl 2.8.0+ | Kodaj konpak, konprese ak zstd sou pò 78. Ajoute fòm, makè, wout, avyon, casevac, iminans, ak kalite CoT tach sou tout sa V1 sipòte |

Yon node toujou relè pake V1 ansyen soti nan ansyen node yo menm lè l ap mache V2 tèt li, kidonk mesh ak mikwojisyèl melanje kontinye mache.

## Itilizasyon ak ATAK

Yon fwa konfigire:
- node mesh yo parèt kòm makè sou kat ATAK la ak etikèt non apèl yo
- Mesaj chat ka pase ant rezo mesh ak rezo TAK
- Mizajou pozisyon yo koule nan de direksyon ant MT_SW ak TAK
- Node TAK Tracker difize PLI otomatikman — pozisyon yo parèt sou kat ATAK san okenn konfigirasyon ATAK
- Sou Android, wout ki resevwa soti nan mesh yo sove tou kòm yon pake done (`.zip`) nan **Telechaje**; enpòte l nan ATAK pou ajoute wout la. Yon wout ekspeditè a te oblije kout la sove ak “(incomplete)” nan non li, epi yon wout ak yon pwen deyò kòdone valab yo oswa ak plis pase 64 pwen pa sove. Yon mizajou pou menm wout la ranplase fichye li olye ajoute yon kopi. Apre aplikasyon an reinstale, premye mizajou pou yon wout sove yon kopi ki chanje non, epi mizajou annapre yo ranplase kopi sa a. Sou Android 9 ak pi ansyen fichye a ale nan dosye pwòp aplikasyon an anba `Android/data` olye. Aplikasyon òdinatè a pa sove fichye wout yo

> ℹ️ **Nòt:** Entegrasyon TAK mande espesifik wòl node yo. Node kliyan estanda yo pa patisipe otomatikman nan operasyon TAK yo — men ak **Konvètè Mesh nan CoT** limen, yo toujou parèt sou kat ATAK la kòm kontak.

## Rezoud pwoblèm

| Pwoblèm | Kòz | Solisyon |
|---------|-------------|---------|
| Node pa parèt sou kat ATAK | Move paramèt **Wòl Aparèy**, oswa Konvètè Mesh nan CoT etenn | Mete **Wòl Aparèy** node a sou TAK oswa TAK Tracker. Pou node òdinè (ki pa wòl TAK) parèt, limen tou **Konvètè Mesh nan CoT** nan **Paramèt → Avanse → Sèvè TAK** |
| Mizajou pozisyon yo fin vye | Pozisyon GPS pèdi oswa entèval twò long | Tcheke estati GPS; diminye entèval difizyon pozisyon nan Konfig Pozisyon |
| ATAK montre "dekonekte" | Sèvè TAK lokal la etenn, oswa ATAK montre yon lòt kote | Tcheke si **Aktive Sèvè TAK lokal** limen, epi si ATAK ap konekte ak `127.0.0.1:8089` — enpòte ankò pake done ekspòte a si ou pa sèten |
| Fòm, makè, oswa wout pa pase | Node ki voye a sou V1 ansyen (mikwojisyèl 2.7.x oswa pi ansyen) | Mete mikwojisyèl node ki voye a sou 2.8.0+ pou fòma fil V2 |
| Done CoT pa koule | Kanal ki pa matche | Tout node TAK yo dwe sou menm kanal ak menm chifreman |

## Konsiderasyon sekirite

> 🔒 **Konfidansyalite:** Done TAK pataje pozisyon ou ak non apèl ou. Modil TAK la respekte
> menm chifreman kanal ke lòt mesaj mesh yo — nan anviwònman ki sansib,
> itilize yon kanal ak yon kle ki pa defo.

## Sijè ki gen rapò

- [Paramèt — Modil & Administrasyon](settings-module-admin) — konfigirasyon modil TAK la
- [Node yo](nodes) — wòl TAK ak TAK Tracker nan lis node yo
- [Kat & Wèpwen](map-and-waypoints) — pozisyon node yo sou kat la
