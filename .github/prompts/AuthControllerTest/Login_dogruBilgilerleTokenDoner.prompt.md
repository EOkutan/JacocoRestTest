---
agent: agent
description: "AuthControllerTest / Login / dogruBilgilerleTokenDoner testini yaz"
---

# dogruBilgilerleTokenDoner

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Doğru bilgilerle girişin Bearer token ve doğru geçerlilik süresi döndürdüğünü kanıtla.

- Konum: `AuthControllerTest` sınıfı içindeki `@Nested class Login`
- Dosya: [AuthControllerTest.java](../../../src/test/java/com/example/demo/auth/AuthControllerTest.java)
- Metot: `void dogruBilgilerleTokenDoner()`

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
- `createUser("zeynep", Role.USER)` çağrılır; şifresi `USER_PASSWORD` sabitidir.

### When (eylem)
- İstek: `POST /api/auth/login`
- Kimlik: Yok: `Authorization` başlığı hiç eklenmez
- Gövde (`application/json`): `username=zeynep`, `password=USER_PASSWORD`

### Then (beklenen sonuç)
- HTTP durumu `200 OK`.
- `$.accessToken` null değildir.
- `$.tokenType` = `Bearer`.
- `$.expiresIn` = `3600` (saniye; `app.jwt.expiration-minutes=60`).

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `dogruBilgilerleTokenDoner`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- `login()` yardımcı metodunu kullanma; bu testin konusu giriş yanıtının kendisidir.
- Token'ın tam değerini doğrulama.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AuthControllerTest$Login#dogruBilgilerleTokenDoner'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
