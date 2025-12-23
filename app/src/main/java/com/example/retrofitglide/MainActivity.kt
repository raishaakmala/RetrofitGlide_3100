package com.example.retrofitglide

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitglide.api.ApiConfig
import com.example.retrofitglide.user.UserAdapter
import com.example.retrofitglide.user.UserResponse

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: UserAdapter
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        progressBar = findViewById(R.id.progressBar)
        val rvUsers: RecyclerView = findViewById(R.id.rvUsers)
        adapter = UserAdapter(arrayListOf())
        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(this)

        getDataFromApi()
    }

    private fun getDataFromApi() {
        progressBar.visibility = View.VISIBLE
        val client = ApiConfig.getApiService().getListUsers()

        client.enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                progressBar.visibility = View.GONE
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        adapter.setData(responseBody.data)
                    }
                } else {
                    Log.e("Main", "onResponse: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                progressBar.visibility = View.GONE
                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(this@MainActivity, "Gagal koneaksi: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
