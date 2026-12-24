---
agent: agent
description: "UserControllerTest / userKendiBilgileriniGorur testini yaz"
---

# userKendiBilgileriniGorur

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
USER rolündeki kullanıcının kendi bilgilerini görebildiğini kanıtla.

- Konum: `UserControllerTest` sınıfı
- Dosya: [UserControllerTest.java](../../../src/test/java/com/example/demo/user/UserControllerTest.java)
- Metot: `void userKendiBilgileriniGorur()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [UserController.java](../../../src/main/java/com/example/demo/user/UserController.java)
- [UserResponse.java](../../../src/main/java/com/example/demo/user/UserResponse.java)
- [SecurityConfig.java](../../../src/main/java/com/example/demo/config/SecurityConfig.java)
- [ApiTestSupport.java](../../../src/test/java/com/example/demo/support/ApiTestSupport.java)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.
- Test sınıfı `ApiTestSupport`'tan türer: `@SpringBootTest`, `@AutoConfigureMockMvc` ve `@Transactional` oradan gelir; veriler her testten sonra geri alınır.
- Kullanılacak hazır üyeler: `mvc`, `users`, `passwordEncoder`, `createUser()`, `login()`, `adminToken()`, `userToken()`, `bearer()`, `json()`.

## Senaryo

### Given (ön koşul)
- `ogrenci1` kullanıcısı `userToken()` tarafından oluşturulur.

### When (eylem)
- İstek: `GET /api/users/me`
- Kimlik: `userToken()` ile alınan USER token'ı (`ogrenci1` kullanıcısını kendisi oluşturur)

### Then (beklenen sonuç)
- HTTP durumu `200 OK`.
- `$.username` = `ogrenci1`.
- `$.role` = `USER`.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `userKendiBilgileriniGorur`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- `ogrenci1` kullanıcısını ayrıca oluşturma; benzersizlik kuralı ihlal edilir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='UserControllerTest#userKendiBilgileriniGorur'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
