package com.mainsteps.martiniconecta.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mainsteps.martiniconecta.model.Contenido
import com.mainsteps.martiniconecta.repository.PerfilRepository

class InicioViewModelFactory(
    private val perfilRepository: PerfilRepository,
    private val obtenerCatalogo: () -> List<Contenido>,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InicioViewModel::class.java)) {
            return InicioViewModel(perfilRepository, obtenerCatalogo) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}
