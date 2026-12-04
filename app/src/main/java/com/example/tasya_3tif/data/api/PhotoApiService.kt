package com.example.tasya_3tif.data.api

import com.example.tasya_3tif.data.model.PhotoModel
import retrofit2.http.GET

interface PhotoApiService {
    @GET("list")
    suspend fun getPhotos(): List<PhotoModel>
}