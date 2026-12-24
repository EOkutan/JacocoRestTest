---
agent: agent
description: "AdminControllerTest / ChangeRole / adminKullaniciyiAdminYapabilir testini yaz"
---

# adminKullaniciyiAdminYapabilir

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
ADMIN'in başka bir kullanıcının rolünü değiştirebildiğini ve değişikliğin kaydedildiğini kanıtla.

- Konum: `AdminControllerTest` sınıfı içindeki `@Nested class ChangeRole`
- Dosya: [AdminControllerTest.java](../../../src/test/java/com/example/demo/user/AdminControllerTest.java)
- Metot: `void adminKullaniciyiAdminYapabilir()`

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
- İstek: `PUT /api/admin/users/{id}/role`
- Kimlik: `adminToken()` ile alınan ADMIN token'ı
- Gövde (`application/json`): `role=ADMIN`
- Yol değişkeni: `id` = `ali.getId()`

### Then (beklenen sonuç)
- HTTP durumu `200 OK`.
- `$.role` = `ADMIN`.
- `users.findById(ali.getId())` ile okunan kaydın rolü `Role.ADMIN`'dir.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `adminKullaniciyiAdminYapabilir`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Yalnızca yanıtı doğrulayıp repository kontrolünü atlama.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AdminControllerTest$ChangeRole#adminKullaniciyiAdminYapabilir'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
