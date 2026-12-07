package com.paja.perpustakaan.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.paja.perpustakaan.api.ApiClient
import com.paja.perpustakaan.databinding.ActivityFormBukuBinding
import com.paja.perpustakaan.model.BukuRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

class FormBukuActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFormBukuBinding
    private var bukuId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBukuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bukuId = intent.getIntExtra("id", 0)
        val isEdit = bukuId > 0
        binding.tvFormTitle.text = if (isEdit) "Edit Buku (ID: $bukuId)" else "Tambah Buku"

        if (isEdit) {
            binding.etKode.setText(intent.getStringExtra("kode_buku"))
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etPengarang.setText(intent.getStringExtra("pengarang"))
            binding.etTahun.setText(intent.getStringExtra("tahun_terbit"))
            binding.etStok.setText(intent.getIntExtra("stok", 0).toString())
        }

        binding.btnSimpan.setOnClickListener { simpan(isEdit) }
        binding.btnBatal.setOnClickListener { finish() }
    }

    private fun simpan(isEdit: Boolean) {
        val kode = binding.etKode.text.toString().trim()
        val judul = binding.etJudul.text.toString().trim()
        val pengarang = binding.etPengarang.text.toString().trim()
        val tahun = binding.etTahun.text.toString().trim()
        val stokText = binding.etStok.text.toString().trim()

        if (kode.isEmpty() || judul.isEmpty() || pengarang.isEmpty() ||
            tahun.isEmpty() || stokText.isEmpty()
        ) {
            toast("Semua field wajib diisi")
            return
        }
        val stok = stokText.toIntOrNull()
        if (stok == null || stok < 0) {
            toast("Stok harus berupa angka 0 atau lebih")
            return
        }
        if (tahun.toIntOrNull() == null || tahun.length != 4) {
            toast("Tahun terbit harus berupa 4 digit angka")
            return
        }

        val request = BukuRequest(kode, judul, pengarang, tahun, stok)
        binding.btnSimpan.isEnabled = false

        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    if (isEdit) ApiClient.service.ubahBuku(bukuId, request)
                    else ApiClient.service.tambahBuku(request)
                }
                if (response.isSuccessful && response.body()?.status == true) {
                    toast(response.body()?.message ?: "Data berhasil disimpan")
                    setResult(RESULT_OK)
                    finish()
                } else {
                    val code = response.code()
                    val message = try {
                        JSONObject(response.errorBody()?.string() ?: "{}")
                            .optString("message", "Permintaan gagal")
                    } catch (_: Exception) {
                        "Permintaan gagal"
                    }
                    toast("Gagal ($code): $message")
                    binding.btnSimpan.isEnabled = true
                }
            } catch (e: Exception) {
                toast("Gagal menghubungi server: ${e.message}")
                binding.btnSimpan.isEnabled = true
            }
        }
    }

    private fun toast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}
