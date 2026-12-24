---
agent: agent
description: "AuthControllerTest / TokenValidation / bozukToken401Doner testini yaz"
---

# bozukToken401Doner

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
JWT biçiminde olmayan bir token'ın reddedildiğini kanıtla.

- Konum: `AuthControllerTest` sınıfı içindeki `@Nested class TokenValidation`
- Dosya: [AuthControllerTest.java](../../../src/test/java/com/example/demo/auth/AuthControllerTest.java)
- Metot: `void bozukToken401Doner()`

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
- Token sabit ve geçersiz bir metindir: `bu.gecerli.degil`.

### When (eylem)
- İstek: `GET /api/users/me`
- Kimlik: `bearer("bu.gecerli.degil")`

### Then (beklenen sonuç)
- HTTP durumu `401 Unauthorized`.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `bozukToken401Doner`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Başlığı tamamen kaldırma; o senaryo `UserControllerTest` içindedir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AuthControllerTest$TokenValidation#bozukToken401Doner'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
