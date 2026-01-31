package com.example.jobone_01913620111_rest01


import retrofit2.Call
import retrofit2.http.GET


interface ApiService {
    @GET("products")
    fun getProduct(): Call<List<Product>>
}