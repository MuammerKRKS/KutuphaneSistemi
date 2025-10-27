package com.kutuphane;

import com.kutuphane.entities.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // persistence.xml dosyasındaki 'kutuphane' isimli unit'i kullanarak EntityManagerFactory oluşturuyoruz.
        // Bu fabrika, EntityManager nesneleri üretmek için kullanılır ve genellikle uygulama başına bir tanedir.
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("kutuphane");
        // EntityManager, veritabanı ile asıl işlemleri (kaydetme, silme, bulma vb.) yapan nesnedir.
        EntityManager em = emf.createEntityManager();

        System.out.println("Veritabanı bağlantısı ve entity manager başarıyla oluşturuldu.");

        try {
            // Bir işlem (transaction) başlatıyoruz. Veritabanında değişiklik yapacak tüm işlemler
            // bir transaction içinde olmalıdır.
            em.getTransaction().begin();

            // 1. Yeni Yazar oluştur ve veritabanına kaydet
            Author author = new Author();
            author.setName("George Orwell");
            author.setBirthDate(LocalDate.of(1903, 6, 25));
            author.setCountry("İngiltere");
            em.persist(author); // persist: nesneyi veritabanına kaydedilmek üzere hazırlar.

            // 2. Yeni Yayınevi oluştur ve kaydet
            Publisher publisher = new Publisher();
            publisher.setName("Can Yayınları");
            publisher.setEstablishmentYear(1981);
            publisher.setAddress("İstanbul, Türkiye");
            em.persist(publisher);

            // 3. Yeni Kategoriler oluştur ve kaydet
            Category category1 = new Category();
            category1.setName("Distopya");
            category1.setDescription("İstenmeyen bir toplum modelini anlatan tür.");
            em.persist(category1);

            Category category2 = new Category();
            category2.setName("Roman");
            category2.setDescription("Edebi bir tür.");
            em.persist(category2);

            // 4. Yeni Kitap oluştur ve ilişkileri kur
            Book book = new Book();
            book.setName("1984");
            book.setPublicationYear(1949);
            book.setStock(15);
            // Kitabın yazarını ve yayınevini ayarla (ilişkileri kur)
            book.setAuthor(author);
            book.setPublisher(publisher);
            // Kitabın kategorilerini ayarla (ManyToMany ilişki)
            List<Category> bookCategories = new ArrayList<>();
            bookCategories.add(category1);
            bookCategories.add(category2);
            book.setCategoryList(bookCategories);
            em.persist(book);

            // 5. Yeni bir Kitap Ödünç Alma işlemi oluştur ve kaydet
            BookBorrowing borrowing = new BookBorrowing();
            borrowing.setBorrowerName("Ali Veli");
            borrowing.setBorrowingDate(LocalDate.now()); // Bugünün tarihi
            borrowing.setReturnDate(null); // Henüz iade edilmedi
            // Hangi kitabın ödünç alındığını belirt (ilişkiyi kur)
            borrowing.setBook(book);
            em.persist(borrowing);

            // Tüm işlemler başarılıysa, transaction'ı onayla (commit).
            // Değişiklikler bu noktada veritabanına kalıcı olarak yazılır.
            em.getTransaction().commit();
            System.out.println("Tüm veriler başarıyla veritabanına kaydedildi.");

        } catch (Exception e) {
            // Eğer işlem sırasında herhangi bir hata olursa, transaction'ı geri al (rollback).
            // Bu, işlem içindeki tüm değişikliklerin iptal edilmesini sağlar ve veri tutarlılığını korur.
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Bir hata oluştu, işlem geri alındı: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Her durumda (hata olsa da olmasa da) EntityManager ve Factory'yi kapat.
            // Bu, kaynakların (veritabanı bağlantıları vb.) serbest bırakılması için çok önemlidir.
            em.close();
            emf.close();
            System.out.println("EntityManager ve Factory kapatıldı.");
        }
    }
}