package com.paja.perpustakaan.api

import com.paja.perpustakaan.model.ApiResponse
import com.paja.perpustakaan.model.Buku
import com.paja.perpustakaan.model.BukuListData
import com.paja.perpustakaan.model.BukuRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface PerpustakaanApi {
    @GET("buku.php")
    suspend fun getDaftarBuku(
        @Query("search") search: String? = null
    ): Response<ApiResponse<BukuListData>>

    @GET("buku.php")
    suspend fun getDetailBuku(
        @Query("id") id: Int
    ): Response<ApiResponse<Buku>>

    @POST("buku.php")
    suspend fun tambahBuku(
        @Body request: BukuRequest
    ): Response<ApiResponse<Buku>>

    @PUT("buku.php")
    suspend fun ubahBuku(
        @Query("id") id: Int,
        @Body request: BukuRequest
    ): Response<ApiResponse<Buku>>

    @DELETE("buku.php")
    suspend fun hapusBuku(
        @Query("id") id: Int
    ): Response<ApiResponse<Any>>
}
