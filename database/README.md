# Dokumentasi Database (Firebase Firestore)

Aplikasi **E-Jimpitan** menggunakan **Firebase Cloud Firestore** (NoSQL) sebagai penyimpanan data *real-time*, bukan database relasional SQL.

## Struktur Koleksi & Dokumen

### 1. Koleksi `kas_rt`
Menyimpan ringkasan data kas jimpitan RT.

- **Document ID:** `total`
  - **Fields:**
    - `jumlah` (`number` / integer): Total saldo kas jimpitan RT dalam satuan Rupiah (default awal: `0`).

Contoh dokumen dalam JSON dapat dilihat pada [firestore-schema.json](./firestore-schema.json).

> **Catatan:** Apabila nantinya ditambahkan screenshot struktur/isi koleksi dari Firebase Console atau file ekspor SQL tambahan, silakan simpan di folder `database/` ini.
