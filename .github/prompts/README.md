# Test prompt'ları

Her klasör bir test sınıfına, her dosya o sınıftaki bir test case'ine karşılık gelir.

## Copilot ile kullanım

1. Copilot Chat'i **Agent** modunda aç.
2. İlgili `.prompt.md` dosyasını sohbete ekle (sürükle bırak veya dosya ekleme) ve "Bu prompt'u uygula" yaz.
3. Copilot'un değişikliğini incele, ardından `./mvnw test` ile tüm testleri çalıştır.

Dosya adı biçimi: `<NestedSınıf>_<testMetodu>.prompt.md`. Nested sınıfı olmayan testlerde yalnızca metot adı vardır.

Bir testin beklenen davranışı değişirse önce prompt'u, sonra testi güncelle.

## Demo7ApplicationTests (1)

Spring context açılışı

| Prompt | Doğruladığı davranış |
|---|---|
| [contextLoads](Demo7ApplicationTests/contextLoads.prompt.md) | Uygulamanın Spring context'inin tüm bean'leriyle, varsayılan ayarlarla hatasız açıldığını kanıtla. |

## AuthControllerTest (10)

Kayıt, giriş ve token doğrulama

| Prompt | Doğruladığı davranış |
|---|---|
| [Register / yeniKullaniciUserRoluyleOlusturulur](AuthControllerTest/Register_yeniKullaniciUserRoluyleOlusturulur.prompt.md) | Yeni kullanıcının `USER` rolüyle oluşturulduğunu, şifrenin yanıtta sızmadığını ve veritabanında hash'li saklandığını kanıtla. |
| [Register / ayniKullaniciAdi409Doner](AuthControllerTest/Register_ayniKullaniciAdi409Doner.prompt.md) | Alınmış bir kullanıcı adıyla ikinci kaydın reddedildiğini kanıtla. |
| [Register / gecersizIstek400Doner](AuthControllerTest/Register_gecersizIstek400Doner.prompt.md) | Uzunluk kurallarını ihlal eden kaydın alan bazlı hatalarla reddedildiğini kanıtla. |
| [Login / dogruBilgilerleTokenDoner](AuthControllerTest/Login_dogruBilgilerleTokenDoner.prompt.md) | Doğru bilgilerle girişin Bearer token ve doğru geçerlilik süresi döndürdüğünü kanıtla. |
| [Login / alinanTokenKorumaliUcNoktadaCalisir](AuthControllerTest/Login_alinanTokenKorumaliUcNoktadaCalisir.prompt.md) | Girişten alınan gerçek token'ın korumalı bir uç noktada kabul edildiğini kanıtla. |
| [Login / yanlisSifre401Doner](AuthControllerTest/Login_yanlisSifre401Doner.prompt.md) | Var olan kullanıcının yanlış şifreyle giriş yapamadığını kanıtla. |
| [Login / olmayanKullanici401Doner](AuthControllerTest/Login_olmayanKullanici401Doner.prompt.md) | Kayıtlı olmayan kullanıcının girişte 401 aldığını (404 değil) kanıtla. |
| [Login / bosAlanlar400Doner](AuthControllerTest/Login_bosAlanlar400Doner.prompt.md) | Boş kullanıcı adı ve şifrenin kimlik doğrulamadan önce reddedildiğini kanıtla. |
| [TokenValidation / bozukToken401Doner](AuthControllerTest/TokenValidation_bozukToken401Doner.prompt.md) | JWT biçiminde olmayan bir token'ın reddedildiğini kanıtla. |
| [TokenValidation / imzasiDegistirilmisToken401Doner](AuthControllerTest/TokenValidation_imzasiDegistirilmisToken401Doner.prompt.md) | İmzası değiştirilmiş, geri kalanı geçerli bir token'ın reddedildiğini kanıtla. |

## TokenServiceTest (1)

JWT içeriği

| Prompt | Doğruladığı davranış |
|---|---|
| [tokenKullaniciAdiRolVeSureIcerir](TokenServiceTest/tokenKullaniciAdiRolVeSureIcerir.prompt.md) | `TokenService.createToken` metodunun ürettiği JWT'nin doğru kullanıcı, rol, yayıncı ve süre içerdiğini kanıtla. |

## UserControllerTest (3)

`GET /api/users/me`

| Prompt | Doğruladığı davranış |
|---|---|
| [userKendiBilgileriniGorur](UserControllerTest/userKendiBilgileriniGorur.prompt.md) | USER rolündeki kullanıcının kendi bilgilerini görebildiğini kanıtla. |
| [adminKendiBilgileriniGorur](UserControllerTest/adminKendiBilgileriniGorur.prompt.md) | ADMIN rolündeki kullanıcının aynı uç noktada kendi bilgilerini gördüğünü kanıtla. |
| [tokenYoksa401Doner](UserControllerTest/tokenYoksa401Doner.prompt.md) | Token olmadan kullanıcı bilgisine erişilemediğini kanıtla. |

## AdminControllerTest (9)

`/api/admin/users` uç noktaları

| Prompt | Doğruladığı davranış |
|---|---|
| [ListUsers / adminTumKullanicilariListeler](AdminControllerTest/ListUsers_adminTumKullanicilariListeler.prompt.md) | ADMIN'in tüm kullanıcıları listeleyebildiğini ve şifrelerin sızmadığını kanıtla. |
| [ListUsers / user403Alir](AdminControllerTest/ListUsers_user403Alir.prompt.md) | USER rolünün kullanıcı listesine erişemediğini kanıtla. |
| [ListUsers / tokenYoksa401Doner](AdminControllerTest/ListUsers_tokenYoksa401Doner.prompt.md) | Token olmadan kullanıcı listesine erişilemediğini kanıtla. |
| [ChangeRole / adminKullaniciyiAdminYapabilir](AdminControllerTest/ChangeRole_adminKullaniciyiAdminYapabilir.prompt.md) | ADMIN'in başka bir kullanıcının rolünü değiştirebildiğini ve değişikliğin kaydedildiğini kanıtla. |
| [ChangeRole / terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir](AdminControllerTest/ChangeRole_terfiEdenKullaniciYeniTokenlaAdminUcNoktasinaErisir.prompt.md) | Rolü yükseltilen kullanıcının yeniden giriş yapınca yönetici yetkisi kazandığını uçtan uca kanıtla. |
| [ChangeRole / olmayanKullanici404Doner](AdminControllerTest/ChangeRole_olmayanKullanici404Doner.prompt.md) | Var olmayan bir kullanıcının rolünü değiştirme isteğinin 404 aldığını kanıtla. |
| [ChangeRole / rolBosIse400Doner](AdminControllerTest/ChangeRole_rolBosIse400Doner.prompt.md) | `role` alanı olmayan isteğin reddedildiğini kanıtla. |
| [ChangeRole / userBaskasininRolunuDegistiremez](AdminControllerTest/ChangeRole_userBaskasininRolunuDegistiremez.prompt.md) | USER rolünün yetki yükseltme yapamadığını ve veritabanının değişmediğini kanıtla. |
| [ChangeRole / tokenYoksa401Doner](AdminControllerTest/ChangeRole_tokenYoksa401Doner.prompt.md) | Token olmadan rol değiştirilemediğini kanıtla. |

## StudentControllerTest (21)

`/api/students` CRUD uç noktaları

| Prompt | Doğruladığı davranış |
|---|---|
| [ListStudents / userListeyiGorur](StudentControllerTest/ListStudents_userListeyiGorur.prompt.md) | USER rolünün öğrenci listesini okuyabildiğini kanıtla. |
| [ListStudents / adminListeyiGorur](StudentControllerTest/ListStudents_adminListeyiGorur.prompt.md) | ADMIN rolünün de öğrenci listesini okuyabildiğini kanıtla. |
| [ListStudents / tokenYoksa401Doner](StudentControllerTest/ListStudents_tokenYoksa401Doner.prompt.md) | Token olmadan öğrenci listesinin okunamadığını kanıtla. |
| [GetStudent / userTekOgrenciyiGorur](StudentControllerTest/GetStudent_userTekOgrenciyiGorur.prompt.md) | USER rolünün tek bir öğrenciyi kimliğiyle okuyabildiğini kanıtla. |
| [GetStudent / olmayanOgrenci404Doner](StudentControllerTest/GetStudent_olmayanOgrenci404Doner.prompt.md) | Var olmayan öğrenci için 404 ve anlaşılır hata ayrıntısı döndüğünü kanıtla. |
| [GetStudent / tokenYoksa401Doner](StudentControllerTest/GetStudent_tokenYoksa401Doner.prompt.md) | Token olmadan öğrenci ayrıntısının okunamadığını kanıtla. |
| [CreateStudent / adminOgrenciEkler](StudentControllerTest/CreateStudent_adminOgrenciEkler.prompt.md) | ADMIN'in öğrenci ekleyebildiğini, `Location` başlığının döndüğünü ve kaydın oluştuğunu kanıtla. |
| [CreateStudent / user403Alir](StudentControllerTest/CreateStudent_user403Alir.prompt.md) | USER rolünün öğrenci ekleyemediğini ve kaydın oluşmadığını kanıtla. |
| [CreateStudent / tokenYoksa401Doner](StudentControllerTest/CreateStudent_tokenYoksa401Doner.prompt.md) | Token olmadan öğrenci eklenemediğini kanıtla. |
| [CreateStudent / gecersizVeri400Doner](StudentControllerTest/CreateStudent_gecersizVeri400Doner.prompt.md) | Birden fazla geçersiz alanın tek yanıtta, alan bazında bildirildiğini kanıtla. |
| [CreateStudent / ayniOgrenciNumarasi409Doner](StudentControllerTest/CreateStudent_ayniOgrenciNumarasi409Doner.prompt.md) | Kayıtlı bir öğrenci numarasıyla ikinci kaydın reddedildiğini kanıtla. |
| [UpdateStudent / adminOgrenciGunceller](StudentControllerTest/UpdateStudent_adminOgrenciGunceller.prompt.md) | ADMIN'in öğrenciyi, numarasını koruyarak güncelleyebildiğini kanıtla. |
| [UpdateStudent / user403Alir](StudentControllerTest/UpdateStudent_user403Alir.prompt.md) | USER rolünün öğrenci güncelleyemediğini ve kaydın değişmediğini kanıtla. |
| [UpdateStudent / tokenYoksa401Doner](StudentControllerTest/UpdateStudent_tokenYoksa401Doner.prompt.md) | Token olmadan öğrenci güncellenemediğini kanıtla. |
| [UpdateStudent / olmayanOgrenci404Doner](StudentControllerTest/UpdateStudent_olmayanOgrenci404Doner.prompt.md) | Var olmayan öğrenciyi güncelleme isteğinin 404 aldığını kanıtla. |
| [UpdateStudent / baskaOgrencininNumarasi409Doner](StudentControllerTest/UpdateStudent_baskaOgrencininNumarasi409Doner.prompt.md) | Bir öğrenciye başka bir öğrencinin numarasının verilemediğini kanıtla. |
| [UpdateStudent / gecersizVeri400Doner](StudentControllerTest/UpdateStudent_gecersizVeri400Doner.prompt.md) | Güncellemede de alan doğrulamasının çalıştığını kanıtla. |
| [DeleteStudent / adminOgrenciSiler](StudentControllerTest/DeleteStudent_adminOgrenciSiler.prompt.md) | ADMIN'in öğrenciyi silebildiğini ve kaydın gerçekten kalktığını kanıtla. |
| [DeleteStudent / user403Alir](StudentControllerTest/DeleteStudent_user403Alir.prompt.md) | USER rolünün öğrenci silemediğini ve kaydın durduğunu kanıtla. |
| [DeleteStudent / tokenYoksa401Doner](StudentControllerTest/DeleteStudent_tokenYoksa401Doner.prompt.md) | Token olmadan öğrenci silinemediğini kanıtla. |
| [DeleteStudent / olmayanOgrenci404Doner](StudentControllerTest/DeleteStudent_olmayanOgrenci404Doner.prompt.md) | Var olmayan öğrenciyi silme isteğinin 404 aldığını kanıtla. |
