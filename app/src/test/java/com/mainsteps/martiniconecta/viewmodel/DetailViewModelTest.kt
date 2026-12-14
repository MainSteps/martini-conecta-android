package com.mainsteps.martiniconecta.viewmodel

import androidx.lifecycle.SavedStateHandle
import com.mainsteps.martiniconecta.repository.CatalogoRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DetailViewModelTest {

    @Test
    fun `id existente carga la receta correspondiente`() {
        val viewModel = viewModel("gelato-chocolate-intenso")

        assertTrue(viewModel.uiState.value.recetaEncontrada)
        assertEquals(
            "Gelato de chocolate intenso",
            viewModel.uiState.value.receta?.titulo
        )
    }

    @Test
    fun `id inexistente produce un estado sin receta`() {
        val viewModel = viewModel("receta-inexistente")

        assertFalse(viewModel.uiState.value.recetaEncontrada)
        assertEquals(null, viewModel.uiState.value.receta)
        assertTrue(viewModel.uiState.value.ingredientesEscalados.isEmpty())
    }

    @Test
    fun `cambiar multiplicador escala las cantidades sin modificar la receta`() {
        val viewModel = viewModel("gelato-chocolate-intenso")
        val cantidadOriginal = viewModel.uiState.value.receta!!.ingredientes.first().cantidad

        assertEquals(1f, viewModel.uiState.value.multiplicador)
        assertEquals(cantidadOriginal, viewModel.uiState.value.ingredientesEscalados.first().cantidad, 0.0)

        viewModel.cambiarMultiplicador(2f)

        assertEquals(2f, viewModel.uiState.value.multiplicador)
        assertEquals(cantidadOriginal * 2, viewModel.uiState.value.ingredientesEscalados.first().cantidad, 0.0)
        assertEquals(cantidadOriginal, viewModel.uiState.value.receta!!.ingredientes.first().cantidad, 0.0)

        viewModel.cambiarMultiplicador(0.5f)

        assertEquals(0.5f, viewModel.uiState.value.multiplicador)
        assertEquals(cantidadOriginal * 0.5, viewModel.uiState.value.ingredientesEscalados.first().cantidad, 0.0)
        assertEquals(
            viewModel.uiState.value.receta!!.ingredientes.size,
            viewModel.uiState.value.ingredientesEscalados.size
        )
    }

    private fun viewModel(itemId: String) = DetailViewModel(
        savedStateHandle = SavedStateHandle(mapOf("itemId" to itemId)),
        obtenerContenido = CatalogoRepository::obtenerPorId,
    )
}
