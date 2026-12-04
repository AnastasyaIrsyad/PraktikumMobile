package com.example.tasya_3tif.data.api

import com.example.tasya_3tif.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}