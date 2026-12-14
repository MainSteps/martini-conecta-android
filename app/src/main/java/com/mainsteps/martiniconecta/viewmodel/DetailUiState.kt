package com.mainsteps.martiniconecta.viewmodel

import com.mainsteps.martiniconecta.model.Contenido
import com.mainsteps.martiniconecta.model.Ingrediente

data class DetailUiState(
    val receta: Contenido? = null,
    val multiplicador: Float = 1f,
    val ingredientesEscalados: List<Ingrediente> = emptyList(),
) {
    val recetaEncontrada: Boolean
        get() = receta != null
}
