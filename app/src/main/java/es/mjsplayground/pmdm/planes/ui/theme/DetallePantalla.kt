package es.mjsplayground.pmdm.planes.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun DetallePantalla(plan: Plan?, onVolver: () -> Unit,
                    onCambiarEstado: (Long) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.detalle),
            style = MaterialTheme.typography.headlineSmall)
        if (plan == null) {
            Text(stringResource(R.string.no_disponible))
        } else {
            Text(plan.titulo, style = MaterialTheme.typography.titleLarge)
            Text(plan.descripcion)
            Text(stringResource(if (plan.realizado) R.string.realizado
            else R.string.pendiente))
            Button(onClick = { onCambiarEstado(plan.id) }) {
                Text(stringResource(if (plan.realizado) R.string.desmarcar
                else R.string.marcar))
            }
        }
        OutlinedButton(onClick = onVolver) {
            Text(stringResource(R.string.volver))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetallePreview() {
    TemaPlanes { DetallePantalla(planesIniciales().first(), {}, {}) }
}