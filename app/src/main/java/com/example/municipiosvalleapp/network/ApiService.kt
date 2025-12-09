package com.example.municipiosvalleapp.network

import com.example.municipiosvalleapp.model.Municipio
import retrofit2.http.GET

interface ApiService {
    @GET("resource/iryd-wvq5.json")
    suspend fun getMunicipios(): List<Municipio>
}
