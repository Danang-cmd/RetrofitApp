package com.example.retrofitapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.retrofitapp.databinding.ActivityLoginBinding
import com.example.retrofitapp.model.LoginRequest
import com.example.retrofitapp.model.LoginResponse
import com.example.retrofitapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                binding.tvError.text = "Email dan password tidak boleh kosong"
                binding.tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            doLogin(email, password)
        }
    }

    private fun doLogin(email: String, password: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.btnLogin.isEnabled = false
        binding.tvError.visibility = View.GONE

        val request = LoginRequest(email, password)

        RetrofitClient.instance.login(request).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                binding.progressBar.visibility = View.GONE
                binding.btnLogin.isEnabled = true

                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()?.data
                    val token = data?.token ?: ""
                    val namaUser = data?.user?.name ?: ""

                    val intent = Intent(this@LoginActivity, PasienActivity::class.java).apply {
                        putExtra("TOKEN", token)
                        putExtra("NAMA_USER", namaUser)
                    }
                    startActivity(intent)
                    finish()
                } else {
                    binding.tvError.text = "Login gagal: Email atau password salah"
                    binding.tvError.visibility = View.VISIBLE
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                binding.progressBar.visibility = View.GONE
                binding.btnLogin.isEnabled = true
                binding.tvError.text = "Gagal terhubung ke server: ${t.message}"
                binding.tvError.visibility = View.VISIBLE
            }
        })
    }
}
