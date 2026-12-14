package com.mainsteps.martiniconecta.viewmodel

import com.mainsteps.martiniconecta.model.SolicitudContacto

sealed interface MisSolicitudesUiState {
    data object Cargando : MisSolicitudesUiState

    data class Exito(
        val solicitudes: List<SolicitudContacto>,
        val edicion: SolicitudContacto? = null,
        val paraEliminar: SolicitudContacto? = null,
        val errorComuna: String? = null,
        val mensaje: String? = null,
        val procesando: Boolean = false,
    ) : MisSolicitudesUiState

    data object Vacio : MisSolicitudesUiState

    data class Error(val mensaje: String) : MisSolicitudesUiState
}
