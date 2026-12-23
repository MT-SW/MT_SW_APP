---
title: Notifikasyon
parent: Gid Itilizatè
nav_order: 18
last_updated: 2026-12-22
description: Pou kisa chak notifikasyon MT_SW sèvi, kijan pou fè yon kalite a silans san lòt yo, ak sa ou ka fè nan yon notifikasyon mesaj oswa yon mont.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notifikasyon

MT_SW voye yon notifikasyon lè yon bagay sou mesh la bezwen ou pandan aplikasyon an pa devan ou: yon mesaj, yon nouvo nœud, yon batri ki prèske vid, oswa yon avi nan nœud ou. Chak kalite se yon kategori notifikasyon Android pa l, kidonk ou ka fè youn silans epi kenbe lòt yo.

## Kategori notifikasyon

Pou wè kategori yo, tape **Notifikasyon aplikasyon** nan seksyon **Enfòmasyon** nan **Paramèt**. Li louvri paramèt notifikasyon Android pou MT_SW, kote kategori yo chita nan twa gwoup.

Sou iPhone/iPad liy sa a rele **Notifikasyon (nan paramèt iPhone)** e li louvri paj aplikasyon an nan Paramèt iPhone. Li gen paramèt notifikasyon sistèm nan (son, bannyè, badj, ekran vèrwouye) ak swich ki di ki evènman ki montre yon notifikasyon: mesaj dirèk, nouvo nœud, batri ki prèske vid, reyaksyon, pwen wout ak son pandan aplikasyon an louvri. Yon chanjman nan paramèt iPhone a make touswit, e chanjman aplikasyon an pwòp fè (pou egzanp switch otomatik notifikasyon nouvo nœud pandan yon evènman) parèt la.

| Gwoup | Kategori | Voye pou | Lè ou tape l, sa louvri |
|---|---|---|---|
| Mesaj | Notifikasyon mesaj dirèk | Yon mesaj ki voye dirèkteman ba ou | Konvèsasyon an |
| Mesaj | Notifikasyon mesaj difizyon | Yon mesaj sou youn nan kanal ou yo | Kanal la |
| Mesaj | Notifikasyon reyaksyon | Yon reyaksyon emoji sou yon mesaj nan youn nan konvèsasyon ou yo | Konvèsasyon an |
| Mesaj | Notifikasyon pwen wout | Yon pwen wout pataje sou mesh la, oswa yon travèse jeofans | Pwen wout la sou kat la |
| Mesaj | Notifikasyon alèt | Yon alèt kritik soti nan yon nœud | Konvèsasyon an |
| Mesh | Notifikasyon nouvo nœud | Yon nœud tande pou premye fwa | Detay nœud la, oswa lis nœud yo lè plizyè nan yo nouvo |
| Mesh | Kontwolè nœud | Yon nœud ki silans pi lontan pase sa yo mete pou li nan kontwolè a | Detay nœud la |
| Mesh | Notifikasyon envitasyon mesh | Yon envitasyon pou rantre nan yon mesh toupre | Dekouvèt Mesh lokal |
| Mesh | Notifikasyon batri ki prèske vid (nœud favori) | Batri yon nœud favori ap bese | Detay nœud la |
| Aparèy | Notifikasyon sèvis | Koneksyon ak nœud ou a pandan aplikasyon an mache nan background | Aplikasyon an |
| Aparèy | Notifikasyon batri ki prèske vid | Batri nœud ou a ap bese | Detay nœud la |
| Aparèy | Notifikasyon aparèy | Avi ki sòti nan nœud ou a, tankou demand verifikasyon kle ak avètisman sekirite | Aplikasyon an |
| Aparèy | Notifikasyon mizajou ak koneksyon | Yon mizajou firmware pou nœud ou a, oswa yon pwoblèm pou rekonekte l | Mizajou firmware, oswa Koneksyon |

Nan default, mesaj dirèk, alèt ak avi ki soti nan nœud ou a parèt sou ekran, envitasyon mesh yo ak notifikasyon sèvis la rive san son, e rès yo fè yon son. Android kenbe nenpòt chanjman ou fè sou yon kategori, epi aplikasyon an pa kapab remete l jan li te ye.

Notifikasyon alèt yo jwe yon son alam. Pou lete yo pase tou nan Pa dewe deranje, louvri kategori a epi pèmèt li ranvèse Pa dewe deranje, ki se etap [Kòmanse](onboarding#critical-alerts-permission) ofri pandan konfigirasyon an.

Nouvo nœud yo pataje yon sèl notifikasyon, ki konte yo epi ki bay lis senk pi resan yo. Li voye yon alèt nan maksimòm yon fwa chak 15 minit, e li mete ajou san son ant de fwa yo.

Notifikasyon sèvis la rete nan panno a pandan MT_SW konekte nan background. Li montre eta koneksyon an, e li montre tou pwogrè pandan yon mizajou firmware oswa yon eskanè preset ap mache. Sou Android 16 ak pi resan ou ka chanje l an yon [notifikasyon adaptatif](connections#notifikasyon-adaptatif) ki montre mesh ou a oswa yon sèl nœud nan baryè estati a.

Sou yon televizyon aplikasyon an dekonekte ak nœud ou a lè ou kite l, apre mizajou firmware oswa eskanè preset la fini, epi li rekonekte lè ou louvri l ankò.

> ℹ️ **Nòt:** Aplikasyon òdinatè a pa gen kategori notifikasyon. Li chanje notifikasyon nan pwòp paramèt li, ki dekri nan [Preferans notifikasyon](desktop#preferans-notifikasyon).

## Ki lè yon mesaj fè ou notifikasyon

Yon sèl notifikasyon ranmase dènye mesaj chak konvèsasyon. Si yon nouvo mesaj ajoute nan li depann de kote ou ye:

- **Ap li konvèsasyon sa a:** pa gen anyen ki voye, paske mesaj la deja sou ekran.
- **Nan aplikasyon an, sou yon lòt ekran:** notifikasyon an mete ajou san son.
- **Yon lòt kote:** notifikasyon an mete ajou epi li fè ou alèt jan kategori li mete a.

Silansye yon konvèsasyon oswa yon kanal kanpe notifikasyon li yo, eksepte yon mesaj ki mansyone ou. Silansye yon nœud kanpe notifikasyon li yo menm lè li mansyone ou. Kijan pou silansye se nan [Mesaj ak kanal](messages-and-channels). Yon alèt kritik fè ou alèt toujou pandan ou ap li konvèsasyon li, e se sèlman silansye li ki fè l kanpe. Yon kanal ki silansye sou aparèy la rete silans tou sou telefòn lan, eksepte yon alèt kritik oswa yon mesaj ki mansyone ou.

## Aji depi yon notifikasyon

Yon notifikasyon mesaj gen twa aksyon:

- **Reponn** voye yon mesaj nan konvèsasyon sa a san louvri aplikasyon an. Notifikasyon an mete ajou apre sa pou montre repons ou a.
- **Make kòm li** efase kont mesaj ki pa li nan konvèsasyon an epi fèmen notifikasyon an.
- **👍** reyaji ak pi nouvo mesaj la ak yon pouse an wo.

Sou Android 11 ak pi resan, yon notifikasyon mesaj ka tou louvri kòm yon bul flotan, ki dekri nan [Bul konvèsasyon](messages-and-channels#bul-konvèsasyon).

## Sou yon mont

Yon mont Wear OS ki apre ak telefòn ou montre tout notifikasyon MT_SW eksepte notifikasyon sèvis la, ke Android kenbe sou telefòn nan paske li pa janm ale. Yon notifikasyon mesaj kenbe aksyon li yo sou mont lan, e **Reponn** la ka pwopoze repons sijere. Paramèt notifikasyon pwòp mont lan deside si MT_SW parèt sou li nèt.

## Notifikasyon tès

Nan Paramèt (òdinatè ak telefòn) gen twa bouton tès: "Tès alam (SOS)", "Tès avi nan aparèy la" ak "Tès notifikasyon nouvo nœud". Yo montre touswit kijan notifikasyon sa yo sanble ak si yo rive nèt, san yo pa tann yon evènman reyèl. Yon kalite ki etenn nan paramèt yo pa rive kòm tès tou. Tès kontwolè nœud la nan detay nœud la.

## Tèm ki gen rapò

- [Mesaj ak kanal](messages-and-channels) — silansye konvèsasyon ak nœud, bul yo, ak eta mesaj yo
- [Kòmanse](onboarding) — etap notifikasyon ak alèt kritik yo nan konfigirasyon an
- [Mizajou firmware](firmware) — ekran yon notifikasyon mizajou louvri
- [Dekouvèt Mesh lokal](discovery) — sa yon envitasyon mesh ofri
