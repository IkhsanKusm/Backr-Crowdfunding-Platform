# Backr - Platform Crowdfunding & Keanggotaan

**Backr** adalah sebuah backend API untuk platform yang memungkinkan para kreator digital untuk menerima dukungan finansial dari audiens mereka melalui donasi, langganan bulanan, dan proyek crowdfunding.

---

## 🚀 Fitur Utama

-   **Autentikasi & Otorisasi**: Sistem registrasi dan login yang aman menggunakan JWT (JSON Web Tokens).
-   **Manajemen Profil Kreator**: Kreator dapat membuat dan memperbarui halaman profil publik mereka.
-   **Upload Gambar**: Pengguna dapat mengunggah foto profil menggunakan layanan cloud dari Cloudinary.
-   **Tier Keanggotaan**: Kreator dapat membuat beberapa level langganan berbayar dengan harga dan deskripsi yang berbeda.
-   **Integrasi Payment Gateway**: Alur transaksi yang terhubung dengan Midtrans untuk memproses pembayaran.
-   **Konfirmasi Pembayaran Otomatis**: Sistem menggunakan webhook untuk menerima notifikasi status pembayaran dari Midtrans.

---

## 🛠️ Teknologi yang Digunakan

-   **Bahasa**: Java 21
-   **Framework**: Spring Boot 3
-   **Database**: MySQL
-   **Keamanan**: Spring Security (JWT)
-   **Akses Data**: Spring Data JPA / Hibernate
-   **Manajemen File**: Cloudinary
-   **Pembayaran**: Midtrans
-   **Build Tool**: Maven
-   **Testing**: JUnit 5 & Mockito

---

## API Endpoints

Berikut adalah ringkasan dari endpoint utama yang tersedia:

| Metode | Endpoint                               | Deskripsi                               | Keamanan         |
| :----- | :------------------------------------- | :-------------------------------------- | :--------------- |
| `POST` | `/api/auth/register`                   | Mendaftarkan pengguna baru              | Publik           |
| `POST` | `/api/auth/login`                      | Login dan mendapatkan token JWT         | Publik           |
| `GET`  | `/api/profiles/{url}`                  | Melihat profil publik kreator           | Publik           |
| `PUT`  | `/api/profiles/me`                     | Memperbarui profil (kreator)            | JWT Diperlukan   |
| `POST` | `/api/profiles/me/picture`             | Mengunggah foto profil (kreator)        | JWT Diperlukan   |
| `POST` | `/api/tiers`                           | Membuat tier keanggotaan baru (kreator) | JWT Diperlukan   |
| `GET`  | `/api/tiers/creator/{url}`             | Melihat semua tier milik kreator        | Publik           |
| `POST` | `/api/payments/support/subscribe`      | Memulai transaksi langganan             | JWT Diperlukan   |
| `POST` | `/api/payments/notification`           | Menerima notifikasi dari Midtrans       | Midtrans (Publik)|

---

## ⚙️ Cara Menjalankan Proyek

1.  **Clone repositori ini**:
    ```bash
    git clone [URL_REPO_ANDA]
    ```
2.  **Konfigurasi Database & Kunci API**:
    - Buka `src/main/resources/application.properties`.
    - Atur `spring.datasource.url`, `username`, dan `password` sesuai dengan konfigurasi MySQL Anda.
    - Atur `cloudinary.*` dan `midtrans.server.key` dengan kredensial Anda.
3.  **Jalankan aplikasi**:
    ```bash
    mvn spring-boot:run
    ```

Aplikasi akan berjalan di `http://localhost:8080`.
