package com.paja.perpustakaan.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.paja.perpustakaan.databinding.ItemBukuBinding
import com.paja.perpustakaan.model.Buku

class BukuAdapter(
    private val onDetail: (Buku) -> Unit,
    private val onEdit: (Buku) -> Unit,
    private val onDelete: (Buku) -> Unit
) : RecyclerView.Adapter<BukuAdapter.BukuViewHolder>() {

    private val items = mutableListOf<Buku>()

    fun submitList(data: List<Buku>) {
        items.clear()
        items.addAll(data)
        notifyDataSetChanged()
    }

    inner class BukuViewHolder(private val binding: ItemBukuBinding) :
        RecyclerView.ViewHolder(binding.root) {


        fun bind(item: Buku) {
            binding.tvJudul.text = item.judul
            binding.tvInfo.text = "Kode: ${item.kodeBuku}"
            binding.tvStok.text =
                "Pengarang: ${item.pengarang}\nTahun: ${item.tahunTerbit} • Stok: ${item.stok}\nAnggota: ${item.namaAnggota}"

            binding.root.setOnClickListener { onDetail(item) }
            binding.btnEdit.setOnClickListener { onEdit(item) }
            binding.btnHapus.setOnClickListener { onDelete(item) }
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BukuViewHolder {
        val binding = ItemBukuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BukuViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BukuViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
