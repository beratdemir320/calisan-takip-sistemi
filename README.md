# Çalışan Takip Sistemi

Tam ve yarı zamanlı çalışanların performansını ve maaşını takip eden, Java ile yazılmış menülü konsol uygulaması. Kalıtım, polimorfizm, metot ezme (override) ve aşırı yükleme (overload) konularını uygular.

## Özellikler

- Tam zamanlı ve yarı zamanlı çalışan ekleme
- Çalışanları listeleme ve numarayla arama
- En yüksek maaşlı çalışanı gösterme
- Performans ortalaması 70 ve üzeri olanları listeleme

Kayıtlar bellekte tutulur, program kapanınca silinir.

## Çalıştırma

```bash
javac -encoding UTF-8 -d out src/calisantakip/*.java
java -cp out calisantakip.CalisanYonetimi
```
