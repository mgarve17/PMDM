package com.example.carrusel

import android.app.Application
import android.content.*
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.*
import kotlinx.coroutines.*
import com.bumptech.glide.integration.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme {
            val nav = rememberNavController()
            Scaffold(bottomBar = { Barra(nav, listOf("Carrusel", "Intents")) }) { p ->
                NavHost(nav, "Carrusel", Modifier.padding(p)) {
                    composable("Carrusel") { Carrusel() }
                    composable("Intents") { Intents() }
                }
            }
        } }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun Carrusel() {
    val scope = rememberCoroutineScope()
    var job by remember { mutableStateOf<Job?>(null) }
    var activo by remember { mutableStateOf(false) }
    var i by rememberSaveable { mutableIntStateOf(0) }
    var quedan by remember { mutableIntStateOf(5) }
    val fotos = listOf("Uno", "Dos", "Tres", "Cuatro").map { "https://placehold.co/400/png?text=$it" }
    Column(Modifier.padding(16.dp)) {
        Text("Imagen ${i + 1} de ${fotos.size}. Cambia en $quedan s")
        GlideImage(fotos[i], "Imagen", Modifier.size(300.dp))
        LinearProgressIndicator(progress = { (5 - quedan) / 5f })
        Button(enabled = !activo, onClick = {
            activo = true
            job = scope.launch {
                while (true) {
                    for (s in 5 downTo 1) { quedan = s; delay(1000) }
                    i = (i + 1) % fotos.size
                }
            }
        }) { Text("Iniciar") }
        Button(enabled = activo, onClick = { job?.cancel(); activo = false }) { Text("Detener") }
        Button({ i = (i - 1 + fotos.size) % fotos.size }) { Text("Anterior") }
    }
}

fun Context.abrir(intent: Intent) {
    try { startActivity(intent) }
    catch (e: ActivityNotFoundException) { Toast.makeText(this, "No hay app compatible", Toast.LENGTH_SHORT).show() }
}

@Composable
fun Intents() {
    val c = LocalContext.current
    var texto by rememberSaveable { mutableStateOf("") }
    fun ver(uri: String, accion: String = Intent.ACTION_VIEW) = c.abrir(Intent(accion, Uri.parse(uri)))
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(texto, { texto = it }, label = { Text("Web, teléfono, email o mensaje") })
        Button({ ver(if (texto.startsWith("http")) texto else "https://$texto") }) { Text("Ver web") }
        Button({ ver("geo:0,0?q=${Uri.encode(texto)}") }) { Text("Buscar en mapa") }
        Button({ ver("tel:$texto", Intent.ACTION_DIAL) }) { Text("Marcar") }
        Button({ ver("smsto:$texto", Intent.ACTION_SENDTO) }) { Text("SMS") }
        Button({ ver("mailto:$texto", Intent.ACTION_SENDTO) }) { Text("Email") }
        Button({
            val i = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, texto)
            c.abrir(Intent.createChooser(i, "Compartir"))
        }) { Text("Compartir") }
    }
}

@Composable
fun Barra(nav: androidx.navigation.NavHostController, tabs: List<String>) {
    val actual = nav.currentBackStackEntryAsState().value?.destination?.route
    NavigationBar {
        tabs.forEach { r ->
            NavigationBarItem(selected = actual == r, label = { Text(r) },
                icon = { Icon(Icons.Default.Star, r) },
                onClick = { nav.navigate(r) { popUpTo(tabs[0]); launchSingleTop = true } })
        }
    }
}
