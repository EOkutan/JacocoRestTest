---
agent: agent
description: "AuthControllerTest / Login / alinanTokenKorumaliUcNoktadaCalisir testini yaz"
---

# alinanTokenKorumaliUcNoktadaCalisir

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Girişten alınan gerçek token'ın korumalı bir uç noktada kabul edildiğini kanıtla.

- Konum: `AuthControllerTest` sınıfı içindeki `@Nested class Login`
- Dosya: [AuthControllerTest.java](../../../src/test/java/com/example/demo/auth/AuthControllerTest.java)
- Metot: `void alinanTokenKorumaliUcNoktadaCalisir()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [AuthController.java](../../../src/main/java/com/example/demo/auth/AuthController.java)
- [RegisterRequest.java](../../../src/main/java/com/example/demo/auth/RegisterRequest.java)
- [LoginRequest.java](../../../src/main/java/com/example/demo/auth/LoginRequest.java)
- [TokenResponse.java](../../../src/main/java/com/example/demo/auth/TokenResponse.java)
- [SecurityConfig.java](../../../src/main/java/com/example/demo/config/SecurityConfig.java)
- [GlobalExceptionHandler.java](../../../src/main/java/com/example/demo/common/GlobalExceptionHandler.java)
- [ApiTestSupport.java](../../../src/test/java/com/example/demo/support/ApiTestSupport.java)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.
- Test sınıfı `ApiTestSupport`'tan türer: `@SpringBootTest`, `@AutoConfigureMockMvc` ve `@Transactional` oradan gelir; veriler her testten sonra geri alınır.
- Kullanılacak hazır üyeler: `mvc`, `users`, `passwordEncoder`, `createUser()`, `login()`, `adminToken()`, `userToken()`, `bearer()`, `json()`.

## Senaryo

### Given (ön koşul)
- Token `adminToken()` ile alınır; bu metot gerçek `/api/auth/login` adresini çağırır.

### When (eylem)
- İstek: `GET /api/users/me`
- Kimlik: `adminToken()` ile alınan ADMIN token'ı

### Then (beklenen sonuç)
- HTTP durumu `200 OK`.
- `$.username` = `ADMIN_USERNAME`.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `alinanTokenKorumaliUcNoktadaCalisir`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- `@WithMockUser` veya `jwt()` post-processor kullanma; gerçek token zinciri test edilmez.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AuthControllerTest$Login#alinanTokenKorumaliUcNoktadaCalisir'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
