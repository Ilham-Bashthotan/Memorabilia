<p align="center">
  <img src="screenshots/logo.png" alt="Memorabilia Logo" width="120"/>
</p>

<h1 align="center">Memorabilia</h1>

<p align="center">
  Aplikasi inventaris pribadi berbasis Android untuk mencatat dan mengelola barang-barang milikmu.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android" alt="Platform"/>
  <img src="https://img.shields.io/badge/Language-Kotlin-purple?style=flat-square&logo=kotlin" alt="Language"/>
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-blue?style=flat-square" alt="UI"/>
  <img src="https://img.shields.io/badge/Backend-Firebase-orange?style=flat-square&logo=firebase" alt="Backend"/>
  <img src="https://img.shields.io/badge/Image%20Storage-Cloudinary-blueviolet?style=flat-square&logo=cloudinary" alt="Image Storage"/>
  <img src="https://img.shields.io/badge/Min%20SDK-29-brightgreen?style=flat-square" alt="Min SDK"/>
</p>

---

## Daftar Isi

- [Deskripsi Aplikasi](#deskripsi-aplikasi)
- [Fitur Utama](#fitur-utama)
- [Teknologi yang Digunakan](#teknologi-yang-digunakan)
- [Screenshot Aplikasi](#screenshot-aplikasi)
- [Cara Menjalankan Aplikasi](#cara-menjalankan-aplikasi)
- [Download APK](#download-apk)

---

## Deskripsi Aplikasi

**Memorabilia** adalah aplikasi inventaris pribadi yang dirancang untuk membantu pengguna mencatat, mengelola, dan melacak barang-barang milik mereka secara digital. Dengan aplikasi ini, pengguna dapat mendokumentasikan setiap barang yang dimiliki lengkap dengan informasi detail seperti nama, kategori, harga beli, tanggal pembelian, lokasi penyimpanan, kondisi, garansi, dan foto barang.

### Tujuan Pembuatan

Aplikasi ini dibuat dengan tujuan:

1. **Mempermudah pengelolaan inventaris pribadi:** Tidak perlu lagi mencatat barang secara manual di kertas atau spreadsheet.
2. **Mengetahui total nilai aset:** Dashboard menyajikan ringkasan total barang dan total nilai seluruh barang yang dimiliki.
3. **Kategorisasi barang:** Barang dikelompokkan ke dalam 9 kategori (Elektronik, Pakaian, Furniture, Kendaraan, Buku, Koleksi, Olahraga, Aksesoris, dan Lainnya) untuk memudahkan pencarian.
4. **Dokumentasi visual:** Setiap barang dapat dilampiri foto untuk referensi visual.
5. **Akses multi-perangkat:** Data tersimpan di cloud (Firebase) sehingga dapat diakses dari perangkat manapun.

---

## Fitur Utama

| No  | Fitur | Deskripsi |
| - | - | - |
| 1 | **Autentikasi Pengguna** | Login dan registrasi menggunakan email & password melalui Firebase Authentication |
| 2 | **Dashboard (Beranda)** | Menampilkan ringkasan total barang, total nilai aset, distribusi kategori dalam bentuk pie chart, dan daftar barang terbaru |
| 3 | **CRUD Inventaris** | Menambah, melihat, mengedit, dan menghapus data barang inventaris |
| 4 | **Upload Foto Barang** | Mengunggah foto barang ke Cloudinary sebagai dokumentasi visual |
| 5 | **Pencarian & Filter** | Mencari barang berdasarkan nama dan memfilter berdasarkan kategori |
| 6 | **Profil Pengguna** | Melihat dan mengedit informasi profil (nama, foto profil) |
| 7 | **Mode Gelap (Dark Mode)** | Mengubah tampilan aplikasi ke mode gelap, pengaturan tersimpan secara persisten |
| 8 | **Statistik Kategori** | Visualisasi distribusi barang per kategori menggunakan pie chart |
| 9 | **Data Tersinkronisasi** | Semua data tersimpan di Cloud Firestore dan dapat diakses dari perangkat lain |

---

## Teknologi yang Digunakan

| Komponen | Teknologi |
| - | - |
| **Bahasa Pemrograman** | Kotlin |
| **UI Framework** | Jetpack Compose + Material 3 |
| **Arsitektur** | MVVM (Model-View-ViewModel) + Repository Pattern |
| **Navigasi** | Navigation Compose |
| **Dependency Injection** | Koin |
| **Autentikasi** | Firebase Authentication |
| **Database** | Cloud Firestore |
| **Penyimpanan Gambar** | Cloudinary |
| **Image Loading** | Coil Compose |
| **Preferensi Lokal** | DataStore Preferences |
| **Asynchronous** | Kotlin Coroutines |

---

## Screenshot Aplikasi

### Autentikasi

| Splash Screen | Login | Register |
| :-: | :-: | :-: |
| <img src="screenshots/splash.png" width="250"> | <img src="screenshots/login.png" width="250"> | <img src="screenshots/register.png" width="250"> |

### Halaman Utama

| Beranda (Dashboard) | Inventori | Detail Barang |
| :-: | :-: | :-: |
| <img src="screenshots/home.png" width="250"> | <img src="screenshots/inventory.png" width="250"> | <img src="screenshots/item_detail.png" width="250"> |

### Kelola Barang

| Tambah Barang | Edit Barang |
| :-: | :-: |
| <img src="screenshots/add_item.png" width="250"> | <img src="screenshots/edit_item.png" width="250"> |

### Profil

| Profil | Edit Profil | Dark Mode |
| :-: | :-: | :-: |
| <img src="screenshots/profile.png" width="250"> | <img src="screenshots/edit_profile.png" width="250"> | <img src="screenshots/dark_mode.png" width="250"> |
---

## Cara Menjalankan Aplikasi

### Prasyarat

- **Android Studio** Panda 1 | 2025.3.1
- **JDK 17** atau lebih baru
- **Android SDK** dengan minimum API level 29
- Akun **Firebase** (untuk konfigurasi backend)
- Akun **Cloudinary** (untuk penyimpanan gambar)

### Langkah-langkah Setup

1. **Clone repository**

   ```bash
   git clone https://github.com/Ilham-Bashthotan/Memorabilia.git
   cd Memorabilia
   ```

2. **Buka project di Android Studio**

   ```
   File → Open → pilih folder Memorabilia
   ```

3. **Konfigurasi Firebase**
   - Buat project baru di [Firebase Console](https://console.firebase.google.com/) atau gunakan konfigurasi yang sudah ada:
     - **Project ID**: `memorabilia-app`
     - **API Key**: `AIzaSyDw28OMr8Zqo74TGZ4kpDD8mkxq1bS-Fxs`
     - **Mobile SDK App ID**: `1:602827514761:android:4702fb13cb74143af0b758`
     - **Project Number**: `602827514761`
   - Aktifkan **Authentication** (Email/Password)
   - Aktifkan **Cloud Firestore**
   - Download file `google-services.json` dan letakkan di folder `app/` atau gunakan file yang sudah disediakan

   **File app/google-services.json**:

   ```json
   {
     "project_info": {
       "project_number": "602827514761",
       "project_id": "memorabilia-app",
       "storage_bucket": "memorabilia-app.firebasestorage.app"
     },
     "client": [
       {
         "client_info": {
           "mobilesdk_app_id": "1:602827514761:android:4702fb13cb74143af0b758",
           "android_client_info": {
             "package_name": "com.ilhamzale.memorabilia"
           }
         },
         "oauth_client": [],
         "api_key": [
           {
             "current_key": "AIzaSyDw28OMr8Zqo74TGZ4kpDD8mkxq1bS-Fxs"
           }
         ],
         "services": {
           "appinvite_service": {
             "other_platform_oauth_client": []
           }
         }
       }
     ],
     "configuration_version": "1"
   }
   ```

4. **Konfigurasi Cloudinary**
   - Buat akun di [Cloudinary](https://cloudinary.com/) atau gunakan konfigurasi yang sudah ada:
     - **Cloud Name**: `dm5leg3la`
     - **API Key**: `786772128932959`
     - **Upload Preset**: `memorabilia_preset`

   Tambahkan konfigurasi berikut di file `local.properties`:

   ```properties
   sdk.dir=/path/to/your/Android/Sdk
   CLOUDINARY_CLOUD_NAME=dm5leg3la
   CLOUDINARY_API_KEY=786772128932959
   CLOUDINARY_UPLOAD_PRESET=memorabilia_preset
   ```

   > **Catatan Keamanan**: API key dan kredensial yang tertera adalah hanyalah untuk keperluan demo dan pembelajaran semata.

5. **Sync & Build**
   - Klik **Sync Now** saat Android Studio meminta sync Gradle
   - Tunggu proses download dependencies selesai

6. **Jalankan Aplikasi**
   - Hubungkan perangkat Android (min. Android 10) atau gunakan emulator
   - Klik tombol **Run ▶** atau tekan `Shift + F10`

---

## Download APK

Hasil kompilasi aplikasi dalam bentuk APK dapat diunduh melalui link berikut:

> **[Download Memorabilia APK](app/release/app-release.apk)**

Atau dapat ditemukan di folder `app/release/` pada root project ini.

| File | Keterangan |
| - | - |
| `app/release/app-release.apk` | APK release siap install |

### Cara Install APK

1. Transfer file APK ke perangkat Android
2. Buka **Settings → Security → Unknown Sources** (aktifkan)
3. Buka file APK dan ikuti proses instalasi
4. Aplikasi siap digunakan

> **Catatan:** Pastikan perangkat menggunakan **Android 10 (API 29)** atau lebih baru.

---

## Video Penjelasan Aplikasi

Untuk melihat demo dan penjelasan lengkap tentang cara penggunaan aplikasi Memorabilia, Anda dapat menonton video berikut:

> **[Tonton Video Penjelasan](https://drive.google.com/file/d/1-WyX6b1XjBBRo9OcFXR3K81glFR400CA/view?usp=sharing)**

---

<p align="center">
  Dibuat dengan 🔥🔥🔥✍️ oleh <a href="https://github.com/Ilham-Bashthotan">Ilham Bashthotan</a>
</p>
