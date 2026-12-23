---
title: Fonksyon aplikasyon an
parent: Gid Itilizatè
nav_order: 19
last_updated: 2026-10-21
description: Ekspoze kapasite mesh yo bay sistèm Android la ak asistan IA sou aparèy la tankou Gemini, pou yo ka fè travay mesh san yo pa louvri aplikasyon an.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Fonksyon aplikasyon an

Fonksyon aplikasyon an ekspoze kapasite MT_SW yo bay sistèm Android la ak asistan IA sou aparèy la (tankou Gemini) pa API Android App Functions. Lè yo aktive, yon asistan ka dekouvri epi deklanche travay mesh pou ou — pa egzanp voye yon mesaj oswa tcheke estati mesh ou a — san ou pa louvri aplikasyon an. Fonksyon aplikasyon an disponib sou **vèsyon Android Google sèlman**.

> ℹ️ **Nòt:** Sa a apa de asistan **Chirpy** ki nan aplikasyon an. Fonksyon aplikasyon an pèmèt asistan IA *sistèm nan* aji sou mesh ou a; Chirpy se yon asistan konvèsasyon andedan aplikasyon MT_SW la menm.

## Aktive Fonksyon aplikasyon an

Kontwole Fonksyon aplikasyon an soti nan **Paramèt → Sistèm IA**. Ekran an gen:

- Yon **swich jeneral** ki make **"Pèmèt aksè IA"**, ak sou-tit *"Kite asistan IA sistèm yo (pa egzanp Gemini) dekouvri ak itilize fonksyon mesh yo"*. Lè li etenn, pa gen fonksyon ki ekspoze bay sistèm nan.
- Yon **swich endividyèl pou chak fonksyon**, pou ou ka ekspoze sèlman kapasite ou vle yo.

> ⚠️ **Enpòtan:** Fonksyon aplikasyon an vini limen. Sou yon vèsyon Google, swich jeneral la ak chak fonksyon endividyèl, **Voye mesaj** enkli, kòmanse aktive — kidonk yon asistan ka li done mesh ou yo epi voye mesaj sou mesh ou a jiskaske ou etenn **Pèmèt aksè IA**.

Fonksyon yo gwoupe nan yon seksyon **Fonksyon ekri** (fonksyon ki chanje yon bagay oswa voye done sou mesh ou a) ak yon seksyon **Fonksyon lekti** (fonksyon ki sèlman retounen enfòmasyon).

![Ekran Fonksyon aplikasyon an ak swich jeneral ak swich chak fonksyon](../../assets/screenshots/app-functions_settings.png)

Ekran kapti a gen **Voye mesaj** ak **Jwenn dènye mesaj yo** etenn pou montre kontwòl chak fonksyon; yon enstalasyon nèf montre tout swich yo limen.

### Fonksyon ekri

| Fonksyon | Sa li fè |
|----------|--------------|
| **Voye mesaj** | Voye yon mesaj tèks bay yon kontak (mesaj dirèk) oswa bay yon kanal. Li refize tèks ki gwo pase 228 byte, e li voye pi plis senk mesaj chak minit, kidonk kenbe mesaj asistan ekri yo kout. |

### Fonksyon lekti

| Fonksyon | Sa li retounen |
|----------|-----------------|
| **Jwenn estati mesh** | Si ou konekte ak yon nœud, ak konbyen nœud ki an liy. |
| **Jwenn lis nœud** | Lis nœud ki sou mesh ou a. |
| **Jwenn enfòmasyon kanal** | Enfòmasyon sou kanal ou yo. |
| **Jwenn estati aparèy** | Estati nœud konekte ou a. |
| **Jwenn detay nœud** | Enfòmasyon detaye sou yon nœud espesifik. |
| **Jwenn metrik mesh** | Telemetri ak metrik ki sòti nan mesh ou a. |
| **Jwenn dènye mesaj yo** | Dènye mesaj nan konvèsasyon ou yo. |
| **Jwenn rezime ki pa li** | Yon rezime mesaj ki pa li yo. |

## Konfidansyalite

> 🔒 **Konfidansyalite:** Fonksyon **Voye mesaj** a kite yon asistan voye mesaj sou mesh ou a nan non ou, e fonksyon lekti yo ekspoze done nœud, mesaj ak metrik bay li. Piske yo tout kòmanse aktive, chwa ou fè isit la se sa pou etenn olye de sa pou limen. Chak fonksyon gen pwòp swich li, e **Pèmèt aksè IA** etenn yo tout an menm tan.

## Tèm ki gen rapò

- [Mesaj ak kanal](messages-and-channels) — voye mesaj dirèkteman nan aplikasyon an
- [Nœud](nodes) — lis nœud ke fonksyon lekti yo itilize
- [Metrik nœud](node-metrics) — telemetri ki dèyè Jwenn metrik mesh
