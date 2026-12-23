---
title: Jounal debug
parent: Gid Itilizatè
nav_order: 22
last_updated: 2026-11-16
description: Gade ak ekspòte pwòp jounal debug aplikasyon an andedan aplikasyon an, epi mete yon kaptire nan yon rapò erè pou ede dyagnostik erè yo — pa bezwen adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Jounal debug

Lè yon bagay mache mal, jounal debug aplikasyon an se pi itil bagay ou ka mete nan yon rapò erè. MT_SW ka kaptire yo **pou ou, andedan aplikasyon an** — ou pa bezwen `adb` oswa nenpòt zouti òdinatè pou ranmase yo.

Louvri **Panno debug** nan **Paramèt → Avanse → Panno debug**.

Si ou ap voye yon pwoblèm, ekspòte jounal ou yo (gade [Ekspòte](#ekspòte)) epi mete fichye `.txt` la nan rapò ou: rapòte erè MT_SW yo nan **Paramèt → Rapòte yon erè oswa lide** (Discord nou an, gwoup yo ak mesh la); sèlman lè erè a rive tou nan aplikasyon orijinal la ou ka rapòte l sou [lis pwoblèm Meshtastic-Android la](https://github.com/meshtastic/Meshtastic-Android/issues). Yon kaptire jounal ki kouvri moman pwoblèm nan rive fè "li pa mache" vin yon bagay yon devlopè ka vrèman swiv.

## De onglè yo

Panno debug a gen kat onglè (**Jounal aparèy** se yon ajout MT_SW):

- **Pakè** — trafik mesh dekode ke nœud ou a voye ak resevwa (mesaj nivo pwotokòl). Itil pou dyagnostik konpòtman mesh ak woutaj.
- **Jounal aplikasyon** — pwòp jounal dyagnostik aplikasyon an (Android *logcat*), ki gen avètisman, erè ak trase pile nan aplikasyon an menm. Anjeneral se sa yon rapò erè bezwen.
- **Jounal aparèy** — jounal dirèk ke aparèy la menm voye (menm bagay ki sou pò seri li a), ak rechèch, koulè nivo ak ekspòtasyon. Limen "Jounal debug" nan paramèt sekirite aparèy la anvan. Sou Bluetooth li mache ak nenpòt firmware; sou Wi-Fi ak USB sèlman ak firmware MT_SW.
- **Miwa** — yon vi dirèk ekran nœud konekte a ak kontwòl alwen; gade [Miwa](#miwa).

Onglè **Pakè** ak **Jounal aplikasyon** chak gen pwòp bouton **ekspòte** yo epi yo pwodui pwòp fichye yo, kidonk ou ka pran sa ki enpòtan pou ou — oswa tou de.

## Gade pakè yo

Onglet **Pakè** a fè lis chak pakè ki anrejistre; tape youn pou ouvri l, ansanm ak kontni dekode li si li gen youn.

- **Chèche** — tape nan **Chèche nan jounal yo…** pou mete antre ki matche an evidans, epi pase ant yo ak flèch yo.
- **Filtre** — ajoute pwòp filtre tèks ou yo, oswa chwazi nan **Filtre preset**: ID nœud pa ou, adrès difizyon an `!ffffffff`, `decoded`, dat jodi a, ak chak non pò. Bouton matche a chanje ant matche nenpòt filtre ak matche tout yo.
- **Paramèt** — ikòn zoban an montre **Sove jounal mesh yo**, ki limen oswa etenn ekri pakè yo nan jounal la, ak **Peryòd konsèvasyon MeshLog**, soti yon èdtan rive yon ane, oswa **Pa janm efase jounal yo**.
- **Efase jounal yo** — ikòn efase a retire tout pakè ki sove, apre ou konfime.

## Gade jounal aplikasyon yo

Onglet **Jounal aplikasyon** montre dènye liy jounal yo nan **aplikasyon sa a sèlman** — pa lòt aplikasyon sou telefòn ou.

- **Chèche** — tape nan bwat rechèch la pou filtre sou liy ki matche yo.
- **Filtre nivo** — chip **V / D / I / W / E** yo chanje liy Verbose, Debug, Info, Warn ak Error. Tape yon nivo pou kache l; tape ankò pou remete l. Liy Fatal yo toujou parèt.
- **Aktyalize** — ikòn aktyalizasyon an li dènye jounal yo ankò.

Liy erè ak avètisman yo koloré pou pwoblèm yo parèt.

## Miwa

Onglet **Miwa** a montre ekran nœud konekte a. Li di **Pa konekte ak yon aparèy.** lè pa gen koneksyon, e **Miwa ekran bezwen yon firmware pi resan** lè nœud la pa rapòte yon ekran; nanka sa a D-pad la voye toujou kle yo.

- **Miwa etenn / Ap miwa** — switch la voye ekran an kontinyèlman, e **Aktyalize** pote yon sèl imaj. Sou ekran e-ink, pito **Aktyalize**, paske ekran an mete tan pou chanje.
- **D-pad** — flèch yo, **OK**, ak **Retounen** peze bouton nœud la yo.
- **Klavye** — chip **Klavye** a kaptire kle yo: flèch yo navige, Enter se OK, Esc se retounen, epi tèks ou tape ale nan nœud la. Sou yon nœud ki pa gen panèl tactil, tape ekran miwa a chanje l tou. Sou yon nœud ki kapab tactil, yon tap oswa kenbe dwèt sou imaj la voye yon tactil, epi yon glisman voye yon direksyon.

Miwa a sispann lè ou kite onglet la, epi kontwòl yo dezaktive sou yon nœud jere.

Miwa mande yon firmware ki pi resan pase 2.8.2 sou yon nœud ki mache ak BaseUI. Nœud InkHUD yo pa ka miwa, e nœud Meshtastic UI (MUI) yo sèlman sou firmware ki konstwi ak miwa MUI, ke pa gen okenn vèsyon ki aktive, e sèlman sou kat ki kapab mache ak BaseUI tou. Yon nœud MUI voye bay yon sèl koneksyon an menm tan, kidonk yon dezyèm aplikasyon pa resevwa imaj jiskaske premye a sispann.

## Ekspòte

Tape ikòn **telechaje** a pou sove jounal aktyèl yo nan yon fichye. Aplikasyon an montre dabord yon avètisman sou sa fichye a genyen — konfime l, epi chwazi kote fichye a ale ak chwazè fichye sistèm nan. Fichye a gen yon non ak yon dat ak lè (pa egzanp `meshtastic_logcat_20260701_143312.txt`), kidonk ekspòtasyon ki repete pa janm ranplase youn ak lòt. Menm avètisman an pwoteje ekspòtasyon onglet **Pakè** a. Apre avètisman an, aplikasyon an mande format: tèks oswa JSON (menm done a, san kle ak modpas, nan yon fòm estriktire), pou jounal pakè yo, jounal aparèy yo ak logcat la.

Mete fichye sa a nan rapò ou (gade pi wo a kote pou voye l).

> 🔒 **Sekirite:** Ekspòtasyon yo **kache** otomatikman kle prive yo, kle admin yo, kòd sesyon yo ak PSK kanal yo, e yo sipprime oktè pakè brit yo. Tout lòt bagay rete — fichye a ka gen tèks mesaj ou, pozisyon egzak ak detay nœud yo. Li l anvan ou pataje l piblikman, epi pataje l pwiveman si ou gen dout.

## Òdinatè

Aplikasyon òdinatè a pa gen logcat sistèm, kidonk onglet **Jounal aplikasyon** montre pwòp sòti jounal aplikasyon an kaptire. Rechèch, filtraj ak ekspòtasyon mache menm jan. Vèsyon lage yo kaptire liy Info, Warn ak Error; liy Verbose ak Debug parèt sèlman nan vèsyon devlopman yo.

## Tèm ki gen rapò

- [Ed ak dokimantasyon nan aplikasyon an](help-and-docs) — li dokimantasyon sa a san entènèt andedan aplikasyon an
- [Koneksyon](connections) — si pwoblèm lan se premyèman konekte ak nœud ou a
