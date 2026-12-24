---
agent: agent
description: "AdminControllerTest / ListUsers / adminTumKullanicilariListeler testini yaz"
---

# adminTumKullanicilariListeler

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
ADMIN'in tüm kullanıcıları listeleyebildiğini ve şifrelerin sızmadığını kanıtla.

- Konum: `AdminControllerTest` sınıfı içindeki `@Nested class ListUsers`
- Dosya: [AdminControllerTest.java](../../../src/test/java/com/example/demo/user/AdminControllerTest.java)
- Metot: `void adminTumKullanicilariListeler()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [AdminController.java](../../../src/main/java/com/example/demo/user/AdminController.java)
- [ChangeRoleRequest.java](../../../src/main/java/com/example/demo/user/ChangeRoleRequest.java)
- [UserResponse.java](../../../src/main/java/com/example/demo/user/UserResponse.java)
- [SecurityConfig.java](../../../src/main/java/com/example/demo/config/SecurityConfig.java)
- [GlobalExceptionHandler.java](../../../src/main/java/com/example/demo/common/GlobalExceptionHandler.java)
- [ApiTestSupport.java](../../../src/test/java/com/example/demo/support/ApiTestSupport.java)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.
- Test sınıfı `ApiTestSupport`'tan türer: `@SpringBootTest`, `@AutoConfigureMockMvc` ve `@Transactional` oradan gelir; veriler her testten sonra geri alınır.
- Kullanılacak hazır üyeler: `mvc`, `users`, `passwordEncoder`, `createUser()`, `login()`, `adminToken()`, `userToken()`, `bearer()`, `json()`.

## Senaryo

### Given (ön koşul)
- `createUser("ali", Role.USER)` ile ikinci bir kullanıcı oluşturulur.

### When (eylem)
- İstek: `GET /api/admin/users`
- Kimlik: `adminToken()` ile alınan ADMIN token'ı

### Then (beklenen sonuç)
- HTTP durumu `200 OK`.
- `$[*].username` listesi `admin` ve `ali` değerlerini içerir (`hasItems`).
- Hiçbir öğede `password` alanı yoktur.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `adminTumKullanicilariListeler`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Listenin tam boyutunu veya sırasını doğrulama; test başka kullanıcılara bağımlı hale gelir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AdminControllerTest$ListUsers#adminTumKullanicilariListeler'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
