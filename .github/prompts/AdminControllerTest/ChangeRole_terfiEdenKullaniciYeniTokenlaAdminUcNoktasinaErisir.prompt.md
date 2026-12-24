---
agent: agent
description: "AdminControllerTest / ChangeRole / terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir testini yaz"
---

# terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Rolü yükseltilen kullanıcının yeniden giriş yapınca yönetici yetkisi kazandığını uçtan uca kanıtla.

- Konum: `AdminControllerTest` sınıfı içindeki `@Nested class ChangeRole`
- Dosya: [AdminControllerTest.java](../../../src/test/java/com/example/demo/user/AdminControllerTest.java)
- Metot: `void terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir()`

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
- `createUser("ali", Role.USER)` ile hedef kullanıcı oluşturulur ve `ali` değişkeninde tutulur.

### When (eylem)
- 1. istek: `PUT /api/admin/users/{id}/role`, `id` = `ali.getId()`, `adminToken()` ile alınan ADMIN token'ı, gövde `role=ADMIN`
- 2. adım: `login("ali", USER_PASSWORD)` ile **yeni** token alınır
- 3. istek: `GET /api/admin/users`, `ali` kullanıcısının yeni token'ıyla

### Then (beklenen sonuç)
- 1. istek `200 OK` döner.
- 3. istek `200 OK` döner.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Token'ı rol değişikliğinden önce alma; roller token içine giriş anında yazılır, eski token USER kalır.
- Rolü doğrudan repository ile değiştirme; akış API üzerinden geçmelidir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AdminControllerTest$ChangeRole#terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
