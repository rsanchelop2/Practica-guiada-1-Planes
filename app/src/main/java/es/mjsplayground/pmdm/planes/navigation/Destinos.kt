package es.mjsplayground.pmdm.planes.navigation

import kotlinx.serialization.Serializable

@Serializable object Inicio
@Serializable object Nuevo
@Serializable data class Detalle(val id: Long)