package com.mainsteps.martiniconecta.model

data class Perfil(
    val nombre: String,
    val email: String,
    val telefono: String?,
    val division: Division,
    val tamano: TamanoNegocio,
    val intereses: Set<Interes>,
    val fotoUri: String?,
    val letraGrande: Boolean = false,
)
