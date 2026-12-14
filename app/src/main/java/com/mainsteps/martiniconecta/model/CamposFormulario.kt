package com.mainsteps.martiniconecta.model

data class CampoTexto(
    val valor: String = "",
    val error: String? = null
)

data class CampoSeleccion<T>(
    val valor: T? = null,
    val error: String? = null
)

data class CampoMultiSeleccion<T>(
    val seleccionados: Set<T> = emptySet(),
    val error: String? = null
)
