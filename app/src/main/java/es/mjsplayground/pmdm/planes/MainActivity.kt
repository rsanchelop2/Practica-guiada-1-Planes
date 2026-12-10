package es.mjsplayground.pmdm.planes
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import es.mjsplayground.pmdm.planes.ui.theme.AppPlanes
import es.mjsplayground.pmdm.planes.ui.theme.TemaPlanes

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { TemaPlanes { AppPlanes() } }
    }
}