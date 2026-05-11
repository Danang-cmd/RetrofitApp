package com.example.retrofitapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitapp.databinding.ItemPasienBinding
import com.example.retrofitapp.model.Pasien

class PasienAdapter(private val list: List<Pasien>) :
    RecyclerView.Adapter<PasienAdapter.PasienViewHolder>() {

    inner class PasienViewHolder(private val binding: ItemPasienBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pasien: Pasien) {
            binding.tvNama.text = pasien.nama
            binding.tvTanggalLahir.text = "Tgl Lahir: ${pasien.tanggal_lahir}"
            binding.tvJenisKelamin.text = "Jenis Kelamin: ${if (pasien.jenis_kelamin == "L") "Laki-laki" else "Perempuan"}"
            binding.tvAlamat.text = "Alamat: ${pasien.alamat}"
            binding.tvNoTelepon.text = "Telepon: ${pasien.no_telepon}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasienViewHolder {
        val binding = ItemPasienBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PasienViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PasienViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount() = list.size
}
