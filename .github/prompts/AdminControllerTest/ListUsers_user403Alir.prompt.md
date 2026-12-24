---
agent: agent
description: "AdminControllerTest / ListUsers / user403Alir testini yaz"
---

# user403Alir

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
USER rolünün kullanıcı listesine erişemediğini kanıtla.

- Konum: `AdminControllerTest` sınıfı içindeki `@Nested class ListUsers`
- Dosya: [AdminControllerTest.java](../../../src/test/java/com/example/demo/user/AdminControllerTest.java)
- Metot: `void user403Alir()`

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
- Ek veri gerekmez.

### When (eylem)
- İstek: `GET /api/admin/users`
- Kimlik: `userToken()` ile alınan USER token'ı (`ogrenci1` kullanıcısını kendisi oluşturur)

### Then (beklenen sonuç)
- HTTP durumu `403 Forbidden`.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `user403Alir`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- 401 bekleme; kullanıcı tanınmıştır, yalnızca yetkisi yoktur.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='AdminControllerTest$ListUsers#user403Alir'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
