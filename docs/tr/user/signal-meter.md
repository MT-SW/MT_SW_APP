---
title: MT_SW sinyal ölçerinin çalışma biçimi
parent: Kullanım Kılavuzu
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# MT_SW sinyal ölçerinin çalışma biçimi

Sinyal ölçer — bir düğümün yanındaki çubuklar ya da durum rengi — bir hücresel telefonun ya da Wi-Fi yönlendiricisinin çubuklarından farklı hesaplanır. Bu sayfa neyi ölçtüğünü ve aynı okumanın başka bir önayarda neden farklı bir anlama gelebileceğini açıklar.

## RSSI ve SNR

LoRa radyosu bir mesaj her aldığında iki ölçüm bildirir:

- **RSSI (Alınan Sinyal Gücü Göstergesi)** — anten üzerine düşen ham güç.
- **SNR (Sinyal-Gürültü Oranı)** — sinyalin arka plan gürültüsünün ne kadar üstünde olduğu.

> 💡 **İpucu:** RSSI'yi bir arkadaşınızın ne kadar yüksek sesle konuştuğu, SNR'yi ise odadaki gürültünün içinden onun sesini ne kadar kolay ayırt edebildiğiniz olarak düşünün. Bir rock konserinde bağıran bir arkadaş yüksek sesli (yüksek RSSI) ama anlaşılmaz olabilir (kötü SNR), sessiz bir kütüphanede bir fısıltı ise cılızdır (düşük RSSI) ama tamamen net olabilir (harika SNR).

## Gürültü tabanının altında çözme

FM ya da Wi-Fi gibi standart radyolar, arka plan gürültüsü sinyalden yüksek olduğunda (negatif SNR) sinyali statik içinde kaybeder. LoRa'nın yayılmış spektrum modülasyonu, gürültü daha yüksek olsa bile radyonun sinyali gürültüden çekip çıkarmasına izin verir; bu yüzden LoRa'da negatif SNR değerleri yaygın ve beklenendir — örneğin −10 dB, sinyalin arka plan gürültüsünden 10 desibel zayıf olduğu anlamına gelir.

Her modem önayarının bir SNR sınırı vardır: o önayarın hâlâ bir mesajı çözebildiği en düşük SNR. Daha yavaş önayarlar daha zayıf, daha gürültülü bir sinyali tolere eder (daha negatif bir sınır, daha uzun menzil); daha hızlı önayarlar daha güçlü bir sinyal gerektirir (daha az negatif bir sınır, daha kısa menzil).

## Sinyal kalitesini değerlendirme

Uygulama, sinyal kalitesini (Yok, Kötü, Orta ya da İyi) etkin önayarın SNR sınırına göre SNR'den değerlendirir. Hem RSSI hem de bir gürültü tabanı okuması mevcut olduğunda, bunların farkını da sınıra göre değerlendirir ve iki değerlendirmeden kötü olanını kullanır. Aksi halde yalnızca SNR'yi kullanır.

Elle bir LoRa yapılandırmasıyla (önayar yok) taban, o yapılandırmanın yayılma faktöründen (SF) gelir; aynı SF'li önayar gibi. Dar ve lite bantların kendi sınırları vardır (SF7'de dar bant −3/−7/−12 dB, SF9'da lite bant −5/−10/−15 dB) ve her daha yüksek SF için 2,5 dB düşürülür.

Değerlendirme önayara göre yapıldığından, aynı SNR farklı önayarlarda farklı değerlendirilir. −16 dB'lik bir SNR, Long Fast'te (SNR sınırı −17,5 dB) İyi olarak değerlendirilir, ama Short Fast'te (SNR sınırı −7,5 dB) Yok olarak. `limit` etkin önayarın SNR sınırı olsun:

| Düzey | Çubuklar | Ölçüt | Anlamı |
|-------|----------|---------|---------|
| İyi | Tam | SNR, `limit` değerinin üstünde | Demodülasyon tabanının rahatça üzerinde — sağlıklı bir bağlantı. |
| Orta | 3 | `limit` değerinin 5,5 dB altından az | Çözülebilir, ama tabana yaklaşıyor. |
| Kötü | 2 | `limit` değerinin 5,5 dB ile 7,5 dB altı arası | Önayarın toparlayabileceğinin sınırında. |
| Yok | 1 | `limit` değerinin 7,5 dB'den fazla altında | Önayarın tabanının çok altında; bu düğümden gelen sonraki paketler büyük olasılıkla kaybolur. |

Simge asla boş görünmez, bu yüzden çubukları dikkatle sayın: tek çubuk Yok anlamına gelir, zayıf ama kullanılabilir bir bağlantı değil; İyi ise dağınık çubuklar değil, sağlam bir kama şeklidir. Bilinmeyen olarak etiketlenmiş gri üç çubuklu bir simge ise başka bir durumdur — paket hiç SNR ölçümü taşımadı, bu da bir ölçüm yapılıp çok zayıf bulunmasıyla aynı şey değildir.

> ℹ️ **Not:** Traceroute ve komşu bilgisi SNR renkleri de etkin önayarın sınırlarını kullanır. RSSI metninin ayrı güç renkleri vardır: −115 dBm'in üstünde yeşil, −120 dBm'in üstünde sarı, −126 dBm'in üstünde turuncu, −126 dBm ya da daha düşükte kırmızı.

## Yerel girişimi teşhis etme

Çok iyi bir RSSI ile bir ya da iki çubuklu bir değerlendirme (Yok ya da Kötü) yan yana geliyorsa, bu mesafeyi değil yerel girişimi işaret eder. Ucuz bir güç kaynağı, gürültülü bir bilgisayar ya da yakındaki bir verici, aksi halde güçlü bir sinyali bastıracak kadar statik üretebilir.

## Sinyal bilgisinin göründüğü yerler

Uygulamada sinyal verisi birkaç yerde görünür:

- **Düğüm listesi** — bir sinyal çubukları simgesi, yalnızca düğümünüzün doğrudan LoRa üzerinden duyduğu düğümler için gösterilir. Bir atlama üzerinden ulaşılan düğüm bunun yerine atlama sayısını gösterir, çünkü düğümünüzün ölçtüğü SNR, tüm yolu değil son atlamayı tanımlar
- **Düğüm ayrıntısı** — ekranın üstündeki **Ayrıntılar** kartında SNR, RSSI ve kalite sözcüğü
- **Traceroute** — her atlama düğümü için atlama başına sinyal kalitesi
- **Sinyal kalitesi** — ölçüm grafiklerindeki geçmiş SNR ve RSSI verisi

![Düğüm listesi girdisi, İyi sinyal değerlendirmesiyle: 12,5 dB SNR, −42 dBm RSSI ve yeşil sinyal gücü simgesi](../../assets/screenshots/nodes_signal_info.png)

## İlgili konular

- [Düğümler](nodes) — sinyal çubuklarının düğüm listesinde nerede göründüğü
- [Düğüm ölçümleri](node-metrics) — SNR/RSSI geçmişi ve düğüm başına sinyal kalitesi başvurusu
- [Ayarlar — Cihaz ve Kullanıcı](settings-radio-user) — modem önayarları ve SNR sınırları