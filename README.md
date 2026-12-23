# E-Jimpitan

Aplikasi mobile Android berbasis **Kotlin & Jetpack Compose** untuk pencatatan dan pemantauan kas jimpitan RT secara *real-time* menggunakan **Firebase Cloud Firestore**.

## Struktur Repository

```text
E-Jimpitan/
├── mobile/          # Source code aplikasi mobile Android (Kotlin / Jetpack Compose)
├── database/        # Dokumentasi & skema struktur database (Firebase Firestore)
├── screenshots/     # Bukti visual hasil implementasi aplikasi mobile
├── .gitignore
└── README.md
```

## Teknologi & Dependensi Utama

- **Bahasa & UI:** Kotlin, Jetpack Compose, Material 3 (`androidx.compose.material3`)
- **Build System:** Gradle (Kotlin DSL) dengan Version Catalog (`mobile/gradle/libs.versions.toml`)
- **Database:** Firebase Cloud Firestore (`com.google.firebase:firebase-firestore`)
- **QR Scanner:** `com.github.yuriy-budiyev:code-scanner:2.3.2`
- **SDK:** `minSdk 32`, `compileSdk 37`, `targetSdk 37`, Java 11

## Fitur Saat Ini

- **Beranda (`LayarBeranda`):** Menampilkan total kas jimpitan RT dalam format Rupiah secara *real-time* dari Firestore (`kas_rt/total`).
- **Pindai QR (`LayarPindai`):** Halaman pemindaian QR (saat ini dilengkapi tombol simulasi tambah kas Rp 2.000 ke Firestore).
- **Riwayat (`LayarRiwayat`):** Halaman daftar riwayat kas.

## Cara Menjalankan Proyek

1. Buka Android Studio, pilih **Open**, lalu arahkan ke folder `mobile/`.
2. Pastikan file `mobile/app/google-services.json` sudah terkonfigurasi sesuai proyek Firebase Anda.
3. Lakukan **Gradle Sync** hingga seluruh dependensi terunduh.
4. Jalankan aplikasi pada emulator atau perangkat Android (minimal Android 12L / API 32).
