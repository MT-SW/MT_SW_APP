---
title: Uppdatering av firmware
parent: Användarguide
nav_order: 13
last_updated: 2026-12-18
description: Uppdatera nodens firmware över Bluetooth, Wi-Fi eller USB — OTA-process, versionskanaler, kontroller före uppdatering och återställning.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Uppdatering av firmware

Håll din mesh-nod uppdaterad med den senaste firmware för nya funktioner, felrättningar och säkerhetsförbättringar.

## Kontrollera uppdateringar

1. Öppna **Inställningar** för den anslutna noden och tryck under **Avancerat** på **Firmware-uppdatering**. Posten visas bara för noder som klarar OTA.
2. Skärmen öppnas med ett kort för din radio: dess bild och namn, firmware den kör och hur den valda versionen jämförs: **Uppdaterad**, **Version X finns tillgänglig** eller **Version X är äldre än denna firmware** om installationen skulle göra radion äldre. **Avancerat** på kortet visar PlatformIO-målet och arkitekturen, för support.
3. Under kortet väljer du en utgivningskanal. Den valda versionens anteckningar visas under knappen **Uppdatera**. En nyare version hamnar direkt överst och är förvald, även för MT_SW_FIRMWARE, och nya kort i en utgåva visas i listan utan att appen uppdateras.

![Radiokortet med en tillgänglig uppdatering](../../assets/screenshots/firmware_radio_card.png)

Appen säger också till när den anslutna noden ligger efter senaste stabila version. Fliken **Anslut** visar ett kort **Firmware-uppdatering tillgänglig** med den installerade och den stabila versionen, och en avisering säger samma sak en gång per nod och version. Knappen står på **Uppdatera** när appen kan uppdatera noden över den nuvarande anslutningen, och öppnar skärmen Firmware-uppdatering med den stabila versionen vald. Den står på **Öppna MT_SW_APP Flasher** när appen inte kan det.

## Uppdateringsmetoder

Skärmen Firmware-uppdatering väljer metod utifrån hur noden är ansluten. Knappen **Uppdatera** har metodens ikon: Bluetooth, Wi-Fi eller USB.

| Anslutning | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Nätverk | — | Wi-Fi OTA | — |
| USB | USB File Transfer | — | USB File Transfer |

Där tabellen saknar en metod säger skärmen att firmware-uppdateringar inte stöds över den här anslutningen. Anslut på annat sätt, eller använd [Web Flasher](https://flasher.meshtastic.org).

### OTA (över luften) via Bluetooth

Den vanligaste uppdateringsmetoden för Android-användare:

> ⚠️ **Varning:** Om en firmware-uppdatering avbryts kan noden sluta starta. Håll telefonen eller datorn nära och båda enheterna påslagna tills uppdateringen är klar.

1. Se till att noden är ansluten via Bluetooth.
2. Gå till skärmen Firmware-uppdatering.
3. Välj **Stabil**, **Alpha**, **Nightly** eller **Lokal fil** och välj sedan önskad firmware-version.
4. Kontrollera listan **Innan du uppdaterar, kontrollera att:** ovanför knappen: radion är laddad eller inkopplad, din telefon eller dator stannar nära den och appen är öppen tills den är klar. Över Wi-Fi lyder den andra raden ”din telefon eller dator och enheten är kvar på samma nätverk”, över USB ”kabeln är kvar inkopplad”.
5. Tryck på **Uppdatera**. Uppdateringen startar direkt. Med **Radera enheten under uppdateringen** på frågar **Radera och uppdatera?** först. För **Lokal fil** står knappen på **Välj lokal fil** och öppnar filväljaren.
6. Vänta tills uppdateringen är klar. Skärmen visar vilket steg den är på: **Gör radion redo**, **Skickar firmware**, sedan **Startar om radion**. Medan appen pratar med radion visar **Detaljer** vad den gör just då.

![Checklistan ovanför knappen Uppdatera](../../assets/screenshots/firmware_checklist.png)

![Skickar firmware, med överföringens förlopp](../../assets/screenshots/firmware_sending.png)

Medan uppdateringen hämtar, bearbetar, laddar upp eller verifierar hålls skärmen vaken. Under en uppdatering, även vid granskningen av bootloadern, frågar systemets tillbaka-knapp eller gest och pilen i den övre listen **Avbryta uppdateringen?** med **Avbryt** och **Fortsätt**. En nod som är mitt i en uppdatering stannar i uppdateringsläge tills du avslutar eller återställer den. Du kan också trycka på **Spela Chirpy Hop** för att spela ett kort löpspel: tryck för att hoppa, svep nedåt för att ducka. Uppdateringens förlopp syns ovanför spelet, och tillbaka går till uppdateringsskärmen. När uppdateringen är klar eller misslyckas stannar spelet och erbjuder **Tillbaka till uppdateringen**. Ditt bästa resultat sparas på den här enheten.

![Firmware söker efter uppdateringar](../../assets/screenshots/firmware_checking.png)

Vissa kretskort levereras med en bootloader som inte kan ta emot en Bluetooth-uppdatering. För dessa visar skärmen ett varningskort innan du startar, med ett tips för kretskortet där det finns. **Visa inte igen för den här enheten** döljer det för noden. När en original-nRF-bootloader begränsar hur snabbt överföringen kan gå säger skärmen det under uppladdningen, och igen på skärmen för lyckad uppdatering, med en länk till Meshtastic nRF52 Bootloader, som gör Bluetooth-uppdateringar mycket snabbare.

#### Radera enheten under uppdateringen

Där appen erbjuder det visas en omkopplare **Radera enheten under uppdateringen** ovanför uppdateringsknappen. Det är ett val för just den uppdateringen och sparas aldrig.

| Metod | Vad raderingen gör |
|---|---|
| BLE / Wi-Fi OTA | Återställer enheten till fabriksinställningarna när uppdateringen är verifierad. Alla inställningar och Bluetooth-parningen tas bort. |
| USB | Töms helt på enhetens flash och installerar sedan den valda firmware från början. |

Det erbjuds inte för en lokal firmware-fil eller vid en återställningsuppdatering; USB-raderingen kör underhållssekvensen nedan (Android och dator). Över USB erbjuds det bara för noder med nRF52 och RP2040, och när appen inte kan radera en säkert visas omkopplaren avstängd med skälet. Därefter behöver enheten konfigureras — och paras — igen.

### Okänd hårdvara: välj typ

När appen inte kan avgöra vad hårdvaran är (ett hemmabyggt kretskort / PRIVATE_HW, eller en port eller enhet som valts utan anslutning) visar uppdateringsskärmen knapparna **ESP32**, **nRF52** och **RP2040**. Valet avgör vilket installationsprogram som används; sedan väljer du din egen fil. En typ som inte kan flashas över den nuvarande anslutningen är nedtonad. Alla versioner (kabel där systemet stöder det). Utan anslutning visas knapparna först efter att du valt **Inte i listan (DIY eller annat)** längst ner i modellistan. Frågan och det alternativet visas bara med den lokala filen, eftersom det inte finns något att hämta för ett sådant kretskort.

### ESP32 över Bluetooth utan anslutning till appen

En fungerande ESP32 som inte är ansluten till appen kan väljas i Bluetooth-enhetslistan (fliken ”Annan enhet”), anges med sin modell och flashas med en fil. Appen skickar då enheten OTA-läget-kommandot direkt och skriver filen över Bluetooth.

Det fungerar bara om enheten redan har en OTA-partition (det beror på hur den installerades; appen kan inte ändra det). Utan den vägrar enheten och ingenting ändras. Det fungerar inte heller på en enhet där hanterat läge är påslaget. Om det inte finns någon OTA-partition, anslut enheten med kabel och gör en full installation i appen (fabriks- / fullfil, även din egen fullfil från vår distribution). En full installation raderar inställningar, kanaler och nycklar, så spara en säkerhetskopia av dina data först. Efteråt finns OTA-partitionen.

### OTA via Wi-Fi (ESP32 ansluten till nätverket)

När en ESP32-nod är ansluten via nätverket i stället för Bluetooth erbjuder appen **Wi-Fi OTA**, som skickar samma uppdatering över TCP:

1. Anslut till noden över nätverket (se [Anslutningar](connections)).
2. Öppna skärmen Firmware-uppdatering och välj en version.
3. Tryck på **Uppdatera**. Håll noden och din telefon eller dator på samma nätverk under hela överföringen.

Wi-Fi OTA installerar ESP32-appens avbild, en `.bin`-fil, i stället för den `.uf2` som en USB-uppdatering använder. Appen väljer rätt fil ur versionen åt dig.

#### Första gången på en ESP32 med MT_SW-firmware: fullfilen (`-full.bin`)

Uppdatering över luften (OTA) från den här appen fungerar på en ESP32 först efter att du en gång flashat en särskild fullfil (`-full.bin`).

- Flasha den filen från en webbsida: den ursprungliga webbflasharen eller en annan. Att flasha den från den här appen fungerar inte.
- **Varning:** filen raderar alla inställningar i enheten. Gör först en säkerhetskopia av inställningarna, flasha sedan filen och återställ inställningarna.
- Därefter fungerar varje nästa uppdatering över Wi-Fi från den här appen.
- Om du redan flashat den ursprungliga firmware med webbflasharen och använt raderingsalternativet är det redan ordnat och du kan uppdatera direkt.
- Behöver du en `-full.bin` för din enhet, fråga MT_SW-teamet och berätta vilken hårdvara du har.

Samma information visas på skärmen Firmware-uppdatering när du väljer **Lokal fil** för en ESP32.

### ESP32 över USB (Android och dator)

**Val och verktyg:** ”Programuppdatering” eller ”Full installation”; avancerade inställningar finns bakom växeln.

**ESP32-verktyg (Android och dator).** Automatisk säkerhetskopia av inställningarna före flashning (kan stängas av), kontroll att filen passar partitionen, full minnessäkerhetskopia till en fil, chipinformation och en seriell monitor. Inte testat på en enhet. Säkerhetskopior innehåller enhetens nycklar, dela dem inte.

**Fler USB-alternativ för ESP32.** Bakom ESP32-växeln: komprimerad uppladdning (på som standard), hastighet upp till 921600, färdiga adresser för extra filer och minnesradering med bekräftelse. Flashstorleken läses från chipet. Inte testat på en enhet.

**Ren installation från en version över USB.** Med full installation påslagen hämtar appen enhetens .factory.bin själv. Inte testat på en enhet.

Anslut enheten med kabel och anslut till den över USB. En vanlig programfil skriver bara programmet. Fabriks- och fullfiler kräver ”Full installation”. Avancerat läge tillåter en adress, fler filer, radering av flashminnet (endast full installation) och snabbare skrivning. iPhone/iPad tillåter inte detta.

### Uppdatering via USB i appen

När din nRF52- eller RP2040-nod är ansluten över **USB/seriell** (i stället för Bluetooth) erbjuder skärmen Firmware-uppdatering **USB File Transfer**. Appen startar om enheten i uppdateringsläge och visar sedan **Uppdatera över USB** som numrerade steg: det första, att sätta radion i uppdateringsläge, är redan gjort, och **Välj enhet** frågar efter enhetens enhet, sedan skriver appen `.uf2`-filen dit. På datorn heter det steget **Spara firmware** och filen sparas via en filväljare. Alternativet visas bara vid en USB/seriell anslutning. Det finns inte över Bluetooth, och ESP32-noder har ingen USB-uppdateringsväg i appen.

![Uppdatera över USB som numrerade steg, så som datorn visar dem](../../assets/screenshots/firmware_usb_steps.png)

Webbappen kör samma uppdatering över Web Serial: den startar om noden i DFU-läge och sparar `.uf2` via webbläsarens spara-dialog; välj noderns DFU-enhet där. Där webbläsaren saknar spara-dialog kommer filen i stället som en nedladdning, och uppdateringen blir klar först när du kopierar den till enheten. Det är den enda uppdateringen webbappen erbjuder; Bluetooth-uppdateringar och ESP32-noder kräver Android- eller datorappen, eller [Web Flasher](https://flasher.meshtastic.org). Versionslistan hämtas bara från webbplatser som firmware-servern tillåter, så en egen kopia av webbappen uppdaterar från en lokal fil.

En nRF-bootloader från leverantören som levereras som `.zip` (t.ex. RAK WisBlock RAK4631) kan inte kopieras till enheten. Använd appens uppgradering av bootloadern, eller flasha `.zip` med ett seriellt DFU-verktyg som `adafruit-nrfutil`. En bootloader som levereras som `update-....uf2` **kan** installeras genom att kopiera den till enheten; så fungerar appens egen uppgradering av bootloadern. Appen visar ett tips när det bara går via serieporten.

### Fabriksradering och uppgradering av bootloadern

Över en **USB/seriell** anslutning kan nRF52- och RP2040-enheter raderas som en del av en uppdatering — det är valet **Radera enheten under uppdateringen** som beskrevs tidigare på den här sidan. nRF52-enheter erbjuder dessutom **Uppgradera bootloader** där en uppgraderad bootloader publicerats för kretskortet; RP2040-enheter kör ingen Adafruit-bootloader och ser därför aldrig det. Uppgraderingen installerar [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader)-versionen som anges på kortet.

Båda fungerar på Android och dator (på datorn väljer du enhetens mapp). iPhone/iPad har dem inte — använd [Web Flasher](https://flasher.meshtastic.org) på en dator.

Välj en firmware-version innan något av dem: appen döljer båda tills en version valts, eftersom firmware installeras om efter att enheten raderats eller den nya bootloadern skrivits.

Både en USB-radering och en uppgradering av bootloadern skriver två filer i tur och ordning, så du ombeds välja enhetens uppdateringsenhet två gånger: en gång för radering- eller bootloaderavbilden, sedan igen för firmware. Varje omgång visar sina numrerade steg. En radering startar så snart du trycker på **Välj enhet** och väljer enheten; en uppgradering av bootloadern visar först den installerade och senaste versionen, och ingenting skrivs förrän du trycker på **Installera bootloader**. **Hoppa över** installerar om firmware utan den.

Appen läser `INFO_UF2.TXT` från enheten du väljer för att bekräfta att det verkligen är enhetens uppdateringsenhet och för att identifiera kretskortet innan något skrivs.

Vid en uppgradering av bootloadern läser appen också den installerade bootloaderversionen från `INFO_UF2.TXT` och visar den bredvid den senaste versionen innan något skrivs. När den körande firmware inte rapporterar sin bootloader visas den installerade versionen först när enheten startat om i uppdateringsläge. Om de två stämmer lämnas bootloadern orörd: tryck på **Nästa** för att installera om firmware. Annars väljer du **Installera bootloader** för att skriva den, eller **Hoppa över** för att installera om firmware utan att ändra den.

![Den installerade och senaste bootloadern innan något skrivs](../../assets/screenshots/firmware_bootloader_review.png)

På nRF52 måste appen redan veta vilken Bluetooth-stack din enhet använder innan den startar, eftersom den inte kan läsa bootloadern förrän enheten startat om. Om den inte kan bekräfta stacken vägrar den att radera och hänvisar i stället till [Web Flasher](https://flasher.meshtastic.org). I Web Flasher kan fel Bluetooth-stack göra att noden bara går att återställa med en hårdvaruprogrammerare.

När enheten är läsbar beror hur en nRF52-enhet raderas på dess bootloader:

- **Nyare bootloaders raderar sig själva.** En bootloader som annonserar stöd för fabriksradering i `INFO_UF2.TXT` (OTAFIX 2.4 och senare) tar en enda, kortoberoende raderingsfil. Bootloadern tar bort dina inställningar, kanaler, nycklar och den sparade nodlistan själv, lämnar den installerade firmware kvar och kommer tillbaka som en uppdateringsenhet en eller två sekunder senare för firmware-filen. Det finns inget Bluetooth-stackval att få fel på den här vägen.
- **Äldre bootloaders kräver en raderning anpassad till Bluetooth-stacken.** På dessa skriver appen ett litet raderingsprogram anpassat till enhetens Bluetooth-stack och startar det sedan över serieporten. Om enheten rapporterar en annan stack än väntat vägrar appen i stället för att gissa.

Appen väljer väg utifrån vad enheten rapporterar; du väljer inte själv.

Precis som över Bluetooth frågar **Uppgradera bootloader** vilken bootloader som ska installeras (se nedan) och vad som ska läggas tillbaka: **din egen .uf2-fil** eller den officiella versionen, som bara skrivs när du väljer den, efter en varning.

### Bootloaderversion och uppgradering över Bluetooth

En nRF52-nod med firmware som rapporterar sin bootloaderversion visar den medan den körs. Enhetskortet på firmware-skärmen visar då en rad **Bootloader** med den senaste versionen bredvid, över vilken anslutning som helst. Alla bootloaders före 2.6.0 rapporterar samma värde, så de visar **Bootloader: äldre än 2.6.0**. En nod som inte rapporterar någon version visar ingen rad.

Skärmen erbjuder **Uppgradera bootloader** över Bluetooth när alla dessa gäller:

- noden är ansluten över Bluetooth

Efter att du tryckt på knappen väljer du **vilken bootloader** som ska installeras:

- **Senaste version** (standard). Om enheten redan har den skrivs ingenting.
- **Annan version**, även äldre, från versionslistan som hämtas från internet; hämtningen kontrolleras mot sin kontrollsumma.
- **Egen bootloader-fil**: `.zip` över Bluetooth, `.uf2` över USB.

Det senast hämtade bootloader-paketet finns kvar i appen: samma kan installeras igen utan internet, och versionslistan från senaste hämtningen finns kvar. Den ursprungliga firmware hämtas fortfarande från internet.

På uppdateringsskärmen behåller **Sparade bootloaders** paket för upp till 5 modeller (en version per modell) för platser utan internet. Ett sparat paket används automatiskt. När en nyare version kommer använder **Uppdatera** den för de sparade modellerna och hämtar den, **Ersätt** byter en modell mot en annan och **Ta bort** frigör en plats. Ta med din egen firmware-fil.

När du sparar väljer du **modell och version**. När en nyare kommer frågar uppdateringsskärmen om den ska hämtas för alla sparade modeller, för en, eller inte nu. **Bootloader manuellt** (ett hemmabyggt nRF52-kretskort eller ett utan känd modell) låter dig välja modell och version, hämta en gång eller spara den, och installera den med din egen firmware-fil. Modellnamnet kontrolleras då inte: ett fel val kan göra enheten obrukbar.

**nRF med kabel** (Android och dator): med en nRF52-enhet, ansluten eller vald från listan, erbjuder uppdateringsskärmen **Uppdatera bootloader** och **Radera** (bara radera, eller radera och installera firmware). Appen startar själv om enheten i uppdateringsläge (ansluten, eller vald från portlistan); om ingen enhet dyker upp, tryck två gånger på RESET. Välj sedan enheten. Över Bluetooth kan en bootloader också installeras på en enhet som valts utan anslutning (**Uppdatera bootloader**).

**Radering av nRF52 över Bluetooth (alla versioner).** Knappen **Radera** fungerar också över Bluetooth, även på iPhone/iPad och utan internet: appen skickar sitt eget lilla program, som tar bort inställningar, kanaler, nycklar, nodlistan och parningar på en nRF52840, och installerar sedan firmware eller lämnar enheten i uppdateringsläge. Bootloadern rörs inte; externt minne raderas inte. Före all radering (även med kabel) frågar appen en gång till och du måste bocka i en ruta. Inte testat på en enhet.

Uppdatering: en enhet som startar om under skrivning till enheten rapporteras inte längre som fel; ett tips att dra ur USB under en bootloaderuppdatering. Luftkvalitet: index för VOC och NOx.

Upp till 5 officiella firmware-versioner kan sparas för fältbruk under växeln på uppdateringsskärmen; med kabel erbjuder appen att installera firmware efter bootloadern.

Raderingsfiler sparas tillsammans med bootloaderna under växeln.

Skärmen har en knapp **Uppdatera bootloader**; val av modell och version manuellt öppnas från dess fönster (direkt över Bluetooth). **Radera** är nedtonad när den inte kan användas.

Över Bluetooth startar knappen **Uppdatera bootloader** enheten i uppdateringsläge av sig själv (alla versioner).

Sparade bootloaders öppnas från **växeln** i uppdateringsskärmens övre lista, med vilken enhet som helst (även ESP32) eller utan.

**Varning:** en fel, skadad eller äldre bootloader kan göra enheten permanent obrukbar. En annan version eller egen fil kräver ”Jag förstår risken”. Appen kan inte kontrollera att din egen fil passar kretskortet.

Appen frågar också vad som ska installeras efter bootloadern: **din egen OTA-.zip-fil** eller den ursprungliga versionen. Den ursprungliga installeras först när du väljer den, efter en varning om att annan firmware (t.ex. MT_SW_FIRMWARE) skulle förlora vissa funktioner. När enheten kör en firmware nyare än de officiella erbjuds bara din egen fil.

Dra ur USB-kabeln innan du startar. Med kabel inkopplad kommer den nya bootloadern upp som en uppdateringsenhet, inte över Bluetooth, och appen kan inte skicka firmware.

Appen skickar den nya bootloadern över Bluetooth och installerar sedan din fil eller den ursprungliga versionen, eftersom skrivning av bootloadern raderar den. Hela uppgraderingen tar cirka 10 minuter. Därefter visar raden **Bootloader** den senaste versionen.

Före skrivning verifierar appen hämtningen och läser kretskortets namn från bootloadern. Om paketet inte klarar verifieringen skrivs ingenting. Över Bluetooth fungerar uppgraderingen bara på en bootloader som använder Legacy DFU. På alla andra avbryts uppdateringen utan att något skrivs och appen försöker föra tillbaka noden till sin firmware. Om den står kvar i uppdateringsläge, se [Uppdateringen fastnade](#uppdateringen-fastnade). Om bootloadern anger ett annat kretskort eller inget, skrivs ingenting och noden startar om till sin firmware.

En nod som inte kommer tillbaka över Bluetooth efter att bootloadern skrivits kan färdigställas på något av två sätt: installera firmware från dess uppdateringsenhet över USB, eller dra ur den, återställ den och använd **Återuppta firmware-uppdatering** på fliken **Anslut**.

### Vad nRF52-bootloadern gör

Version 2.6.0 och senare av Meshtastic nRF52 Bootloader gör följande medan uppdateringsenheten är uppe.

- **Säkerhetskopia.** `CURRENT.UF2` på enheten är en kopia av den installerade firmware. Kopiera den från enheten för att göra en säkerhetskopia, eller tillbaka till enheten för att installera om.
- **Skärm.** På en nod med skärm visar titeln BOOTLOADER, ERASE, WRONG FILE eller NO FIRMWARE, och en förloppsindikator visar kopieringen.
- **Felrapport.** Efter ett fel registrerar bootloadern det en gång, och appen visar **Bootloader rapporterade ett fel:** med värdena `id`, `pc` och `info` första gången den läser enheten under en USB-uppdatering.
- **Fel fil.** En firmware-fil som kortet inte kan ta emot avvisas som WRONG FILE.
- **Avbruten kopiering.** Om kabeln dras ut mitt i kopieringen har noden ingen firmware. Sätt i den igen och kopiera firmware en gång till.
- **Vilande.** Efter 6 minuter utan uppdateringsaktivitet startar en nod med firmware den. En nod utan firmware väntar vidare.
- **Kretskort med en knapp.** T1000-E och MeshTracker X1 har ingen återställningsknapp. Håll knappen intryckt i cirka 3 sekunder medan noden startar för att gå in i uppdateringsläge. Mata ut enheten från datorn för att gå ur utan att kopiera en fil. Appens USB-uppdatering behöver ingen knapp.

### Andra flashalternativ

För återställning eller när varken OTA eller USB i appen är tillgängligt:
- Använd [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Eller [Meshtastic CLI-verktyget](https://meshtastic.org/docs/getting-started/flashing-firmware) på datorn

## Versionskanaler

| Kanal | Beskrivning |
|---------|-------------|
| Stabil | Rekommenderas för de flesta användare; testade versioner |
| Alpha | Förhandsversioner; kan innehålla fel |
| Lokal fil | Flasha en firmware-fil du väljer själv, i stället för en hämtad version. Knappen står på **Välj lokal fil**, och appen ber dig bekräfta filnamnet innan flashning |

## Checklista före uppdatering

Innan du uppdaterar:
- [ ] Batteri över 50 %, rekommenderas. Appen vägrar själv starta en uppdatering bara när noden rapporterar 10 % eller mindre
- [ ] En stabil anslutning över metoden du uppdaterar med: Bluetooth, Wi-Fi eller USB
- [ ] Anteckna dina nuvarande inställningar (de kan återställas vid större versionsbyten)
- [ ] Läs versionsanteckningarna för brytande ändringar
- [ ] Uppdatera själva MT_SW-appen, före eller tillsammans med firmware-uppdateringar, för att säkerställa kompatibilitet

## Efter uppdateringen

Efter att firmware skrivits kontrollerar appen uppdateringen och väntar tills enheten kommer tillbaka online:

![Startar om radion medan appen väntar på att den ska ansluta igen](../../assets/screenshots/firmware_verifying.png)

När uppdateringen lyckats:
- Noden startar om automatiskt
- Bluetooth-anslutningen återupprättas
- Kontrollera att dina inställningar är kvar
- Bekräfta den nya versionen på radiokortet överst på skärmen Firmware-uppdatering — den visas också på nodens detaljsida och på skärmen Anslutningar

![Firmware-uppdateringen lyckades](../../assets/screenshots/firmware_success.png)

## Felsökning

### Uppdateringen fastnade

Om uppdateringen verkar frusen:
- Ge den en minut. Efter att avbilden skrivits väntar appen upp till **60 sekunder** på att noden ska komma tillbaka och rapportera sin nya version, så en paus i verifieringssteget är väntat.
- Om den fortfarande är fast efter det, stäng av och på strömmen till noden.
- Försök uppdatera igen.

Meddelandet **Verifieringen tog för lång tid. Enheten återanslöt inte i tid.** betyder att avbilden skrevs men att noden inte kom tillbaka inom det fönstret. **Försök igen** väntar på noden igen utan att skriva något, och **Klar** lämnar skärmen. Om noden fortfarande inte återvänder, stäng av och på strömmen, öppna sedan skärmen Firmware-uppdatering igen och kontrollera versionen på radiokortet innan du kör uppdateringen igen.

### Uppdateringen blev inte klar

När en uppdatering stannar visar skärmen **Uppdateringen blev inte klar** med vad du ska göra härnäst. Där den enda förklaringen är ett tekniskt fel står det att uppdateringen stoppades innan den var klar, och **Detaljer** visar det felet. **Försök igen** kontrollerar noden igen; när en Bluetooth-uppdatering lämnat den väntande i uppdateringsläge erbjuder skärmen i stället återställningsuppdateringen.

![Fel vid firmware-uppdatering](../../assets/screenshots/firmware_error.png)

### Din radio gick inte in i uppdateringsläge

En nRF52-radio med en bootloader äldre än 2.6.0 startar ofta direkt tillbaka i sin firmware när en Bluetooth-uppdatering ber den vänta i uppdateringsläge. Skärmen säger det när alla dessa gäller: radion tog emot Bluetooth-uppdateringens omstartsbegäran, ingen skanning hittade den i uppdateringsläge efteråt, dess bootloader är äldre än 2.6.0 eller ej rapporterad, och appen har en nyare bootloader för det kretskortet. Uppdatera bootloadern över USB, försök sedan Bluetooth-uppdateringen igen: på Android, anslut radion till appen med kabel och tryck på **Uppgradera bootloader** under **Firmware-uppdateringar**; från en dator, följ [Uppdatera nRF52-bootloadern](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), guiden **Läs mer** öppnar. Om bootloadern redan är aktuell, glöm radion i telefonens Bluetooth-inställningar, para ihop den igen och försök på nytt: en gammal parning kan också hindra den från att gå in i uppdateringsläge.

### Radion startar inte efter uppdateringen

En Bluetooth-uppdatering som stannar halvvägs kan lämna noden väntande i bootloaderläge. När appen är frånkopplad visar fliken **Anslut** då ett kort **Slutför uppdateringen** med noden namngiven. Tryck på **Återuppta firmware-uppdatering** och håll noden nära så att appen kan flasha den igen, eller avfärda kortet om uppdateringen inte kan slutföras från telefonen.

Om appen sa att Bluetooth-uppdateringen inte kunde slutföras, följ instruktionen den gav: anslut noden över USB och spara firmware på dess uppdateringsenhet. Ett seriellt DFU-verktyg som `adafruit-nrfutil` fungerar också från en dator. En original-nRF-bootloader kan inte pålitligt slutföra en avbruten uppdatering över luften.

På Meshtastic nRF52 Bootloader 2.6.0 och senare kan en avbruten Bluetooth-uppdatering börja om, och var noden väntar beror på dess strömkälla:

- På batteri väntar den på Bluetooth-uppdateringen, så **Återuppta firmware-uppdatering** kan nå den.
- Inkopplad i en dator visar den NO FIRMWARE och kommer upp som sin uppdateringsenhet, inte över Bluetooth. Kopiera ditt kretskorts firmware `.uf2` till enheten, eller använd [Web Flasher](https://flasher.meshtastic.org). Dra ur den för att återuppta över Bluetooth. Appens USB-uppdatering kan inte startas här.

Annars, om din nod inte startar:
1. Försök ansluta via USB till en dator
2. Använd webbflasharen i återställnings- / DFU-läge
3. Flasha en känt fungerande firmware-version
4. Kontrollera det ursprungliga projektets Discord för enhetsspecifika återställningssteg

### Kompatibilitetsvarningar

Vid anslutning jämför appen nodens firmware mot två gränsvärden och reagerar olika på varje:

| Firmware-version | Vad du ser | Vad som händer |
|---|---|---|
| Under **2.3.15** | **Firmware-uppdatering krävs.** | Appen kopplar bort noden. Den arbetar inte mot firmware så gammal. |
| **2.3.15** upp till, men inte inklusive, **2.5.14** | **Firmware-uppdatering krävs** | Noden förblir ansluten, men dialogen blockerar resten av appen tills firmware uppdaterats. Den anger de installerade, lägsta och senaste stabila versionerna. **Uppdatera firmware** öppnar skärmen Firmware-uppdatering; **Koppla från** kopplar bort noden. |
| **2.5.14** eller nyare | Inget | — |

En versionssträng som appen inte kan tolka ignoreras i stället för att behandlas som för gammal, så en tillfällig läsning kopplar aldrig bort en fungerande nod.

## Relaterade ämnen

- [Anslutningar](connections) — återansluta efter en firmware-uppdatering
- [Guide för flashning av firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — fullständig genomgång av firmware-flashning på meshtastic.org
- [Stödda enheter](https://meshtastic.org/docs/hardware/devices) — kontrollera firmware-kompatibilitet per enhet
- [FAQ](https://meshtastic.org/docs/faq/) — vanliga frågor på meshtastic.org
