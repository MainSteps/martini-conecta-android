package com.mainsteps.martiniconecta.repository

import com.mainsteps.martiniconecta.data.local.PerfilDao
import com.mainsteps.martiniconecta.data.local.PerfilEntity
import com.mainsteps.martiniconecta.model.Perfil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PerfilRepository(
    private val perfilDao: PerfilDao,
) {

    fun obtenerPerfil(): Flow<Perfil?> = perfilDao.obtenerPerfil().map { entity ->
        entity?.toPerfil()
    }

    suspend fun guardarPerfil(perfil: Perfil) {
        perfilDao.guardarPerfil(perfil.toEntity())
    }

    suspend fun guardarFotoUri(fotoUri: String?) {
        val perfil = perfilDao.obtenerPerfilActual() ?: return
        perfilDao.guardarPerfil(perfil.copy(fotoUri = fotoUri))
    }
}

private fun PerfilEntity.toPerfil() = Perfil(
    nombre = nombre,
    email = email,
    telefono = telefono,
    division = division,
    tamano = tamano,
    intereses = intereses,
    fotoUri = fotoUri,
    letraGrande = letraGrande,
)

private fun Perfil.toEntity() = PerfilEntity(
    id = PerfilEntity.PERFIL_ID,
    nombre = nombre,
    email = email,
    telefono = telefono,
    division = division,
    tamano = tamano,
    intereses = intereses,
    fotoUri = fotoUri,
    letraGrande = letraGrande,
)
