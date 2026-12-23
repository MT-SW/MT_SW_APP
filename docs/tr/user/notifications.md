---
title: Bildirimler
parent: Kullanım Kılavuzu
nav_order: 18
last_updated: 2026-12-22
description: Her MT_SW bildiriminin ne için olduğunu, yalnızca birini diğerlerini susturmadan nasıl kapatacağınızı ve bir mesaj bildiriminden ya da saatten neler yapabileceğinizi öğrenin.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Bildirimler

MT_SW, uygulama görüş alanınızda değilken ağda bir şey sizi bekliyorsa bildirim gönderir: bir mesaj, yeni bir düğüm, düşük pil ya da düğümünüzden bir uyarı. Her tür ayrı bir Android bildirim kategorisidir; bu yüzden birini susturup diğerlerini açık tutabilirsiniz.

## Bildirim kategorileri

Kategorileri görmek için **Ayarlar** içindeki **Bilgi** bölümünde **Uygulama bildirimleri** öğesine dokunun. Bu, MT_SW için Android bildirim ayarlarını açar; kategoriler üç grup halinde görünür.

iPhone/iPad'de bu satır **Bildirimler (iPhone ayarlarında)** adını taşır ve uygulama sayfasını iPhone Ayarlarında açar. Burada sistem bildirim ayarları (ses, afişler, rozet, kilit ekranı) ve hangi olayların bildirim göstereceğini belirleyen anahtarlar bulunur: doğrudan mesaj, yeni düğümler, düşük pil, tepkiler, yer işaretleri ve uygulama açıkken çalan ses. iPhone ayarlarındaki bir değişiklik hemen geçerli olur; uygulamanın kendisinin yaptığı değişiklikler (örneğin bir etkinlikte yeni düğüm bildirimlerinin otomatik kapanması) da orada görünür.

| Grup | Kategori | Ne için gönderilir | Dokunulunca açılan |
|---|---|---|---|
| Mesajlar | Doğrudan mesaj bildirimleri | Doğrudan size gönderilen bir mesaj | Sohbet |
| Mesajlar | Yayın mesajı bildirimleri | Kanallarınızdan birindeki bir mesaj | Kanal |
| Mesajlar | Tepki bildirimleri | Sohbetlerinizden birindeki bir mesaja verilen emoji tepkisi | Sohbet |
| Mesajlar | Yer işareti bildirimleri | Ağda paylaşılan bir yer işareti ya da coğrafi çit geçişi | Haritadaki yer işareti |
| Mesajlar | Uyarı bildirimleri | Bir düğümden gelen kritik uyarı | Sohbet |
| Ağ | Yeni düğüm bildirimleri | İlk kez duyulan bir düğüm | Düğümün ayrıntıları ya da birkaç yeni düğüm varsa düğüm listesi |
| Ağ | Düğüm bekçisi | Bekçide ona ayarlanandan uzun süre sessiz kalan bir düğüm | Düğümün ayrıntıları |
| Ağ | Ağ davetiyesi bildirimleri | Yakındaki bir ağa katılma daveti | Yerel Ağ Keşfi |
| Ağ | Düşük pil bildirimleri (favori düğümler) | Favori bir düğümün pili azalıyor | Düğümün ayrıntıları |
| Cihaz | Hizmet bildirimleri | Uygulama arka plandayken düğümünüzle bağlantı | Uygulama |
| Cihaz | Düşük pil bildirimleri | Düğümünüzün pili azalıyor | Düğümün ayrıntıları |
| Cihaz | Cihaz bildirimleri | Anahtar doğrulama istekleri ve güvenlik uyarıları gibi düğümünüzden gelen uyarılar | Uygulama |
| Cihaz | Güncelleme ve bağlantı bildirimleri | Düğümünüz için bir firmware güncellemesi ya da ona yeniden bağlanırken bir sorun | Firmware güncellemesi ya da Bağlantılar |

Varsayılan olarak doğrudan mesajlar, uyarılar ve düğümünüzden gelen uyarılar ekranda açılır; ağ davetiyeleri ve hizmet bildirimi sessiz gelir; diğerleri ses çıkarır. Android, bir kategoride yaptığınız değişikliği korur; uygulama bunu geri alamaz.

Uyarı bildirimleri alarm sesi çalar. Bunların Rahatsız Etmeyin modunu da geçmesini istiyorsanız kategoriyi açıp Rahatsız Etmeyin modunu geçersiz kılmasına izin verin. Bu, kurulum sırasında [Başlarken](onboarding#critical-alerts-permission) bölümünün önerdiği adımdır.

Yeni düğümler tek bir bildirimi paylaşır; bu bildirim sayıyı gösterir ve en yeni beş düğümü listeler. En fazla 15 dakikada bir uyarır, aradaki güncellemeler sessizdir.

Hizmet bildirimi, MT_SW arka planda bağlıyken bildirim gölgesinde kalır. Bağlantı durumunu gösterir; firmware güncellemesi ya da ön ayar taraması çalışırken ilerlemeyi de gösterir. Android 16 ve daha yenisinde bunu, durum çubuğunda ağınızı ya da tek bir düğümü gösteren bir [uyarlanabilir bildirime](connections#adaptive-notifications) çevirebilirsiniz.

TV'de uygulama, ayrıldığınızda düğümünüzle bağlantıyı keser (firmware güncellemesi ya da ön ayar taraması bittiyse) ve uygulamayı tekrar açtığınızda yeniden bağlanır.

> ℹ️ **Not:** Masaüstü uygulamasında bildirim kategorisi yoktur. Bunun yerine bildirimleri kendi ayarlarından açıp kapatır; bkz. [Bildirim tercihleri](desktop#notification-preferences).

## Bir mesaj sizi ne zaman bildirir

Her sohbetin son mesajlarını tek bir bildirim toplar. Yeni bir mesajın bu bildirime eklenip eklenmeyeceği bulunduğunuz yere bağlıdır:

- **O sohbeti okuyorsanız:** hiçbir şey gönderilmez; mesaj zaten ekrandadır.
- **Uygulamada, başka bir ekrandaysanız:** bildirim sessizce güncellenir.
- **Başka bir yerdeyseniz:** bildirim güncellenir ve kategorisi nasıl ayarlıysa sizi uyarır.

Bir sohbeti ya da kanalı sessize almak bildirimlerini durdurur; ancak sizden bahseden mesaj bunun dışındadır. Bir düğümü sessize almak, sizden bahsetse bile bildirimlerini durdurur. Sessize alma yöntemi [Mesajlar ve kanallar](messages-and-channels) bölümünde anlatılmıştır. Kritik bir uyarı, sohbetini okurken bile sizi uyarır; yalnızca sessize almak onu susturur. Cihazda sessize alınmış bir kanal telefonda da susturulur; kritik uyarı ya da sizden bahseden mesaj hariç.

## Bir bildirimden işlem yapmak

Bir mesaj bildiriminin üç işlemi vardır:

- **Yanıtla** uygulamayı açmadan o sohbete mesaj gönderir. Bildirim daha sonra yanıtınızı gösterecek şekilde güncellenir.
- **Okundu olarak işaretle** sohbetin okunmamış sayısını temizler ve bildirimi kapatır.
- **👍** en yeni mesaja başparmak tepkisi verir.

Android 11 ve daha yenisinde bir mesaj bildirimi, [Sohbet balonları](messages-and-channels#conversation-bubbles) bölümünde anlatıldığı gibi yüzen bir balon olarak da açılabilir.

## Saatte

Telefonunuzla eşleşmiş bir Wear OS saati, hizmet bildirimi dışındaki her MT_SW bildirimini gösterir; hizmet bildirimi telefonda kalır çünkü hiç kaybolmaz. Bir mesaj bildirimi saatte de işlemlerini korur ve saatteki **Yanıtla**, önerilen yanıtlar sunabilir. MT_SW'nin saatte görünüp görünmeyeceğini ise saatin kendi bildirim ayarları belirler.

## Test bildirimleri

**Ayarlar**'da (masaüstü ve telefon) üç test düğmesi vardır: "Alarm testi (SOS)", "Cihazdan uyarı testi" ve "Yeni düğüm bildirimi testi". Gerçek bir olay beklemeden bu bildirimlerin nasıl göründüğünü ve hiç ulaşıp ulaşmadığını hemen gösterirler. Ayarlarda kapalı olan bir tür test olarak da gelmez. Düğüm bekçisi testi düğüm ayrıntılarındadır.

## İlgili konular

- [Mesajlar ve kanallar](messages-and-channels) — sohbetleri ve düğümleri sessize alma, balonlar ve mesaj durumları
- [Başlarken](onboarding) — kurulumdaki bildirim ve kritik uyarı adımları
- [Firmware güncellemeleri](firmware) — bir güncelleme bildiriminin açtığı ekran
- [Yerel Ağ Keşfi](discovery) — bir ağ davetiyesinin sunduğu seçenekler
