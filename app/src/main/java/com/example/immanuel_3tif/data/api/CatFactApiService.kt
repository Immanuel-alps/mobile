package com.example.immanuel_3tif.data.api

import com.example.immanuel_3tif.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}