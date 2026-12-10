package es.mjsplayground.pmdm.planes.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.planes.R
import es.mjsplayground.pmdm.planes.model.Plan
import es.mjsplayground.pmdm.planes.model.planesIniciales

@Composable
fun TarjetaPlan(plan: Plan, onAbrir: (Long) -> Unit) {
    Card(onClick = { onAbrir(plan.id) },
        modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f)) {
                Text(plan.titulo, style = MaterialTheme.typography.titleMedium)
                Text(plan.descripcion, maxLines = 2)
            }
            Text(stringResource(if (plan.realizado) R.string.realizado
            else R.string.pendiente))
        }
    }
}

@Composable
fun InicioPantalla(planes: List<Plan>, onNuevo: () -> Unit,
                   onAbrir: (Long) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Cabecera() }
        item { Ayuda() }
        item {
            Button(onClick = onNuevo, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.nuevo))
            }
        }
        if (planes.isEmpty()) item { Text(stringResource(R.string.vacio)) }
        items(planes, key = { it.id }) { plan ->
            TarjetaPlan(plan, onAbrir)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InicioPreview() {
    TemaPlanes { InicioPantalla(planesIniciales(), {}, {}) }
}