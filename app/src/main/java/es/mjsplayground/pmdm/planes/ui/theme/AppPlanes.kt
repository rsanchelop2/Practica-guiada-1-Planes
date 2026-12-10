package es.mjsplayground.pmdm.planes.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.planes.R
import es.mjsplayground.pmdm.planes.model.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import es.mjsplayground.pmdm.planes.navigation.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPlanes() {
    var planes by remember { mutableStateOf(planesIniciales()) }
    val navController = rememberNavController()
    Scaffold(topBar = {
        TopAppBar(title = { Text(stringResource(R.string.app_name)) })
    }) { padding ->
        NavHost(navController, startDestination = Inicio,
            modifier = Modifier.padding(padding)) {
            composable<Inicio> {
                InicioPantalla(planes,
                    onNuevo = { navController.navigate(Nuevo) },
                    onAbrir = { id -> navController.navigate(Detalle(id)) })
            }
            composable<Nuevo> {
                var formulario by remember { mutableStateOf(FormularioUiState()) }
                NuevoPantalla(estado = formulario,
                    onTitulo = { formulario = formulario.copy(titulo = it) },
                    onDescripcion = { formulario = formulario.copy(descripcion = it) },
                    onGuardar = {
                        formulario = formulario.copy(intentoGuardar = true)
                        if (formulario.valido) {
                            val id = (planes.maxOfOrNull { it.id } ?: 0L) + 1L
                            planes = planes + Plan(id, formulario.titulo.trim(),
                                formulario.descripcion.trim())
                            navController.popBackStack()
                        }
                    },
                    onCancelar = { navController.popBackStack() })
            }
            composable<Detalle> { entrada ->
                val id = entrada.toRoute<Detalle>().id
                DetallePantalla(planes.find { it.id == id },
                    onVolver = { navController.popBackStack() },
                    onCambiarEstado = { seleccionado ->
                        planes = planes.map {
                            if (it.id == seleccionado) it.copy(realizado = !it.realizado)
                            else it
                        }
                    })
            }
        }
    }
}