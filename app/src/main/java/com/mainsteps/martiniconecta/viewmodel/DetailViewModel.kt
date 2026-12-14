package com.mainsteps.martiniconecta.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.mainsteps.martiniconecta.model.Contenido
import com.mainsteps.martiniconecta.model.Ingrediente
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    obtenerContenido: (String) -> Contenido?,
) : ViewModel() {

    private val receta: Contenido? = obtenerContenido(
        savedStateHandle.get<String>(DETAIL_ITEM_ID).orEmpty()
    )

    private val _uiState = MutableStateFlow(estadoCon(MULTIPLICADOR_INICIAL))
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    fun cambiarMultiplicador(multiplicador: Float) {
        _uiState.value = estadoCon(multiplicador)
    }

    private fun estadoCon(multiplicador: Float): DetailUiState {
        return DetailUiState(
            receta = receta,
            multiplicador = multiplicador,
            ingredientesEscalados = escalarIngredientes(receta, multiplicador),
        )
    }

    private fun escalarIngredientes(
        receta: Contenido?,
        multiplicador: Float,
    ): List<Ingrediente> {
        val ingredientes = receta?.ingredientes ?: return emptyList()
        return ingredientes.map { ingrediente ->
            ingrediente.copy(cantidad = ingrediente.cantidad * multiplicador)
        }
    }

    companion object {
        private const val DETAIL_ITEM_ID = "itemId"
        private const val MULTIPLICADOR_INICIAL = 1f
    }
}
