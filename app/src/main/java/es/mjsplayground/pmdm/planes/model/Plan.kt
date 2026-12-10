package es.mjsplayground.pmdm.planes.model


data class Plan(
    val id: Long,
    val titulo: String,
    val descripcion: String,
    val realizado: Boolean = false
)

fun planesIniciales() = listOf(
    Plan(1L, "Ruta por el monte", "Preparar mochila y agua"),
    Plan(2L, "Tarde de cine", "Elegir una película")
)