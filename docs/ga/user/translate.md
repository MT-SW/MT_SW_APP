---
title: Aistrigh an Aip
parent: Treoir Úsáideora
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Aistrigh an Aip

Aistrítear an aip agus a doiciméadú san aip ar Crowdin — taispeánann an leathanach seo conas rannchuidiú leis. Úsáideann an aip [Crowdin](https://crowdin.com/) chun aistriúcháin phobail a bhainistiú don chomhéadan úsáideora agus don doiciméadú san aip.

## Cad a Aistrítear

| Acmhainn | Suíomh foinse | Nótaí |
|---|---|---|
| Teaghráin comhéadain | `core/resources/composeResources/values/strings.xml` | Cnaipí, lipéid, teachtaireachtaí agus gach téacs infheicthe don úsáideoir |
| Ainmneacha socruithe | `core/resources/composeResources/values/schema_strings.xml` | Ainmneacha agus cur síos ar shocruithe an nóid, gineadh ó phrótacail mesh |
| Leathanaigh Treoir an Úsáideora | `docs/en/user/*.md` | Doiciméadú san aip a thaispeántar i Cabhair & Doiciméadú |
| Meiteashonraí Fastlane | `fastlane/metadata/android/en-US/` | Teideal, cur síos agus loga athraithe liosta Google Play |

> ℹ️ **Nóta:** Níl leathanaigh Treoir an Fhorbróra ach i mBéarla. Ní aistrítear doiciméadú a dhíríonn ar chód agus a bhfuil rannpháirtithe mar sprioc aige.

## Conas Rannchuidiú

1. **Tabhair cuairt ar thionscadal Crowdin.** Oscail [tionscadal Crowdin na haipe bunaidh](https://crowdin.com/project/meshtastic-android) agus logáil isteach nó cruthaigh cuntas saor in aisce.
2. **Roghnaigh do theanga.** Roghnaigh teanga atá ann cheana nó iarr ceann nua trí shaincheist a oscailt sa tionscadal bunaidh ar [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (ritheann aistriúcháin i dtionscadal na haipe bunaidh; maidir le rudaí a bhaineann le MT_SW féin, tuairiscigh chugainn: Socruithe → Tuairisc fabhtaí nó smaointe).
3. **Aistrigh na teaghráin.** Taispeánann Crowdin foinse na Béarla ar clé agus d'aistriúchán ar dheis. Aistrigh gach teaghrán agus sábháil.
4. **Athbhreithnigh an comhthéacs.** Tá scáileáin nó nótaí comhthéacs ag go leor teaghrán — seiceáil iad chun a thuiscint cá dtaispeántar an téacs san aip. Tarraingíonn post sceidealta aistriúcháin ó Crowdin agus oscaileann sé iarratas tarraingthe; seolfar iad nuair a chumasc cothabhálaí é agus a sheoltar tógáil nua amach.

> 💡 **Leid:** Coinnigh aistriúcháin gearr. Is minic a bhíonn teaghráin comhéadain i gcnaipí, i gcipeanna nó i gcolúin chúnga. Má tá an t-aistriúchán i bhfad níos faide ná an bunbhéarla, smaoinigh ar é a ghearradh gearr fad a fhanann an bhrí soiléir.

## Teanga Nua a Chur Leis

Mura bhfuil do theanga liostaithe ar Crowdin:

1. Oscail saincheist sa tionscadal bunaidh ar [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) ag iarraidh an locale nua.
2. Cuireann cothabhálaí an teanga leis an tionscadal Crowdin.
3. Nuair a bheidh sí curtha leis, is féidir leat tús a chur le haistriú. Tairgeann an aip gach teanga a bhfuil fillteán teaghrán aici, mar sin cuireann an chéad sioncrónú a thugann do theanga isteach leis an aip.

## Conas a Eagraítear na hAistriúcháin

Úsáideann an aip Android **acmhainní Compose Multiplatform** le haghaidh gach téacs infheicthe don úsáideoir:

```text
core/resources/composeResources/
├── values/              ← Béarla (réamhshocrú)
│   └── strings.xml
├── values-de/           ← Gearmáinis
│   └── strings.xml
├── values-fr/           ← Fraincis
│   └── strings.xml
└── ...
```

Leanann doiciméadú san aip patrún cosúil faoi `docs/`:

```text
docs/
├── en/user/             ← foinse Bhéarla (réamhshocrú)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Fraincis
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Gearmáinis
│   └── ...
└── ...
```

Úsáideann teaghráin na haipe agus leathanaigh doiciméid na hainmneacha locale céanna, mar sin coinníonn `values-de` agus `docs/de` an teanga chéanna. Is cód teanga nocht é an chuid is mó, a chlúdaíonn gach réigiún den teanga sin. Ainmníonn roinnt réigiún nó script nuair a theastaíonn sé ón teanga: `pt-rBR` (Portaingéilis, an Bhrasaíl), `zh-rTW` (Sínis, Traidisiúnta, áit a bhfuil `zh` nocht ina Sínis Shimplithe), agus `b+sr+Latn` don tSeirbis i script Laidineach, áit a bhfuil `sr` nocht ina Chirilis. Tá teaghráin aipe Laidineacha na Seirbise ar fionraí faoi láthair; aistrítear a leathanaigh doiciméad mar is gnách. Is é `nb` an Bhoukmål Ioruaise.

Leanann an aip teanga do fhóin mura roghnaíonn tú ceann faoi **Teanga** i socruithe na haipe.

Lipéadaítear leathanach a tháinig ó Crowdin **Aistriúchán pobail** faoina theideal san aip. Mura bhfuil aistriúchán Crowdin ar leathanach do do theanga, aistríonn tógáil Android Google le Google an foinse Bhéarla ar an eitilt ag an meaisín agus lipéadaíonn sé **Uathaistriúchán** é; taispeánann tógálacha FOSS agus deisce an leathanach Béarla. Cuireann d'aistriúchán Crowdin in ionad an aistriúcháin mheaisín a luath is a thagann sé.

## Treoirlínte Aistriúcháin

- **Ná haistrigh** téarmaí teicniúla mar "LoRa", "MQTT", "BLE", "TAK", "SNR" nó "RSSI" — tá siad uilíoch.
- **Coinnigh na placeholders slán.** Líonfar teaghráin mar `%1$s` nó `%d` ar rith. Ná bain nó ná athraigh a n-ord mura éilíonn gramadach do theanga é.
- **Meaitseáil an ton.** Úsáideann an aip guth cairdiúil, díreach. Seachain teanga ró-fhoirmiúil.
- **Tástáil más féidir.** Athraigh teanga do fhóin agus oscail an aip chun a fheiceáil conas a bhreathnaíonn na haistriúcháin i gcomhthéacs.

## Ceisteanna?

Má tá ceisteanna agat faoi chomhthéacs teaghrán ar leith nó faoi chabhair le tosú, oscail plé ar leathanach [GitHub Discussions an tionscadail bhunaidh](https://github.com/orgs/meshtastic/discussions).

Go raibh maith agat as cabhrú le raon MT_SW a leathnú.

## Ábhair Ghaolmhara

- [Aonaid & Locale](units-and-locale) — conas a roghnaíonn an aip formáidí uimhreacha, dátaí agus aonad do do réigiúin
- [Cabhair & Doiciméadú](help-and-docs) — brabhsálaí an doiciméadaithe san aip ar a bhfoilsítear na leathanaigh seo
- [Tús an Phointe](onboarding) — an áit a bhfeiceann úsáideoir nua na teaghráin aistrithe den chéad uair
