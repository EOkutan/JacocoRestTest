---
agent: agent
description: "Demo7ApplicationTests / contextLoads testini yaz"
---

# contextLoads

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Uygulamanın Spring context'inin tüm bean'leriyle, varsayılan ayarlarla hatasız açıldığını kanıtla.

- Konum: `Demo7ApplicationTests` sınıfı
- Dosya: [Demo7ApplicationTests.java](../../../src/test/java/com/example/demo/Demo7ApplicationTests.java)
- Metot: `void contextLoads()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [Demo7Application.java](../../../src/main/java/com/example/demo/Demo7Application.java)
- [DataInitializer.java](../../../src/main/java/com/example/demo/config/DataInitializer.java)
- [application.properties](../../../src/main/resources/application.properties)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.

## Senaryo

### Given (ön koşul)
- Sınıf yalnızca `@SpringBootTest` ile işaretlidir; `ApiTestSupport`'tan türemez.
- Profil veya özel property verilmez.

### When (eylem)
- Spring test altyapısı context'i başlatır; test metodunun gövdesi boştur.

### Then (beklenen sonuç)
- Context istisna fırlatmadan açılır ve test geçer.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `contextLoads`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Bean mock'lama veya context'i daraltma (`classes = ...`); bu, testin amacını yok eder.
- Boş gövdeyi `assertTrue(true)` gibi anlamsız bir doğrulamayla doldurma.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='Demo7ApplicationTests#contextLoads'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
