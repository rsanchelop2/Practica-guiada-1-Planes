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

@Composable
fun NuevoPantalla(estado: FormularioUiState,
                  onTitulo: (String) -> Unit, onDescripcion: (String) -> Unit,
                  onGuardar: () -> Unit, onCancelar: () -> Unit) {
    Column(Modifier.fillMaxSize().imePadding()
        .verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(stringResource(R.string.nuevo),
            style = MaterialTheme.typography.headlineSmall)
        val errorTitulo = estado.intentoGuardar && !estado.tituloValido
        val errorDescripcion = estado.intentoGuardar && !estado.descripcionValida
        OutlinedTextField(value = estado.titulo, onValueChange = onTitulo,
            label = { Text(stringResource(R.string.titulo)) },
            modifier = Modifier.fillMaxWidth(), singleLine = true,
            isError = errorTitulo,
            supportingText = {
                if (errorTitulo) Text(stringResource(R.string.error_titulo))
            })
        OutlinedTextField(value = estado.descripcion, onValueChange = onDescripcion,
            label = { Text(stringResource(R.string.descripcion)) },
            modifier = Modifier.fillMaxWidth(), minLines = 3,
            isError = errorDescripcion,
            supportingText = {
                if (errorDescripcion) Text(stringResource(R.string.error_descripcion))
            })
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onGuardar) { Text(stringResource(R.string.guardar)) }
            OutlinedButton(onClick = onCancelar) { Text(stringResource(R.string.cancelar)) }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NuevoPreview() {
    TemaPlanes { NuevoPantalla(FormularioUiState(), {}, {}, {}, {}) }
}