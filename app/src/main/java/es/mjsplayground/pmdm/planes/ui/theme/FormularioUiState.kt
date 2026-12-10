package es.mjsplayground.pmdm.planes.ui.theme


data class FormularioUiState(
    val titulo: String = "",
    val descripcion: String = "",
    val intentoGuardar: Boolean = false
) {
    val tituloValido: Boolean get() = titulo.trim().length in 3..50
    val descripcionValida: Boolean get() = descripcion.isNotBlank()
    val valido: Boolean get() = tituloValido && descripcionValida
}