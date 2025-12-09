package com.example.municipiosvalleapp.model

import com.google.gson.annotations.SerializedName

data class Municipio(
    @SerializedName("codigo_de_municipio") val codigoDeMunicipio: String?,
    val municipio: String?,
    val latitud: String?,
    val longitud: String?,
    @SerializedName("altura_sobre_nivel_del_mar") val alturaSobreNivelDelMar: String?,
    @SerializedName("temperatura_media_c") val temperaturaMedia: String?
)
