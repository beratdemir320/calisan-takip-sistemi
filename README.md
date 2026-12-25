# Çalışan Takip Sistemi

Tam ve yarı zamanlı çalışanların performansını ve maaşını takip eden, Java ile yazılmış menülü konsol uygulaması. Kalıtım, polimorfizm, metot ezme (override) ve aşırı yükleme (overload) konularını uygular.

## Özellikler

- Tam zamanlı ve yarı zamanlı çalışan ekleme
- Çalışanları listeleme ve numarayla arama
- En yüksek maaşlı çalışanı gösterme
- Performans ortalaması 70 ve üzeri olanları listeleme

Kayıtlar bellekte tutulur, program kapanınca silinir.

## Örnek çıktı

İki örnek çalışan eklendikten sonra "Tüm çalışanları listele" seçeneği:

```text
-------------------------------------
Calisan No          : 101
Ad Soyad            : Ayse Yilmaz
Performans Puanlari : 85 90 78 
Performans Ortalamasi: 84.33
Basari Durumu       : Basarili
Calisan Turu        : Tam Zamanli
Temel Maas          : 42000.00 TL
Bonus               : 5000.00 TL
Toplam Maas         : 47000.00 TL
-------------------------------------
Calisan No          : 102
Ad Soyad            : Mehmet Kaya
Performans Puanlari : 60 72 65 
Performans Ortalamasi: 65.67
Basari Durumu       : Basarisiz
Calisan Turu        : Yari Zamanli
Calisilan Saat      : 80
Saatlik Ucret       : 250.00 TL
Toplam Maas         : 20000.00 TL
```

## Çalıştırma

```bash
javac -encoding UTF-8 -d out src/calisantakip/*.java
java -cp out calisantakip.CalisanYonetimi
```
