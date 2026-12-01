package es.mjsplayground.pmdm.planes.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.planes.R
import es.mjsplayground.pmdm.planes.model.Plan

@Composable
fun TarjetaPlan(
    plan: Plan,
    onClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onClick(plan.id) },
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = plan.titulo,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = plan.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = if (plan.realizado) {
                    stringResource(R.string.realizado)
                } else {
                    stringResource(R.string.pendiente)
                },
                style = MaterialTheme.typography.labelMedium,
                color = if (plan.realizado) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outline
                }
            )
        }
    }
}

@Composable
fun InicioPantalla(
    planes: List<Plan>,
    onPlanClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(planes, key = { plan -> plan.id }) { plan ->
            TarjetaPlan(
                plan = plan,
                onClick = onPlanClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun InicioPantallaPreview() {
    val planesDePrueba = listOf(
        Plan(1L, "Viaje a la montaña", "Hacer senderismo y picnic", false),
        Plan(2L, "Cena de cumpleaños", "Reservar mesa en el restaurante", true)
    )

    MaterialTheme {
        InicioPantalla(
            planes = planesDePrueba,
            onPlanClick = { id -> println("Plan pulsado con ID: $id") }
        )
    }
}