# ERP & Business Process Simulation (Java & MySQL)

Bu proje, kurumsal kaynak planlama (ERP) sistemlerinin temel işleyişini ve veri yönetim süreçlerini anlamak amacıyla geliştirilmiş bir simülasyon uygulamasıdır. Özellikle işletmelerin en kritik döngülerinden olan **Order-to-Cash** (Siparişten Nakde) sürecine odaklanmaktadır.

## Projenin Amacı
Bu çalışma, akademik düzeyde öğrenilen kurumsal süreç bilgilerini (Procure-to-Pay, Order-to-Cash vb.) pratik bir yazılım mimarisine dönüştürmeyi hedefler. Sistem, bir ürünün satış aşamasından stok güncellenmesine kadar olan süreci veritabanı entegrasyonu ile yönetir.

##  Teknik Özellikler
* **Dil:** Java (OOP Prensipleri ile geliştirildi)
* **Veritabanı:** MySQL (İlişkisel Veritabanı Yönetimi)
* **Bağlantı Katmanı:** JDBC (Java Database Connectivity)
* **Mimari:** Modüler sınıf yapısı ve güvenli SQL sorguları (PreparedStatement)

##  Proje İçeriği
* `/src`: İş mantığını (Business Logic) ve veritabanı bağlantılarını içeren Java kodları.
* `/sql`: Veritabanı şemasını ve başlangıç verilerini içeren `setup.sql` dosyası.

##  Kurulum ve Çalıştırma
1. `sql/setup.sql` dosyasındaki sorguları MySQL Workbench üzerinde çalıştırarak veritabanı altyapısını kurun.
2. MySQL Connector/J kütüphanesini projenin build path'ine ekleyin.
3. `DatabaseManager.java` içerisindeki veritabanı kullanıcı adı ve şifre bilgilerini kendi yerel ayarlarınıza göre güncelleyin.
4. `Main.java` dosyasını çalıştırarak simülasyonu başlatın.
