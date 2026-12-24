---
agent: agent
description: "TokenServiceTest / tokenKullaniciAdiRolVeSureIcerir testini yaz"
---

# tokenKullaniciAdiRolVeSureIcerir

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
`TokenService.createToken` metodunun ürettiği JWT'nin doğru kullanıcı, rol, yayıncı ve süre içerdiğini kanıtla.

- Konum: `TokenServiceTest` sınıfı
- Dosya: [TokenServiceTest.java](../../../src/test/java/com/example/demo/auth/TokenServiceTest.java)
- Metot: `void tokenKullaniciAdiRolVeSureIcerir()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [TokenService.java](../../../src/main/java/com/example/demo/auth/TokenService.java)
- [TokenResponse.java](../../../src/main/java/com/example/demo/auth/TokenResponse.java)
- [JwtProperties.java](../../../src/main/java/com/example/demo/config/JwtProperties.java)
- [SecurityConfig.java](../../../src/main/java/com/example/demo/config/SecurityConfig.java)
- [application.properties](../../../src/main/resources/application.properties)
- [ApiTestSupport.java](../../../src/test/java/com/example/demo/support/ApiTestSupport.java)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.
- Test sınıfı `ApiTestSupport`'tan türer: `@SpringBootTest`, `@AutoConfigureMockMvc` ve `@Transactional` oradan gelir; veriler her testten sonra geri alınır.
- `TokenService` ve `JwtDecoder`, test sınıfına `@Autowired` ile alınır.

## Senaryo

### Given (ön koşul)
- `UsernamePasswordAuthenticationToken.authenticated("ayse", null, ...)` ile bir kimlik oluşturulur; tek yetkisi `ROLE_ADMIN`'dir.

### When (eylem)
- `tokenService.createToken(auth)` çağrılır.
- Dönen `accessToken`, uygulamanın kendi `JwtDecoder` bean'i ile çözülür (HTTP isteği yok).

### Then (beklenen sonuç)
- `jwt.getSubject()` = `ayse`.
- `roles` claim'i tam olarak `["ADMIN"]` içerir; `ROLE_` öneki yoktur.
- `iss` claim'i = `demo7`.
- `issuedAt` ile `expiresAt` arasındaki süre tam 60 dakikadır.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `tokenKullaniciAdiRolVeSureIcerir`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Token'ı elle Base64 ile çözme; imza doğrulanmamış olur.
- `jwt.getIssuer()` kullanma; `demo7` bir URL değildir. `getClaimAsString("iss")` kullan.
- Şu anki saatle karşılaştırma; test kararsızlaşır.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='TokenServiceTest#tokenKullaniciAdiRolVeSureIcerir'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
