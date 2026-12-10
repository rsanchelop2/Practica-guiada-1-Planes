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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPlanes(vm: PlanesViewModel = viewModel()) {
    val estado by vm.estado.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    Scaffold(topBar = {
        TopAppBar(title = { Text(stringResource(R.string.app_name)) })
    }) { padding ->
        NavHost(navController, startDestination = Inicio,
            modifier = Modifier.padding(padding)) {
            composable<Inicio> {
                InicioPantalla(estado.planes,
                    onNuevo = {
                        vm.prepararNuevo()
                        navController.navigate(Nuevo)
                    },
                    onAbrir = { id -> navController.navigate(Detalle(id)) })
            }
            composable<Nuevo> {
                NuevoPantalla(estado.formulario,
                    onTitulo = vm::cambiarTitulo,
                    onDescripcion = vm::cambiarDescripcion,
                    onGuardar = {
                        if (vm.guardar()) navController.popBackStack()
                    },
                    onCancelar = {
                        vm.prepararNuevo()
                        navController.popBackStack()
                    })
            }
            composable<Detalle> { entrada ->
                val id = entrada.toRoute<Detalle>().id
                DetallePantalla(estado.planes.find { it.id == id },
                    onVolver = { navController.popBackStack() },
                    onCambiarEstado = vm::cambiarEstado)
            }
        }
    }
}