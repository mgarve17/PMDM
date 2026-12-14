package com.example.quizcsv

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
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { Quiz() } } }
    }
}

fun fichero(c: Context) = File(c.filesDir, "preguntas.csv")
fun leer(c: Context): List<Pair<String, String>> =
    if (!fichero(c).exists()) emptyList()
    else fichero(c).readLines().mapNotNull {
        val p = it.removeSurrounding("\"").split("\",\"")
        if (p.size == 2) p[0] to p[1] else null
    }
fun linea(p: Pair<String, String>) = "\"${p.first.replace('"', '\'')}\",\"${p.second.replace('"', '\'')}\"\n"

@Composable
fun Quiz() {
    val c = LocalContext.current
    var lista by remember { mutableStateOf(leer(c)) }
    var modo by rememberSaveable { mutableStateOf("Jugar") }
    var actual by remember { mutableStateOf(lista.randomOrNull()) }
    var a by rememberSaveable { mutableStateOf("") }
    var b by rememberSaveable { mutableStateOf("") }
    var puntos by rememberSaveable { mutableIntStateOf(0) }
    fun aviso(t: String) = Toast.makeText(c, t, Toast.LENGTH_SHORT).show()
    Column(Modifier.safeDrawingPadding().padding(16.dp)) {
        listOf("Jugar", "Gestionar").forEach { m ->
            Row {
                RadioButton(modo == m, { modo = m; a = ""; b = ""; actual = lista.randomOrNull() })
                Text(m, Modifier.padding(top = 12.dp))
            }
        }
        if (modo == "Jugar") {
            Text("Puntos: $puntos")
            Text(actual?.first ?: "No hay preguntas")
            OutlinedTextField(a, { a = it }, label = { Text("Tu respuesta") })
            Button(enabled = actual != null, onClick = {
                if (a.trim().equals(actual!!.second, true)) { puntos++; aviso("Correcto") }
                else aviso("Era: ${actual!!.second}")
                a = ""; actual = lista.randomOrNull()
            }) { Text("Comprobar") }
        } else {
            OutlinedTextField(a, { a = it }, label = { Text("Pregunta") })
            OutlinedTextField(b, { b = it }, label = { Text("Respuesta") })
            Button(enabled = a.isNotBlank() && b.isNotBlank(), onClick = {
                fichero(c).appendText(linea(a.trim() to b.trim()))
                lista = leer(c); a = ""; b = ""; aviso("Guardada")
            }) { Text("Grabar") }
            Button({
                val i = Intent(Intent.ACTION_SEND).setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT, lista.joinToString("") { linea(it) })
                c.startActivity(Intent.createChooser(i, "Compartir"))
            }) { Text("Compartir CSV como texto") }
            LazyColumn {
                itemsIndexed(lista) { n, p ->
                    Row {
                        Text("${p.first}: ${p.second}", Modifier.weight(1f))
                        TextButton({
                            val nueva = lista.filterIndexed { k, _ -> k != n }
                            fichero(c).writeText(nueva.joinToString("") { linea(it) })
                            lista = nueva
                        }) { Text("Borrar") }
                    }
                }
            }
        }
    }
}
