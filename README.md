# Aplikasi Android Perpustakaan — Kelompok PAJA

## Identitas
- Nama tema: Perpustakaan
- Kelompok: PAJA
- Package / namespace / applicationId: `com.paja.perpustakaan`

## Endpoint Android
- Endpoint utama: `api/buku.php`
- Operasi: GET list, GET detail, GET search, POST, PUT, DELETE.

## Mapping field
| Peran | Field |
|---|---|
| Field utama | `judul` |
| Field unik | `kode_buku` |
| Field FK | Tidak ada pada tabel `buku`; relasi FK backend terdapat pada tabel `peminjaman` (`anggota_id` dan `buku_id`). |

## BASE_URL
Default untuk emulator Android Studio:
`http://10.0.2.2/uts_perpustakaan/api/`

Jika menggunakan HP fisik, ubah BASE_URL pada `ApiClient.kt` menjadi IP LAN laptop, pastikan HP dan laptop berada pada jaringan yang sama, serta firewall mengizinkan akses web server.

## Cara menjalankan
1. Jalankan Laragon dan pastikan Apache serta MySQL aktif.
2. Pastikan folder backend berada di `C:\laragon\www\uts_perpustakaan`.
3. Pastikan endpoint dapat dibuka melalui browser: `http://localhost/uts_perpustakaan/api/buku.php`.
4. Buka folder project ini melalui Android Studio.
5. Gunakan JDK 17 dan lakukan Gradle Sync.
6. Jalankan emulator, lalu Run aplikasi.
7. Periksa Logcat dengan filter `OkHttp` untuk melihat request dan response API.

## Struktur fitur
- RecyclerView untuk daftar buku.
- Search dan Reset.
- Klik item untuk melihat detail berdasarkan ID.
- Form terpisah untuk tambah dan edit.
- Dialog konfirmasi sebelum hapus.
- Refresh daftar setelah tambah, edit, dan hapus.
- Pesan error HTTP ditampilkan bersama kode dan message dari errorBody.

## Screenshot wajib
Simpan bukti UAS di folder `screenshots/` pada root repository Android:
1. `01-koneksi.png`
2. `02-list.png`
3. `03-search-atau-detail.png`
4. `04-form-tambah.png`
5. `05-post-201.png`
6. `06-put-200.png`
7. `07-delete-200.png`
8. `08-gagal.png`

Penjelasan kasus gagal: POST dengan `kode_buku` yang sudah digunakan ditolak server dengan HTTP 409 karena `kode_buku` memiliki aturan UNIQUE sehingga tidak boleh duplikat.

## Catatan
Project ini disusun mengikuti struktur dan ketentuan tugas. BASE_URL dan bentuk JSON perlu dicocokkan dengan backend lokal saat pertama kali dijalankan.
