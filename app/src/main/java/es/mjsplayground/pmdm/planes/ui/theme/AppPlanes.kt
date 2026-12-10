package es.mjsplayground.pmdm.planes.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.planes.R
import es.mjsplayground.pmdm.planes.model.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPlanes() {
    var planes by remember { mutableStateOf(planesIniciales()) }
    Scaffold(topBar = {
        TopAppBar(title = { Text(stringResource(R.string.app_name)) })
    }) { padding ->
        InicioPantalla(planes, onNuevo = {}, onAbrir = {},
            modifier = Modifier.padding(padding))
    }
}