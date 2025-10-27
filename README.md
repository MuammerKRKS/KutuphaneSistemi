# Kütüphane Yönetim Sistemi

Bu proje, Java tabanlı bir kütüphane yönetim sisteminin veritabanı katmanını içerir. Proje, Maven kullanılarak oluşturulmuş olup, veritabanı işlemleri için JPA (Java Persistence API) ve Hibernate ORM aracı kullanılmıştır. Veritabanı olarak PostgreSQL tercih edilmiştir.

Proje, temel varlıkların (Kitap, Yazar, Kategori, Yayınevi) ve bu varlıklar arasındaki ilişkilerin (One-to-Many, Many-to-Many) modellenmesini ve veritabanı şemasının Hibernate tarafından otomatik olarak oluşturulmasını kapsar.

---

### Kullanılan Teknolojiler
*   **Java 17**
*   **Maven** (Proje yönetimi ve bağımlılıklar için)
*   **JPA (Java Persistence API)** (Veri kalıcılığı standardı)
*   **Hibernate 5.6** (JPA implementasyonu)
*   **PostgreSQL** (İlişkisel veritabanı)

---

### Proje Varlıkları ve İlişkileri
- **Kitap (Book):** Kitap adı, yayın yılı, stok gibi bilgileri tutar.
- **Yazar (Author):** Yazarların bilgilerini tutar. (Bir yazarın birden çok kitabı olabilir - `OneToMany`)
- **Yayınevi (Publisher):** Yayınevlerinin bilgilerini tutar. (Bir yayınevinin birden çok kitabı olabilir - `OneToMany`)
- **Kategori (Category):** Kitap kategorilerini tutar. (Bir kitap birden çok kategoride, bir kategori birden çok kitapta olabilir - `ManyToMany`)
- **Kitap Ödünç Alma (BookBorrowing):** Ödünç alma işlemlerini takip eder. (Bir kitap birden çok kez ödünç alınabilir - `OneToMany`)

---

### Veritabanı Şeması ve Tablo Görüntüleri

Proje çalıştığında Hibernate tarafından PostgreSQL veritabanında otomatik olarak oluşturulan tablolar aşağıdadır.

#### 1. authors Tablosu
![authors Tablosu](images/authors_table.png)

#### 2. publishers Tablosu
![publishers Tablosu](images/publishers_table.png)

#### 3. categories Tablosu
![categories Tablosu](images/categories_table.png)

#### 4. books Tablosu
![books Tablosu](images/books_table.png)

#### 5. book_borrowings Tablosu
![borrowings Tablosu](images/borrowings_table.png)

#### 6. book2category Tablosu (İlişki Tablosu)
Bu tablo, Kitap ve Kategori arasındaki `ManyToMany` ilişkiyi sağlamak için oluşturulmuştur.
![book2category Tablosu](images/book2category_table.png)

---

### Projeyi Çalıştırma

1.  Projeyi klonlayın: `git clone [proje-linki]`
2.  Bilgisayarınızda PostgreSQL'in kurulu ve çalışır durumda olduğundan emin olun.
3.  pgAdmin veya benzeri bir araçla `kutuphane_db` adında boş bir veritabanı oluşturun.
4.  `src/main/resources/META-INF/persistence.xml` dosyasındaki veritabanı şifresini kendi şifrenizle güncelleyin.
5.  Proje ana dizininde bir terminal açın ve aşağıdaki komutu çalıştırın:
    ```bash
    mvn exec:java
    ```

---

### Hazırlayan
[Muammer Karakuş]