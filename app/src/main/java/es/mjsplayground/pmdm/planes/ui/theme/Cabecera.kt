package es.mjsplayground.pmdm.planes.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import es.mjsplayground.pmdm.planes.R
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Cabecera(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Image(painter = painterResource(R.drawable.ic_planes),
            contentDescription = stringResource(R.string.imagen_planes),
            modifier = Modifier.size(72.dp))
        Text(stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.subtitulo))
    }
}

@Preview(showBackground = true)
@Composable
private fun CabeceraPreview() {
    MaterialTheme { Cabecera(Modifier.padding(16.dp)) }
}