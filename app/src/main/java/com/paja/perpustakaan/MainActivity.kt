package com.paja.perpustakaan

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.Gson
import com.paja.perpustakaan.adapter.BukuAdapter
import com.paja.perpustakaan.api.ApiClient
import com.paja.perpustakaan.databinding.ActivityMainBinding
import com.paja.perpustakaan.model.ApiResponse
import com.paja.perpustakaan.model.Buku
import com.paja.perpustakaan.model.BukuListData
import com.paja.perpustakaan.ui.FormBukuActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.IOException
import java.net.SocketTimeoutException

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BukuAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = BukuAdapter(
            onDetail = { tampilkanDetail(it.id) },
            onEdit = { bukaForm(it) },
            onDelete = { konfirmasiHapus(it) }
        )

        binding.rvBuku.layoutManager = LinearLayoutManager(this)
        binding.rvBuku.adapter = adapter

        binding.btnTambah.setOnClickListener { bukaForm(null) }
        binding.btnCari.setOnClickListener { loadData(binding.etSearch.text.toString().trim()) }
        binding.btnReset.setOnClickListener {
            binding.etSearch.text?.clear()
            loadData()
        }

        loadData()
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) loadData()
    }

    private fun loadData(keyword: String? = null) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiClient.service.getDaftarBuku(keyword?.takeIf { it.isNotBlank() })
                }
                if (response.isSuccessful && response.body()?.status == true) {
                    val list = response.body()?.data?.data ?: emptyList()
                    adapter.submitList(list)
                    binding.tvJumlahBuku.text = "Data Buku (${list.size})"
                    binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
                } else {
                    tampilkanError(response.code(), response.errorBody()?.string())
                }
            } catch (e: SocketTimeoutException) {
                toast("Timeout: server terlalu lama merespons")
            } catch (e: IOException) {
                toast("Gagal terhubung: periksa IP, server, dan jaringan")
            } catch (e: Exception) {
                toast("Error: ${e.message}")
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun tampilkanDetail(id: Int) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiClient.service.getDetailBuku(id)
                }
                if (response.isSuccessful && response.body()?.status == true) {
                    val buku = response.body()?.data
                    if (buku != null) {
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Detail Buku")
                            .setMessage(
                                "ID: ${buku.id}\nKode: ${buku.kodeBuku}\nJudul: ${buku.judul}\n" +
                                    "Pengarang: ${buku.pengarang}\nTahun terbit: ${buku.tahunTerbit}\nStok: ${buku.stok}"
                            )
                            .setPositiveButton("Tutup", null)
                            .show()
                    }
                } else tampilkanError(response.code(), response.errorBody()?.string())
            } catch (e: Exception) {
                toast("Gagal mengambil detail: ${e.message}")
            }
        }
    }

    private fun bukaForm(buku: Buku?) {
        val intent = Intent(this, FormBukuActivity::class.java)
        if (buku != null) {
            intent.putExtra("id", buku.id)
            intent.putExtra("kode_buku", buku.kodeBuku)
            intent.putExtra("judul", buku.judul)
            intent.putExtra("pengarang", buku.pengarang)
            intent.putExtra("tahun_terbit", buku.tahunTerbit)
            intent.putExtra("stok", buku.stok)
        }
        startActivity(intent)
    }

    private fun konfirmasiHapus(buku: Buku) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Buku")
            .setMessage("Yakin ingin menghapus \"${buku.judul}\"? Data yang dihapus tidak dapat dikembalikan.")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ -> hapusBuku(buku.id) }
            .show()
    }

    private fun hapusBuku(id: Int) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    ApiClient.service.hapusBuku(id)
                }
                if (response.isSuccessful && response.body()?.status == true) {
                    toast(response.body()?.message ?: "Buku berhasil dihapus")
                    loadData(binding.etSearch.text.toString().trim())
                } else tampilkanError(response.code(), response.errorBody()?.string())
            } catch (e: Exception) {
                toast("Gagal menghapus: ${e.message}")
            }
        }
    }

    private fun tampilkanError(code: Int, body: String?) {
        val message = try {
            JSONObject(body ?: "{}").optString("message", "Permintaan gagal")
        } catch (_: Exception) {
            "Permintaan gagal"
        }
        toast("Gagal ($code): $message")
    }

    private fun toast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}
