package com.mainsteps.martiniconecta.viewmodel

import com.mainsteps.martiniconecta.model.CampoMultiSeleccion
import com.mainsteps.martiniconecta.model.CampoSeleccion
import com.mainsteps.martiniconecta.model.CampoTexto
import com.mainsteps.martiniconecta.model.Division
import com.mainsteps.martiniconecta.model.Interes
import com.mainsteps.martiniconecta.model.TamanoNegocio

data class PerfilUiState(
    val nombre: CampoTexto = CampoTexto(),
    val correo: CampoTexto = CampoTexto(),
    val telefono: CampoTexto = CampoTexto(),
    val division: CampoSeleccion<Division> = CampoSeleccion(),
    val tamano: CampoSeleccion<TamanoNegocio> = CampoSeleccion(),
    val intereses: CampoMultiSeleccion<Interes> = CampoMultiSeleccion(),
    val fotoUri: String? = null,
    val esValido: Boolean = false,
    val guardadoExitoso: Boolean = false,
    val letraGrande: Boolean = false,
)
