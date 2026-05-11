package com.example.retrofitapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitapp.adapter.PasienAdapter
import com.example.retrofitapp.databinding.ActivityPasienBinding
import com.example.retrofitapp.model.PasienResponse
import com.example.retrofitapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PasienActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPasienBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPasienBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val token = intent.getStringExtra("TOKEN") ?: ""
        val namaUser = intent.getStringExtra("NAMA_USER") ?: ""

        binding.tvNamaUser.text = "Halo, $namaUser"

        binding.rvPasien.layoutManager = LinearLayoutManager(this)

        fetchPasien(token)
    }

    private fun fetchPasien(token: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.tvError.visibility = View.GONE

        RetrofitClient.instance.getPasien("Bearer $token")
            .enqueue(object : Callback<PasienResponse> {
                override fun onResponse(
                    call: Call<PasienResponse>,
                    response: Response<PasienResponse>
                ) {
                    binding.progressBar.visibility = View.GONE

                    if (response.isSuccessful && response.body()?.success == true) {
                        val listPasien = response.body()?.data ?: emptyList()
                        binding.rvPasien.adapter = PasienAdapter(listPasien)
                    } else {
                        binding.tvError.text = "Gagal memuat data pasien"
                        binding.tvError.visibility = View.VISIBLE
                    }
                }

                override fun onFailure(call: Call<PasienResponse>, t: Throwable) {
                    binding.progressBar.visibility = View.GONE
                    binding.tvError.text = "Error: ${t.message}"
                    binding.tvError.visibility = View.VISIBLE
                }
            })
    }
}
