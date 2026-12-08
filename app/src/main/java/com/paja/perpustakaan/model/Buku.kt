
package com.paja.perpustakaan.model

import com.google.gson.annotations.SerializedName

data class Buku(
    val id: Int,
    @SerializedName("kode_buku") val kodeBuku: String,
    val judul: String,
    val pengarang: String,
    @SerializedName("tahun_terbit") val tahunTerbit: String,
    val stok: Int,
    @SerializedName("nama_anggota") val namaAnggota: String = "Belum pernah dipinjam"
)

data class BukuRequest(
    @SerializedName("kode_buku") val kodeBuku: String,
    val judul: String,
    val pengarang: String,
    @SerializedName("tahun_terbit") val tahunTerbit: String,
    val stok: Int
)
