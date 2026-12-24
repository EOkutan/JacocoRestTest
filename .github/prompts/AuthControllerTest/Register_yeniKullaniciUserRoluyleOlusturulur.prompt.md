---
agent: agent
description: "AuthControllerTest / Register / yeniKullaniciUserRoluyleOlusturulur testini yaz"
---

# yeniKullaniciUserRoluyleOlusturulur

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Yeni kullanıcının `USER` rolüyle oluşturulduğunu, şifrenin yanıtta sızmadığını ve veritabanında hash'li saklandığını kanıtla.

- Konum: `AuthControllerTest` sınıfı içindeki `@Nested class Register`
- Dosya: [AuthControllerTest.java](../../../src/test/java/com/example/demo/auth/AuthControllerTest.java)
- Metot: `void yeniKullaniciUserRoluyleOlusturulur()`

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
- `ayse` adında bir kullanıcı yoktur.

### When (eylem)
- İstek: `POST /api/auth/register`
- Kimlik: Yok: `Authorization` başlığı hiç eklenmez
- Gövde (`application/json`): `username=ayse`, `password=parola123`

### Then (beklenen sonuç)
- HTTP durumu `201 Created`.
- `$.id` null değildir.
- `$.username` = `ayse`.
- `$.role` = `USER`.
- `$.password` alanı yanıtta yoktur.
- `users.findByUsername("ayse")` kaydı bulur ve kayıtlı şifre `parola123` değerine eşit değildir.
- `passwordEncoder.matches("parola123", kayıtlıŞifre)` `true` döner.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `yeniKullaniciUserRoluyleOlusturulur`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Hash'i sabit bir metinle karşılaştırma; BCrypt her seferinde farklı değer üretir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AuthControllerTest$Register#yeniKullaniciUserRoluyleOlusturulur'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
