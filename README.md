# Aplikasi Android Perpustakaan — Kelompok PAJA

## Identitas Kelompok

| No. | Nama Anggota | NIM | Tugas Anggota |
|---|---|---|---|
| 1 | Julio Putrawan | 2511500076 | 

Pengembangan aplikasi Android menggunakan Kotlin, RecyclerView, dan implementasi fitur CRUD buku. |
| 2 | Ade Putra | 2511500078 | Pengembangan REST API menggunakan PHP, meliputi endpoint GET, POST, PUT, dan DELETE. |
| 3 | Afdal | 2511500077 | Perancangan dan pengelolaan database MySQL, termasuk tabel, relasi, serta validasi data.|
| 4 | Panji | 2511500074 |Pengujian aplikasi dan API, pemeriksaan respons HTTP, serta penyusunan dokumentasi proyek. |

## 1. Deskripsi Project
Aplikasi Perpustakaan PAJA merupakan aplikasi Android yang digunakan untuk mengelola data buku perpustakaan. Aplikasi ini terhubung dengan REST API berbasis PHP dan MySQL untuk melakukan pengelolaan data secara langsung melalui perangkat Android.

Fitur utama:
- Menampilkan daftar buku.
- Mencari data buku.
- Melihat detail buku.
- Menambahkan data buku.
- Mengubah data buku.
- Menghapus data buku.

## 2. Teknologi yang Digunakan
- Kotlin
- Android Studio
- PHP
- MySQL
- Retrofit
- Gson
- RecyclerView

## 3. Link Repository
**Repository Android:**  
https://github.com/2511500077/uas_perpustakaan

**Repository API Backend:**  
https://github.com/2511500077/uts_perpustakaan

## 4. Konfigurasi BASE_URL

BASE_URL yang digunakan pada aplikasi Android:

```kotlin
http://10.0.2.2/uts_perpustakaan/api/
```

Alamat `10.0.2.2` digunakan agar emulator Android dapat mengakses server lokal Laragon pada komputer.

Jika aplikasi dijalankan menggunakan HP fisik, alamat tersebut perlu diganti dengan IP lokal komputer yang menjalankan Laragon.

## 5. Mapping Field API

Mapping data buku yang digunakan pada aplikasi:

| Field API | Keterangan |
|---|---|
| id | ID buku |
| kode_buku | Kode unik buku |
| judul | Judul buku |
| pengarang | Nama pengarang |
| tahun_terbit | Tahun terbit buku |
| stok | Jumlah stok buku |

## 6. Endpoint API

Endpoint utama yang digunakan:

| Method | Endpoint | Fungsi |
|---|---|---|
| GET | buku.php | Menampilkan daftar buku |
| GET | buku.php?id={id} | Melihat detail buku |
| POST | buku.php | Menambahkan buku |
| PUT | buku.php?id={id} | Mengubah data buku |
| DELETE | buku.php?id={id} | Menghapus buku |

## 7. Cara Menjalankan Aplikasi

1. Jalankan Laragon pada komputer.
2. Aktifkan Apache dan MySQL.
3. Pastikan database `uts_perpustakaan` sudah tersedia.
4. Letakkan folder backend `uts_perpustakaan` di dalam folder `www` Laragon.
5. Buka project Android melalui Android Studio.
6. Pastikan konfigurasi BASE_URL sudah sesuai.
7. Jalankan aplikasi menggunakan emulator Android.
8. Aplikasi akan mengambil data buku dari API backend.

## 8. Pengujian dan Penanganan Error

Pengujian dilakukan untuk memastikan setiap fitur CRUD berjalan sesuai dengan fungsi masing-masing.

| HTTP Status | Keterangan |
|---|---|
| 200 | Permintaan berhasil, seperti melihat, mengubah, atau menghapus data. |
| 201 | Data buku berhasil ditambahkan. |
| 404 | Data buku yang diminta tidak ditemukan. |
| 409 | Terjadi konflik karena kode buku yang dimasukkan sudah terdaftar di database. |

**Contoh pengujian gagal (409 Conflict):**

Pengujian dilakukan dengan menambahkan buku menggunakan `kode_buku` yang sudah digunakan oleh buku lain. Sistem menolak penyimpanan karena kolom `kode_buku` harus memiliki nilai unik. API kemudian mengembalikan HTTP status `409 Conflict`.

Pengujian ini menunjukkan bahwa sistem dapat mencegah terjadinya data buku dengan kode yang sama.

## 9. Kesimpulan

Aplikasi Perpustakaan PAJA telah diintegrasikan dengan REST API untuk melakukan pengelolaan data buku. Pengujian dilakukan pada fitur menampilkan, mencari, menambahkan, mengubah, dan menghapus data. Penanganan error juga diterapkan untuk memberikan respons ketika data tidak ditemukan atau terjadi duplikasi kode buku.
