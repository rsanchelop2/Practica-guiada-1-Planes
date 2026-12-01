package es.mjsplayground.pmdm.planes.ui.theme

import android.R.attr.text
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import es.mjsplayground.pmdm.planes.R


@Composable
fun Ayuda(modifier: Modifier = Modifier){
    var mostrarAyuda by rememberSaveable { mutableStateOf(false) }
    TextButton(onClick = {mostrarAyuda = !mostrarAyuda}) {
        Text(
            text = if (mostrarAyuda) {
                stringResource(R.string.ocultar_ayuda)
            } else {
                stringResource(R.string.mostrar_ayuda)
            }
        )
    }
    if (mostrarAyuda){
        Text(text = stringResource(R.string.ayuda))
    }
}
