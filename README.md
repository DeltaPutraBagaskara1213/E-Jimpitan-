# E-Jimpitan

## Identitas Mahasiswa

- **Nama:** Delta Putra Bagaskara
- **NIM:** 2305101001
- **Kelas:** 7B
- **Program Studi:** Teknik Informatika
- **Mata Kuliah:** Pemrograman Mobile
- **Tahun Akademik:** 2026/2027

## Deskripsi Proyek

**E-Jimpitan** adalah aplikasi mobile Android berbasis Kotlin dan Jetpack Compose untuk membantu pencatatan serta pemantauan kas jimpitan warga di tingkat RT secara digital dan *real-time*.

- **Permasalahan yang Diselesaikan:** Pencatatan iuran jimpitan warga secara manual di buku kas rawan hilang, sulit direkap dengan cepat, dan tidak dapat dipantau secara langsung (*real-time*) oleh pengurus maupun warga.
- **Tujuan Pengembangan:** Menyediakan aplikasi mobile yang praktis untuk mencatat pemasukan jimpitan (termasuk dukungan pemindaian QR) dan menampilkan total saldo kas RT secara *real-time* menggunakan layanan cloud database.

## Fitur Aplikasi

1. **Pemantauan Total Kas Real-Time (`LayarBeranda`):** Menampilkan total saldo kas jimpitan RT dalam format mata uang Rupiah (`Rp`) yang tersinkronisasi secara langsung dari Firebase Cloud Firestore.
2. **Pemindaian QR & Simulasi Jimpitan (`LayarPindai`):** Halaman pemindaian QR (terintegrasi library `code-scanner`) serta fitur simulasi penambahan kas sebesar Rp 2.000 langsung ke database Firestore.
3. **Riwayat Transaksi Kas (`LayarRiwayat`):** Halaman khusus yang disiapkan untuk menampilkan daftar riwayat pemasukan kas jimpitan.
4. **Navigasi Bottom Bar Material 3:** Memudahkan pengguna berpindah antar-menu utama (*Beranda*, *Pindai QR*, dan *Riwayat*) dengan antarmuka modern.

## Teknologi yang Digunakan

### Mobile
- **Bahasa Pemrograman:** Kotlin (`2.2.10`)
- **Framework:** Jetpack Compose & Material 3 (`composeBom 2025.12.00`)
- **Tools:** Android Studio, Gradle (Kotlin DSL), Android SDK (`minSdk 32`, `compileSdk 37`, `targetSdk 37`), Java 11
- **Library Tambahan:** `com.github.yuriy-budiyev:code-scanner:2.3.2`

### Backend
- **Layanan Backend:** Firebase (Backend-as-a-Service / BaaS) — aplikasi tidak menggunakan server backend terpisah, melainkan terhubung langsung ke layanan Firebase melalui Android SDK dan konfigurasi `google-services.json`.

### Database
- **DBMS:** Firebase Cloud Firestore (NoSQL Cloud Database)
- **Koleksi Utama:** `kas_rt` (dokumen `total` dengan field `jumlah`)

## Arsitektur Aplikasi

Aplikasi **E-Jimpitan** menggunakan arsitektur **Client-to-BaaS (Mobile -> Firebase Cloud Firestore)**:

1. **Aplikasi Mobile (Jetpack Compose):** Bertindak sebagai antarmuka pengguna (*presentation layer*) yang mengelola navigasi, tampilan saldo, dan aksi input/simulasi jimpitan.
2. **Firebase Firestore SDK:** Menghubungkan aplikasi Android dengan server Firebase secara aman menggunakan konfigurasi `mobile/app/google-services.json`.
3. **Firebase Cloud Firestore (Database):** Menyimpan data kas pada koleksi `kas_rt` dokumen `total`. Perubahan data dikirim secara *real-time* ke aplikasi melalui `addSnapshotListener` sehingga tampilan saldo di `LayarBeranda` otomatis terbarui tanpa perlu muat ulang manual.

## Struktur Repository

```text
E-Jimpitan/
├── apk/
│   └── E-Jimpitan-debug.apk      # File APK siap pasang (debug build)
├── database/
│   ├── README.md                 # Dokumentasi struktur koleksi Firebase Firestore
│   └── firestore-schema.json     # Contoh skema JSON koleksi kas_rt
├── mobile/
│   ├── app/                      # Source code aplikasi Android (MainActivity.kt, res/, google-services.json)
│   ├── gradle/                   # Gradle wrapper & libs.versions.toml (Version Catalog)
│   ├── build.gradle.kts          # Konfigurasi Gradle level proyek
│   ├── settings.gradle.kts       # Konfigurasi modul & repositori dependensi
│   └── gradlew / gradlew.bat     # Gradle wrapper script
├── screenshots/
│   └── README.md                 # Lokasi penyimpanan bukti visual/screenshot aplikasi
├── .gitignore                    # Daftar file/folder yang diabaikan Git
└── README.md                     # Dokumentasi utama proyek
```

## Persyaratan Menjalankan Aplikasi

- **Android Studio** (versi terbaru yang mendukung AGP `9.4.1` dan Kotlin `2.2.10`)
- **JDK 11** atau lebih baru
- **Android SDK** (`compileSdk 37`, `minSdk 32` / Android 12L ke atas)
- **Perangkat Android / Emulator** dengan API Level minimal 32
- **Koneksi Internet** untuk mengunduh dependensi Gradle serta terhubung ke Firebase Cloud Firestore

## Cara Menjalankan Aplikasi

1. Clone repository ini:
   ```bash
   git clone https://github.com/DeltaPutraBagaskara1213/E-Jimpitan-.git
   ```
2. Buka **Android Studio**, pilih **Open**, lalu arahkan ke folder `mobile/`.
3. Tunggu proses **Gradle Sync** selesai hingga seluruh dependensi terunduh.
4. Hubungkan perangkat Android (dengan USB Debugging aktif) atau jalankan Android Emulator.
5. Klik tombol **Run** (`Shift + F10`) untuk membangun dan menjalankan aplikasi.

## Konfigurasi Database

Karena aplikasi menggunakan **Firebase Cloud Firestore** (bukan SQL lokal), langkah konfigurasinya adalah sebagai berikut:

1. Buat proyek baru di [Firebase Console](https://console.firebase.google.com/) dan daftarkan aplikasi Android dengan package name `com.delta_putra.e_jimpitan`.
2. Aktifkan layanan **Cloud Firestore** pada proyek Firebase tersebut.
3. Unduh file `google-services.json` dari Firebase Console dan letakkan di `mobile/app/google-services.json` (file konfigurasi proyek saat ini sudah disertakan untuk kebutuhan pengujian).
4. Struktur koleksi yang digunakan (`kas_rt/total` dengan field `jumlah`) akan dibuat otomatis saat aplikasi pertama kali dijalankan, dan detail skemanya dapat dilihat pada [database/README.md](database/README.md) serta [database/firestore-schema.json](database/firestore-schema.json).

## Screenshot Hasil Implementasi

Bukti visual (screenshot) tampilan aplikasi disimpan pada folder [`screenshots/`](screenshots/).

## File APK

File APK hasil build tersedia di dalam repository pada:
- [`apk/E-Jimpitan-debug.apk`](apk/E-Jimpitan-debug.apk)

## Referensi

- [Dokumentasi Resmi Jetpack Compose](https://developer.android.com/compose)
- [Dokumentasi Material Design 3 untuk Android](https://developer.android.com/develop/ui/compose/designsystems/material3)
- [Dokumentasi Firebase Cloud Firestore untuk Android](https://firebase.google.com/docs/firestore/quickstart)
- [Library Code Scanner Android (yuriy-budiyev/code-scanner)](https://github.com/yuriy-budiyev/code-scanner)
