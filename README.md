# Kitap Yonetim API
## Proje Hakkinda

Bu proje, Java ve Spring Boot kullanarak REST API geliştirmeyi öğrenmek amacıyla oluşturulmuştur.

Uygulama, HTTP GET ve POST istekleri aracılığıyla kitap bilgilerinin eklenmesini ve listelenmesini sağlar. Projede Controller ve Service katmanları birbirinden ayrılarak katmanlı mimarinin temel prensipleri uygulanmaktadır.

Kitap bilgileri şu anda ArrayList kullanılarak uygulama belleğinde tutulmaktadır. Bu nedenle uygulama yeniden başlatıldığında kaydedilen veriler silinir. İlerleyen aşamalarda PostgreSQL ve Spring Data JPA kullanılarak kalıcı veri saklama özelliği eklenecektir.

## Kullanılan Teknolojiler

- Java 25
- Spring Boot 4.2.0
- Spring Web
- Maven
- REST API
- Postman
- ArrayList (Bellek İçi Veri Saklama)

## API Endpoint'leri

| HTTP Metodu | Endpoint | Açıklama |
|---|---|---|
| GET | /kitaplar | Karşılama mesajı döndürür |
| GET | /kitap | Örnek bir kitap döndürür |
| GET | /kitap-listesi | Bellekte kayıtlı kitapları listeler |
| POST | /kitaplar | Yeni bir kitap ekler |

## Örnek POST İsteği

**Endpoint:** `POST http://localhost:8080/kitaplar`

**Content-Type:** `application/json`

### Request Body
### Response

**HTTP Status:** `200 OK`

```json
{
  "ad": "Suç ve Ceza",
  "yazar": "Fyodor Dostoyevski",
  "fiyat": 250.0
}
```



```json
{
  "ad": "Suç ve Ceza",
  "yazar": "Fyodor Dostoyevski",
  "fiyat": 250.0
}
```

## Kurulum ve Çalıştırma

### Gereksinimler

- Java 25
- Maven veya Maven Wrapper
- IntelliJ IDEA (isteğe bağlı)
- Postman (API testleri için)

### Uygulamayı Başlatma

Projeyi bilgisayarınıza klonlayın:

```bash
git clone https://github.com/Merve1277/kitap-api.git
```

Proje klasörüne girin:

```bash
cd kitap-api
```

Mac veya Linux üzerinde uygulamayı başlatın:

```bash
./mvnw spring-boot:run
```

Uygulama varsayılan olarak `http://localhost:8080` adresinde çalışır.