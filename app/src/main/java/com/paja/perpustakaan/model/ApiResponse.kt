package com.paja.perpustakaan.model

data class ApiResponse<T>(
    val status: Boolean,
    val message: String,
    val data: T?
)

data class BukuListData(
    val data: List<Buku> = emptyList()
)
