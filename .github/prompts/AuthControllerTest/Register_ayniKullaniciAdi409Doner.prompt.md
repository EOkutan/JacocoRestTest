---
agent: agent
description: "AuthControllerTest / Register / ayniKullaniciAdi409Doner testini yaz"
---

# ayniKullaniciAdi409Doner

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Alınmış bir kullanıcı adıyla ikinci kaydın reddedildiğini kanıtla.

- Konum: `AuthControllerTest` sınıfı içindeki `@Nested class Register`
- Dosya: [AuthControllerTest.java](../../../src/test/java/com/example/demo/auth/AuthControllerTest.java)
- Metot: `void ayniKullaniciAdi409Doner()`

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
- `createUser("mehmet", Role.USER)` ile kullanıcı önceden oluşturulur.

### When (eylem)
- İstek: `POST /api/auth/register`
- Kimlik: Yok: `Authorization` başlığı hiç eklenmez
- Gövde (`application/json`): `username=mehmet`, `password=parola123`

### Then (beklenen sonuç)
- HTTP durumu `409 Conflict`.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `ayniKullaniciAdi409Doner`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Geçersiz şifre kullanma; istek 409 yerine doğrulamadan 400 alır.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AuthControllerTest$Register#ayniKullaniciAdi409Doner'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
