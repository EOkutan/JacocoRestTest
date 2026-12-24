---
agent: agent
description: "StudentControllerTest / CreateStudent / gecersizVeri400Doner testini yaz"
---

# gecersizVeri400Doner

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Birden fazla geçersiz alanın tek yanıtta, alan bazında bildirildiğini kanıtla.

- Konum: `StudentControllerTest` sınıfı içindeki `@Nested class CreateStudent`
- Dosya: [StudentControllerTest.java](../../../src/test/java/com/example/demo/student/StudentControllerTest.java)
- Metot: `void gecersizVeri400Doner()`

## Bağlam
Yazmaya başlamadan önce şu dosyaları oku:
- [StudentController.java](../../../src/main/java/com/example/demo/student/StudentController.java)
- [StudentService.java](../../../src/main/java/com/example/demo/student/StudentService.java)
- [StudentRequest.java](../../../src/main/java/com/example/demo/student/StudentRequest.java)
- [StudentRepository.java](../../../src/main/java/com/example/demo/student/StudentRepository.java)
- [SecurityConfig.java](../../../src/main/java/com/example/demo/config/SecurityConfig.java)
- [GlobalExceptionHandler.java](../../../src/main/java/com/example/demo/common/GlobalExceptionHandler.java)
- [ApiTestSupport.java](../../../src/test/java/com/example/demo/support/ApiTestSupport.java)

Test ortamı:
- Java 21, Spring Boot 4.2, JUnit 5.
- Test sınıfı `ApiTestSupport`'tan türer: `@SpringBootTest`, `@AutoConfigureMockMvc` ve `@Transactional` oradan gelir; veriler her testten sonra geri alınır.
- Kullanılacak hazır üyeler: `mvc`, `users`, `passwordEncoder`, `createUser()`, `login()`, `adminToken()`, `userToken()`, `bearer()`, `json()`.
- `@BeforeEach` şu kaydı oluşturur ve `existing` alanında tutar: numara `2024001`, ad `Ayşe`, soyad `Yılmaz`, e-posta `ayse@okul.edu.tr`.
- Gövdeler sınıftaki `studentJson(number, first, last, email)` metoduyla üretilir.
- `StudentRepository`, `students` adıyla `@Autowired` alınır.

## Senaryo

### Given (ön koşul)
- Kurallar: `studentNumber` ve `lastName` `@NotBlank`, `email` `@Email`.

### When (eylem)
- İstek: `POST /api/students`
- Kimlik: `adminToken()` ile alınan ADMIN token'ı
- Gövde (`application/json`): numara `""`, ad `Mehmet`, soyad `""`, e-posta `eposta-degil`

### Then (beklenen sonuç)
- HTTP durumu `400 Bad Request`.
- `$.errors.studentNumber` vardır.
- `$.errors.lastName` vardır.
- `$.errors.email` vardır.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `gecersizVeri400Doner`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- USER token'ı kullanma; istek doğrulamadan önce 403 alır.
- Hata mesajı metnini doğrulama; metin dil ayarına göre değişir.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='StudentControllerTest$CreateStudent#gecersizVeri400Doner'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
