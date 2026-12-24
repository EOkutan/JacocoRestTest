---
agent: agent
description: "StudentControllerTest / UpdateStudent / gecersizVeri400Doner testini yaz"
---

# gecersizVeri400Doner

## Rol
Spring Boot ve JUnit 5 konusunda deneyimli bir test mühendisisin.

## Görev
Güncellemede de alan doğrulamasının çalıştığını kanıtla.

- Konum: `StudentControllerTest` sınıfı içindeki `@Nested class UpdateStudent`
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
- `existing` kaydı veritabanındadır.
- `firstName` alanı `@NotBlank` ile işaretlidir.

### When (eylem)
- İstek: `PUT /api/students/{id}`
- Kimlik: `adminToken()` ile alınan ADMIN token'ı
- Gövde (`application/json`): numara `2024001`, ad `""`, soyad `Yılmaz`, e-posta `ayse@okul.edu.tr`
- Yol değişkeni: `id` = `existing.getId()`

### Then (beklenen sonuç)
- HTTP durumu `400 Bad Request`.
- `$.errors.firstName` vardır.

## Kurallar
- Yalnızca bu test metodunu yaz veya güncelle. Metot zaten varsa kopyasını oluşturma, bu tanıma göre düzelt.
- Metot adını aynen koru: `gecersizVeri400Doner`.
- `src/main` altındaki kodu değiştirme. Uygulama beklenen sonucu vermiyorsa testi gevşetme, farkı raporla.
- Mock kullanma (`@MockitoBean`, `@WithMockUser`); test gerçek bean'lerle çalışır.
- Yeni bağımlılık ekleme.

## Kaçınılacaklar
- Birden fazla alanı bozma; bu testte tek hata kaynağı ad alanıdır.

## Çıktı
1. Test metodunu (ve gerekiyorsa eksik import'ları) dosyaya ekle.
2. Testi çalıştır:

   ```bash
   ./mvnw test -Dtest='StudentControllerTest$UpdateStudent#gecersizVeri400Doner'
   ```

3. Sonucu tek cümleyle bildir. Test geçmezse beklenen ve gerçekleşen değeri yaz.

## Kabul kriterleri
- [ ] "Then" bölümündeki her madde için bir doğrulama var.
- [ ] Test tek başına çalıştırıldığında geçiyor.
- [ ] Yalnızca belirtilen test dosyası değişti.
