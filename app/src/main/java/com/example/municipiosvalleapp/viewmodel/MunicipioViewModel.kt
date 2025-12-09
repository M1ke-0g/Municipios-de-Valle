package com.example.municipiosvalleapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.municipiosvalleapp.model.Municipio
import com.example.municipiosvalleapp.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MunicipioViewModel : ViewModel() {

    private val _municipios = MutableStateFlow<List<Municipio>>(emptyList())
    val municipios: StateFlow<List<Municipio>> = _municipios

    init {
        loadMunicipios()
    }

    private fun loadMunicipios() {
        viewModelScope.launch {
            try {
                _municipios.value = RetrofitClient.api.getMunicipios()
            } catch (e: Exception) {
                Log.e("MunicipioViewModel", "Error loading municipios", e)
            }
        }
    }
}
