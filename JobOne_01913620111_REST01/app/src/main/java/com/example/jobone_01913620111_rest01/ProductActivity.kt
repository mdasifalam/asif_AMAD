package com.example.jobone_01913620111_rest01

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.jobone_01913620111_rest01.databinding.ActivityProductBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadProduct()

        binding.btnRetry.setOnClickListener {
            loadProduct()
        }
    }

    private fun loadProduct(){

        binding.txtStatus.visibility = View.GONE

        RetrofitClient.api.getProduct()

            .enqueue(object : Callback<List<Product>> {

                override fun onResponse(
                    call: Call<List<Product>?>,
                    response: Response<List<Product>?>
                ) {
                    if(response.isSuccessful && response.body() != null){

                        binding.recyclerView.layoutManager =
                            LinearLayoutManager(this@ProductActivity)

                        binding.recyclerView.adapter =
                            ProductAdapter(response.body()!!)
                    }
                }

                override fun onFailure(call: Call<List<Product>?>, t: Throwable) {

                    binding.txtStatus.visibility = View.VISIBLE

                    Toast.makeText(
                        this@ProductActivity,
                        "No Internet!! Check Connection",
                        Toast.LENGTH_SHORT
                        ).show()
                }
            })
    }
}